package dev.rosewood.roseloot.loot.item.meta;

import dev.rosewood.rosegarden.utils.NMSUtil;
import dev.rosewood.roseloot.RoseLoot;
import dev.rosewood.roseloot.loot.context.LootContext;
import dev.rosewood.roseloot.loot.context.LootContextParams;
import dev.rosewood.roseloot.util.LootUtils;
import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.tag.TagKey;
import java.util.Collection;
import java.util.Locale;
import java.util.Optional;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.StructureType;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.generator.structure.Structure;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapCursor;
import org.bukkit.map.MapView;

/**
 * Used on versions 1.19 and newer
 */
public class MapItemLootMeta extends ItemLootMeta {

    private static final boolean HAS_STRUCTURE_TAG_VALUES = NMSUtil.isPaper() && (NMSUtil.getVersionNumber() > 21 || (NMSUtil.getVersionNumber() == 21 && NMSUtil.getMinorVersionNumber() >= 5));
    private static final boolean HAS_STRUCTURE_EXPLORER_MAP = NMSUtil.getVersionNumber() > 26 || (NMSUtil.getVersionNumber() == 26 && NMSUtil.getMinorVersionNumber() >= 4);
    private static final boolean HAS_MODERN_STRUCTURE_TYPE_EXPLORER_MAP = NMSUtil.getVersionNumber() > 20 || (NMSUtil.getVersionNumber() == 20 && NMSUtil.getMinorVersionNumber() >= 4);

    private Structure destination;
    private String legacyDestinationName;
    private MapCursor.Type mapIcon;
    private MapView.Scale scale;
    private Integer searchRadius;
    private Boolean skipKnownStructures;

    public MapItemLootMeta(ConfigurationSection section) {
        super(section);

        String destinationString = section.getString("destination");
        if (destinationString != null) {
            String normalizedDestination = trimNamespace(destinationString.trim());
            if (normalizedDestination.startsWith("#")) {
                this.destination = getRandomStructureFromTag(normalizedDestination);
                if (this.destination == null)
                    RoseLoot.getInstance().getLogger().warning("Failed to resolve structure tag [" + normalizedDestination + "] for map item");
            } else {
                this.legacyDestinationName = normalizedDestination;
                NamespacedKey key = NamespacedKey.fromString(normalizedDestination);
                if (key != null)
                    this.destination = Registry.STRUCTURE.get(key);
            }
        }

        String decorationString = section.getString("decoration");
        if (decorationString != null) {
            this.mapIcon = parseMapIcon(decorationString);
            if (this.mapIcon == null)
                RoseLoot.getInstance().getLogger().warning("Failed to parse map decoration [" + decorationString + "]");
        }

        if (this.mapIcon == null && this.destination != null)
            this.mapIcon = this.getDefaultMapIcon();

        String scaleString = section.getString("scale");
        if (scaleString != null) {
            for (MapView.Scale value : MapView.Scale.values()) {
                if (value.name().equalsIgnoreCase(scaleString)) {
                    this.scale = value;
                    break;
                }
            }
        }

        if (section.isInt("search-radius")) this.searchRadius = section.getInt("search-radius");
        if (section.isBoolean("skip-known-structures")) this.skipKnownStructures = section.getBoolean("skip-known-structures");
    }

    @Override
    public ItemStack apply(ItemStack itemStack, LootContext context) {
        // Just keep this as a default map if a destination is not specified
        if (this.destination == null) {
            itemStack = super.apply(itemStack, context);
            return itemStack;
        }

        Optional<Location> origin = context.get(LootContextParams.ORIGIN);
        if (origin.isEmpty())
            return itemStack;

        World world = origin.get().getWorld();
        if (world == null) {
            itemStack = super.apply(itemStack, context);
            return itemStack;
        }

        MapView.Scale scale = this.scale != null ? this.scale : MapView.Scale.NORMAL;
        int searchRadius = this.searchRadius != null ? this.searchRadius : 50;
        boolean skipKnownStructures = this.skipKnownStructures == null || this.skipKnownStructures;

        ItemStack explorerMap = null;
        try {
            if (this.mapIcon != null)
                explorerMap = this.createExplorerMap(world, origin.get(), searchRadius, skipKnownStructures);
            if (explorerMap != null)
                explorerMap = this.prepareExplorerMap(itemStack, explorerMap, scale);
        } catch (Exception e) {
            RoseLoot.getInstance().getLogger().warning("Failed to apply map item loot meta to item stack. Likely unable to find structure.");
        }

        if (explorerMap == null)
            explorerMap = new ItemStack(Material.MAP);

        return super.apply(explorerMap, context);
    }

