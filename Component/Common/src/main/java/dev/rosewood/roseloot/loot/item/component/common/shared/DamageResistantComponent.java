package dev.rosewood.roseloot.loot.item.component.common.shared;

import dev.rosewood.roseloot.loot.context.LootContext;
import dev.rosewood.roseloot.loot.item.component.LootItemComponent;
import dev.rosewood.roseloot.loot.item.component.common.ParsingUtils;
import dev.rosewood.roseloot.provider.StringProvider;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.DamageResistant;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.TypedKey;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.tag.Tag;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.damage.DamageType;
import org.bukkit.inventory.ItemStack;

public class DamageResistantComponent implements LootItemComponent {

    private final StringProvider types;

    public DamageResistantComponent(ConfigurationSection section) {
        ConfigurationSection damageResistantSection = section.getConfigurationSection("damage-resistant");
        if (damageResistantSection != null) {
            this.types = StringProvider.fromSection(damageResistantSection, "types", null);
        } else {
            this.types = null;
        }
    }

    @Override
    public void apply(ItemStack itemStack, LootContext context) {
        if (this.types != null) {
            RegistryKeySet<DamageType> keySet = ParsingUtils.parseRegistryTags(this.types, RegistryKey.DAMAGE_TYPE, context);
            itemStack.setData(DataComponentTypes.DAMAGE_RESISTANT, DamageResistant.damageResistant(keySet));
        }
    }

    public static void applyProperties(ItemStack itemStack, StringBuilder stringBuilder) {
        if (!itemStack.isDataOverridden(DataComponentTypes.DAMAGE_RESISTANT))
            return;

        RegistryKeySet<DamageType> keySet = itemStack.getData(DataComponentTypes.DAMAGE_RESISTANT).types();
        if (!keySet.isEmpty()) {
            stringBuilder.append("damage-resistant:\n");
            stringBuilder.append("  bypassed-by:\n");
            if (keySet instanceof Tag<?> tag) {
                String name = tag.tagKey().key().asMinimalString();
                stringBuilder.append("    - '#").append(name).append("'\n");
            } else {
                for (TypedKey<DamageType> typedKey : keySet.values()) {
                    String name = typedKey.key().asMinimalString();
                    stringBuilder.append("    - '").append(name).append("'\n");
                }
            }
        }
    }

} 
