package dev.rosewood.roseloot.nms.v26_3_R1;

import dev.rosewood.rosegarden.utils.NMSUtil;
import dev.rosewood.roseloot.nms.NMSHandler;
import dev.rosewood.roseloot.nms.util.ReflectionUtils;
import java.lang.reflect.Method;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.craftbukkit.CraftRegistry;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.craftbukkit.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;

public class NMSHandlerImpl implements NMSHandler {

    private static final Method method_CraftItemStack_asBukkitMirror;

    static {
        if (NMSUtil.isPaper()) {
            method_CraftItemStack_asBukkitMirror = ReflectionUtils.getMethodByName(CraftItemStack.class, "asBukkitMirror", net.minecraft.world.item.ItemStack.class);
        } else {
            method_CraftItemStack_asBukkitMirror = ReflectionUtils.getMethodByName(CraftItemStack.class, "asCraftMirror", net.minecraft.world.item.ItemStack.class);
        }
    }

    @Override
    public ItemStack enchantWithLevels(ItemStack itemStack, int levels, boolean treasure, World world) {
        if (itemStack.getType() == Material.ENCHANTED_BOOK) {
            if (NMSUtil.isPaper()) {
                itemStack = itemStack.withType(Material.BOOK);
            } else {
                itemStack.setType(Material.BOOK);
            }
        }

        RegistryAccess registryAccess = CraftRegistry.getMinecraftRegistry();
        Optional<? extends HolderSet<Enchantment>> holderOptional = treasure ? Optional.empty() : registryAccess.lookupOrThrow(Registries.ENCHANTMENT).get(EnchantmentTags.IN_ENCHANTING_TABLE);
        net.minecraft.world.item.ItemStack nmsStack = CraftItemStack.asNMSCopy(itemStack);
        RandomSource randomSource = world != null ? ((CraftWorld) world).getHandle().getRandom() : RandomSource.create();
        net.minecraft.world.item.ItemStack enchantedStack = EnchantmentHelper.enchantItem(randomSource, nmsStack, levels, registryAccess, holderOptional);
        try {
            return (ItemStack) method_CraftItemStack_asBukkitMirror.invoke(null, enchantedStack);
        } catch (ReflectiveOperationException ex) {
            throw new RuntimeException("Method does not exist");
        }
    }

    @Override
    public boolean isWithinStructure(Location location, NamespacedKey structureKey) {
        ServerLevel serverLevel = ((CraftWorld) location.getWorld()).getHandle();
        Registry<Structure> registry = CraftRegistry.getMinecraftRegistry().lookupOrThrow(Registries.STRUCTURE);
        Identifier identifier = Identifier.parse(structureKey.toString());
        ResourceKey<Structure> structureResourceKey = ResourceKey.create(Registries.STRUCTURE, identifier);
        Structure structure = registry.getOrThrow(structureResourceKey).value();
        StructureManager structureManager = serverLevel.structureManager();
        BlockPos blockPos = new BlockPos(location.getBlockX(), location.getBlockY(), location.getBlockZ());
        StructureStart structureStart = structureManager.getStructureAt(blockPos, structure);
        return !structureStart.equals(StructureStart.INVALID_START);
    }

}
