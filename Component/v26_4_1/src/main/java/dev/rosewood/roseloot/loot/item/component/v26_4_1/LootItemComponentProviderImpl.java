package dev.rosewood.roseloot.loot.item.component.v26_4_1;

import dev.rosewood.roseloot.loot.item.component.LootItemComponent;
import dev.rosewood.roseloot.loot.item.component.LootItemComponentProvider;
import dev.rosewood.roseloot.loot.item.component.common.shared.AttackAnimationComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.AttackRangeComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.AttributeModifiersComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.BannerPatternsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.BaseColorComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.BlocksAttacksComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.BreakSoundComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.BundleContentsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.CanBreakComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.CanPlaceOnComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ChargedProjectilesComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ConsumableComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ContainerComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ContainerLootComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.CushionColorComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.CustomModelDataComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.CustomNameComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.DamageComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.DamageResistantComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.DamageTypeComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.DeathProtectionComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.DyedColorComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.EnchantableComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.EnchantmentGlintOverrideComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.EnchantmentsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.EquippableComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.FireworkExplosionComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.FireworksComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.FoodComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.GliderComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.IntangibleProjectileComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.InteractAnimationComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ItemModelComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ItemNameComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.JukeboxPlayableComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.KineticWeaponComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.LodestoneTrackerComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.LoreComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.MapDecorationsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.MapIdComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.MapPostProcessingComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.MaxDamageComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.MaxStackSizeComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.MinimumAttackChargeComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.MobVisibilityComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.NoteBlockSoundComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.OminousBottleAmplifierComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.PiercingWeaponComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.PotDecorationsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.PotionContentsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.PotionDurationScaleComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ProfileComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ProvidesBannerPatternsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ProvidesPotteryPatternComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ProvidesTrimMaterialComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.RarityComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.RecipesComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.RepairCostComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.RepairableComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.SignTextBackComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.SignTextFrontComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.StoredEnchantmentsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.SuspiciousStewEffectsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.ToolComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.TooltipDisplayComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.TooltipStyleComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.TrimComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.UnbreakableComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.UseCooldownComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.UseEffectsComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.UseRemainderComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.WaxedComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.WeaponComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.WritableBookContentComponent;
import dev.rosewood.roseloot.loot.item.component.common.shared.WrittenBookContentComponent;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;

/**
 * Currently missing the following components which were not available in the Paper API during the initial conversion:
 * - cooking_fuel
 * - brewing_fuel
 * - block_transformer
 * - dispense_behavior
 * - compostable
 */
public class LootItemComponentProviderImpl implements LootItemComponentProvider {

