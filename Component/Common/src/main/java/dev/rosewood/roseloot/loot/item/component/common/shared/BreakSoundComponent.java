package dev.rosewood.roseloot.loot.item.component.common.shared;

import dev.rosewood.roseloot.loot.context.LootContext;
import dev.rosewood.roseloot.loot.item.component.LootItemComponent;
import dev.rosewood.roseloot.provider.StringProvider;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import net.kyori.adventure.key.Key;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;

public class BreakSoundComponent implements LootItemComponent {

    private final StringProvider key;

    public BreakSoundComponent(ConfigurationSection section) {
        this.key = StringProvider.fromSection(section, "break-sound", null);
    }

    @Override
    public void apply(ItemStack itemStack, LootContext context) {
        if (this.key != null) {
            Sound sound = RegistryAccess.registryAccess().getRegistry(RegistryKey.SOUND_EVENT).get(Key.key(this.key.get(context).toLowerCase()));
            if (sound != null)
                itemStack.setData(DataComponentTypes.BREAK_SOUND, sound);
        }
    }

    public static void applyProperties(ItemStack itemStack, StringBuilder stringBuilder) {
        if (!itemStack.isDataOverridden(DataComponentTypes.BREAK_SOUND))
            return;

        Sound breakSound = itemStack.getData(DataComponentTypes.BREAK_SOUND);
        if (breakSound != null) {
            Key soundKey = RegistryAccess.registryAccess().getRegistry(RegistryKey.SOUND_EVENT).getKey(breakSound);
            if (soundKey != null)
                stringBuilder.append("break-sound: ").append(soundKey.asMinimalString()).append('\n');
        }
    }

}