    private ItemStack createExplorerMap(World world, Location origin, int searchRadius, boolean skipKnownStructures) {
        if (HAS_STRUCTURE_EXPLORER_MAP)
            return Bukkit.createExplorerMap(world, origin, this.destination, this.mapIcon, searchRadius, skipKnownStructures);

        if (HAS_MODERN_STRUCTURE_TYPE_EXPLORER_MAP)
            return Bukkit.createExplorerMap(world, origin, this.destination.getStructureType(), this.mapIcon, searchRadius, skipKnownStructures);

        StructureType legacyDestination = this.findLegacyStructureType();
        if (legacyDestination != null)
            return Bukkit.createExplorerMap(world, origin, legacyDestination, searchRadius, skipKnownStructures);

        return null;
    }

    private StructureType findLegacyStructureType() {
        if (this.legacyDestinationName == null)
            return null;

        for (StructureType value : StructureType.getStructureTypes().values()) {
            if (value.getName().equalsIgnoreCase(this.legacyDestinationName))
                return value;
        }
        return null;
    }

    private static Structure getRandomStructureFromTag(String tag) {
        if (!HAS_STRUCTURE_TAG_VALUES || !NMSUtil.isPaper())
            return null;

        String tagString = tag.startsWith("#") ? tag.substring(1) : tag;
        NamespacedKey key = NamespacedKey.fromString(tagString);
        if (key == null)
            return null;

        try {
            TagKey<Structure> tagKey = TagKey.create(RegistryKey.STRUCTURE, key.toString());
            Registry<Structure> registry = RegistryAccess.registryAccess().getRegistry(RegistryKey.STRUCTURE);
            Collection<Structure> structures = registry.getTag(tagKey).resolve(registry);
            if (structures.isEmpty())
                return null;
            return structures.stream().skip(LootUtils.RANDOM.nextInt(structures.size())).findFirst().orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    private MapCursor.Type getDefaultMapIcon() {
        if (this.legacyDestinationName != null) {
            for (StructureType value : StructureType.getStructureTypes().values()) {
                if (value.getName().equalsIgnoreCase(this.legacyDestinationName)) {
                    MapCursor.Type icon = value.getMapIcon();
                    if (icon != null)
                        return icon;
                }
            }
        }
        return MapCursor.Type.MANSION;
    }

    private static MapCursor.Type parseMapIcon(String decorationString) {
        String normalized = trimNamespace(decorationString.trim()).toLowerCase(Locale.ROOT);
        MapCursor.Type icon = tryMapIcon(normalized);
        if (icon != null)
            return icon;

        String legacyName = switch (normalized) {
            case "desert_pyramid" -> "temple";
            case "jungle_temple" -> "jungle_temple";
            case "village_desert" -> "desert_village";
            case "village_plains" -> "plains_village";
            case "village_savanna" -> "savanna_village";
            case "village_snowy" -> "snowy_village";
            case "village_taiga" -> "taiga_village";
            default -> null;
        };
        if (legacyName != null)
            return tryMapIcon(legacyName);
        return null;
    }

    private static MapCursor.Type tryMapIcon(String name) {
        if (NMSUtil.getVersionNumber() >= 22) {
            return Registry.MAP_DECORATION_TYPE.get(NamespacedKey.fromString(name));
        } else {
            try {
                return MapCursor.Type.valueOf(name.toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
    }

    private ItemStack prepareExplorerMap(ItemStack original, ItemStack explorerMap, MapView.Scale scale) {
        if (!(explorerMap.getItemMeta() instanceof MapMeta generatedMeta) || !generatedMeta.hasMapView())
            return explorerMap;

        MapView mapView = generatedMeta.getMapView();
        mapView.setScale(scale);

        Material originalType = original.getType();
        if (originalType != Material.MAP && originalType != Material.FILLED_MAP && originalType.name().endsWith("_MAP")) {
            if (original.getItemMeta() instanceof MapMeta originalMeta) {
                originalMeta.setMapView(mapView);
                original.setItemMeta(originalMeta);
                return original;
            }
        }

        return explorerMap;
    }

    private static String trimNamespace(String value) {
        return value.startsWith("minecraft:") ? value.substring("minecraft:".length()) : value;
    }

    public static void applyProperties(ItemStack itemStack, StringBuilder stringBuilder) {
        // Nothing to see here
    }

}