    @Override
    public Map<String, Function<ConfigurationSection, LootItemComponent>> provideLootItemComponentConstructors() {
        return Map.<String, Function<ConfigurationSection, LootItemComponent>>ofEntries(
                Map.entry("attack-animation", AttackAnimationComponent::new),
                Map.entry("attack-range", AttackRangeComponent::new),
                Map.entry("attribute-modifiers", AttributeModifiersComponent::new),
                Map.entry("banner-patterns", BannerPatternsComponent::new),
                Map.entry("base-color", BaseColorComponent::new),
                Map.entry("blocks-attacks", BlocksAttacksComponent::new),
                Map.entry("break-sound", BreakSoundComponent::new),
                Map.entry("bundle-contents", BundleContentsComponent::new),
                Map.entry("can-break", CanBreakComponent::new),
                Map.entry("can-place-on", CanPlaceOnComponent::new),
                Map.entry("charged-projectiles", ChargedProjectilesComponent::new),
                Map.entry("consumable", ConsumableComponent::new),
                Map.entry("container", ContainerComponent::new),
                Map.entry("container-loot", ContainerLootComponent::new),
                Map.entry("cushion-color", CushionColorComponent::new),
                Map.entry("custom-model-data", CustomModelDataComponent::new),
                Map.entry("custom-name", CustomNameComponent::new),
                Map.entry("damage", DamageComponent::new),
                Map.entry("damage-resistant", DamageResistantComponent::new),
                Map.entry("damage-type", DamageTypeComponent::new),
                Map.entry("death-protection", DeathProtectionComponent::new),
                Map.entry("dyed-color", DyedColorComponent::new),
                Map.entry("enchantable", EnchantableComponent::new),
                Map.entry("enchantment-glint-override", EnchantmentGlintOverrideComponent::new),
                Map.entry("enchantments", EnchantmentsComponent::new),
                Map.entry("equippable", EquippableComponent::new),
                Map.entry("stored-enchantments", StoredEnchantmentsComponent::new),
                Map.entry("firework-explosion", FireworkExplosionComponent::new),
                Map.entry("fireworks", FireworksComponent::new),
                Map.entry("food", FoodComponent::new),
                Map.entry("glider", GliderComponent::new),
                Map.entry("intangible-projectile", IntangibleProjectileComponent::new),
                Map.entry("interact-animation", InteractAnimationComponent::new),
                Map.entry("item-model", ItemModelComponent::new),
                Map.entry("item-name", ItemNameComponent::new),
                Map.entry("jukebox-playable", JukeboxPlayableComponent::new),
                Map.entry("kinetic-weapon", KineticWeaponComponent::new),
                Map.entry("lore", LoreComponent::new),
                Map.entry("map-decorations", MapDecorationsComponent::new),
                Map.entry("map-id", MapIdComponent::new),
                Map.entry("map-post-processing", MapPostProcessingComponent::new),
                Map.entry("max-damage", MaxDamageComponent::new),
                Map.entry("max-stack-size", MaxStackSizeComponent::new),
                Map.entry("minimum-attack-charge", MinimumAttackChargeComponent::new),
                Map.entry("mob-visibility", MobVisibilityComponent::new),
                Map.entry("note-block-sound", NoteBlockSoundComponent::new),
                Map.entry("ominous-bottle-amplifier", OminousBottleAmplifierComponent::new),
                Map.entry("lodestone-tracker", LodestoneTrackerComponent::new),
                Map.entry("piercing-weapon", PiercingWeaponComponent::new),
                Map.entry("potion-contents", PotionContentsComponent::new),
                Map.entry("potion-duration-scale", PotionDurationScaleComponent::new),
                Map.entry("pot-decorations", PotDecorationsComponent::new),
                Map.entry("profile", ProfileComponent::new),
                Map.entry("provides-banner-patterns", ProvidesBannerPatternsComponent::new),
                Map.entry("provides-pottery-pattern", ProvidesPotteryPatternComponent::new),
                Map.entry("provides-trim-material", ProvidesTrimMaterialComponent::new),
                Map.entry("rarity", RarityComponent::new),
                Map.entry("recipes", RecipesComponent::new),
                Map.entry("repair-cost", RepairCostComponent::new),
                Map.entry("repairable", RepairableComponent::new),
                Map.entry("sign-text-back", SignTextBackComponent::new),
                Map.entry("sign-text-front", SignTextFrontComponent::new),
                Map.entry("suspicious-stew-effects", SuspiciousStewEffectsComponent::new),
                Map.entry("tool", ToolComponent::new),
                Map.entry("tooltip-display", TooltipDisplayComponent::new),
                Map.entry("tooltip-style", TooltipStyleComponent::new),
                Map.entry("trim", TrimComponent::new),
                Map.entry("unbreakable", UnbreakableComponent::new),
                Map.entry("use-cooldown", UseCooldownComponent::new),
                Map.entry("use-effects", UseEffectsComponent::new),
                Map.entry("use-remainder", UseRemainderComponent::new),
                Map.entry("waxed", WaxedComponent::new),
                Map.entry("weapon", WeaponComponent::new),
                Map.entry("writable-book-content", WritableBookContentComponent::new),
                Map.entry("written-book-content", WrittenBookContentComponent::new)
        );
    }

    @Override
    public Map<String, BiConsumer<ItemStack, StringBuilder>> provideLootItemComponentPropertyApplicators() {
        return Map.<String, BiConsumer<ItemStack, StringBuilder>>ofEntries(
                Map.entry("attack-animation", AttackAnimationComponent::applyProperties),
                Map.entry("attack-range", AttackRangeComponent::applyProperties),
                Map.entry("attribute-modifiers", AttributeModifiersComponent::applyProperties),
                Map.entry("banner-patterns", BannerPatternsComponent::applyProperties),
                Map.entry("base-color", BaseColorComponent::applyProperties),
                Map.entry("blocks-attacks", BlocksAttacksComponent::applyProperties),
                Map.entry("break-sound", BreakSoundComponent::applyProperties),
                Map.entry("bundle-contents", BundleContentsComponent::applyProperties),
                Map.entry("can-break", CanBreakComponent::applyProperties),
                Map.entry("can-place-on", CanPlaceOnComponent::applyProperties),
                Map.entry("charged-projectiles", ChargedProjectilesComponent::applyProperties),
                Map.entry("consumable", ConsumableComponent::applyProperties),
                Map.entry("container", ContainerComponent::applyProperties),
                Map.entry("container-loot", ContainerLootComponent::applyProperties),
                Map.entry("cushion-color", CushionColorComponent::applyProperties),
                Map.entry("custom-model-data", CustomModelDataComponent::applyProperties),
                Map.entry("custom-name", CustomNameComponent::applyProperties),
                Map.entry("damage", DamageComponent::applyProperties),
                Map.entry("damage-resistant", DamageResistantComponent::applyProperties),
                Map.entry("damage-type", DamageTypeComponent::applyProperties),
                Map.entry("death-protection", DeathProtectionComponent::applyProperties),
                Map.entry("dyed-color", DyedColorComponent::applyProperties),
                Map.entry("enchantable", EnchantableComponent::applyProperties),
                Map.entry("enchantment-glint-override", EnchantmentGlintOverrideComponent::applyProperties),
                Map.entry("enchantments", EnchantmentsComponent::applyProperties),
                Map.entry("equippable", EquippableComponent::applyProperties),
                Map.entry("stored-enchantments", StoredEnchantmentsComponent::applyProperties),
                Map.entry("firework-explosion", FireworkExplosionComponent::applyProperties),
                Map.entry("fireworks", FireworksComponent::applyProperties),
                Map.entry("food", FoodComponent::applyProperties),
                Map.entry("glider", GliderComponent::applyProperties),
                Map.entry("intangible-projectile", IntangibleProjectileComponent::applyProperties),
                Map.entry("interact-animation", InteractAnimationComponent::applyProperties),
                Map.entry("item-model", ItemModelComponent::applyProperties),
                Map.entry("item-name", ItemNameComponent::applyProperties),
                Map.entry("jukebox-playable", JukeboxPlayableComponent::applyProperties),
                Map.entry("kinetic-weapon", KineticWeaponComponent::applyProperties),
                Map.entry("lore", LoreComponent::applyProperties),
                Map.entry("map-decorations", MapDecorationsComponent::applyProperties),
                Map.entry("map-id", MapIdComponent::applyProperties),
                Map.entry("map-post-processing", MapPostProcessingComponent::applyProperties),
                Map.entry("max-damage", MaxDamageComponent::applyProperties),
                Map.entry("max-stack-size", MaxStackSizeComponent::applyProperties),
                Map.entry("minimum-attack-charge", MinimumAttackChargeComponent::applyProperties),
                Map.entry("mob-visibility", MobVisibilityComponent::applyProperties),
                Map.entry("note-block-sound", NoteBlockSoundComponent::applyProperties),
                Map.entry("ominous-bottle-amplifier", OminousBottleAmplifierComponent::applyProperties),
                Map.entry("lodestone-tracker", LodestoneTrackerComponent::applyProperties),
                Map.entry("piercing-weapon", PiercingWeaponComponent::applyProperties),
                Map.entry("potion-contents", PotionContentsComponent::applyProperties),
                Map.entry("potion-duration-scale", PotionDurationScaleComponent::applyProperties),
                Map.entry("pot-decorations", PotDecorationsComponent::applyProperties),
                Map.entry("profile", ProfileComponent::applyProperties),
                Map.entry("provides-banner-patterns", ProvidesBannerPatternsComponent::applyProperties),
                Map.entry("provides-pottery-pattern", ProvidesPotteryPatternComponent::applyProperties),
                Map.entry("provides-trim-material", ProvidesTrimMaterialComponent::applyProperties),
                Map.entry("rarity", RarityComponent::applyProperties),
                Map.entry("recipes", RecipesComponent::applyProperties),
                Map.entry("repair-cost", RepairCostComponent::applyProperties),
                Map.entry("repairable", RepairableComponent::applyProperties),
                Map.entry("sign-text-back", SignTextBackComponent::applyProperties),
                Map.entry("sign-text-front", SignTextFrontComponent::applyProperties),
                Map.entry("suspicious-stew-effects", SuspiciousStewEffectsComponent::applyProperties),
                Map.entry("tool", ToolComponent::applyProperties),
                Map.entry("tooltip-display", TooltipDisplayComponent::applyProperties),
                Map.entry("tooltip-style", TooltipStyleComponent::applyProperties),
                Map.entry("trim", TrimComponent::applyProperties),
                Map.entry("unbreakable", UnbreakableComponent::applyProperties),
                Map.entry("use-cooldown", UseCooldownComponent::applyProperties),
                Map.entry("use-effects", UseEffectsComponent::applyProperties),
                Map.entry("use-remainder", UseRemainderComponent::applyProperties),
                Map.entry("waxed", WaxedComponent::applyProperties),
                Map.entry("weapon", WeaponComponent::applyProperties),
                Map.entry("writable-book-content", WritableBookContentComponent::applyProperties),
                Map.entry("written-book-content", WrittenBookContentComponent::applyProperties)
        );
    }

}
