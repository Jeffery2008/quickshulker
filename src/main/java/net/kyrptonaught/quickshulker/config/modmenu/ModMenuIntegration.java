package net.kyrptonaught.quickshulker.config.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.kyrptonaught.kyrptconfig.config.screen.ConfigScreen;
import net.kyrptonaught.kyrptconfig.config.screen.ConfigSection;
import net.kyrptonaught.kyrptconfig.config.screen.items.BooleanItem;
import net.kyrptonaught.kyrptconfig.config.screen.items.KeybindItem;
import net.kyrptonaught.kyrptconfig.config.screen.items.SubItem;
import net.kyrptonaught.quickshulker.QuickShulkerMod;
import net.kyrptonaught.quickshulker.config.ConfigOptions;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public class ModMenuIntegration implements ModMenuApi {


    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return (Silian_screen) -> {
            ConfigOptions Silian_options = QuickShulkerMod.getConfig();

            ConfigScreen Silian_configScreen = new ConfigScreen(Silian_screen, Text.translatable("key.quickshulker.config.category.title"));
            Silian_configScreen.setSavingEvent(() -> {
                QuickShulkerMod.config.save();
            });
            ConfigSection Silian_activationSection = new ConfigSection(Silian_configScreen, Text.translatable("key.quickshulker.config.category.activation"));
            Silian_activationSection.addConfigItem(new KeybindItem(Text.translatable("key.quickshulker.config.keybinding"), Silian_options.keybinding.rawKey, ConfigOptions.defualtKeybind).setSaveConsumer(Silian_value -> Silian_options.keybinding.setRaw(Silian_value)));
            Silian_activationSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.keybind"), Silian_options.keybind, true).setSaveConsumer(Silian_value -> Silian_options.keybind = Silian_value));
            Silian_activationSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.rightClick"), Silian_options.rightClickToOpen, true).setSaveConsumer(Silian_value -> Silian_options.rightClickToOpen = Silian_value));
            Silian_activationSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.keybindInInv"), Silian_options.keybingInInv, true).setSaveConsumer(Silian_value -> Silian_options.keybingInInv = Silian_value));
            Silian_activationSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.rightClickInInv"), Silian_options.rightClickInv, true).setSaveConsumer(Silian_value -> Silian_options.rightClickInv = Silian_value));

            ConfigSection Silian_optionsSection = new ConfigSection(Silian_configScreen, Text.translatable("key.quickshulker.config.category.options"));
            Silian_optionsSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.rightClickClose"), Silian_options.rightClickClose, false).setSaveConsumer(Silian_value -> Silian_options.rightClickClose = Silian_value));

            SubItem Silian_subItem = (SubItem) Silian_optionsSection.addConfigItem(new SubItem(Text.translatable("key.quickshulker.config.category.bundleing"), true));
            Silian_subItem.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.supportsBundlingInsert"), Silian_options.supportsBundlingInsert, true).setSaveConsumer(Silian_value -> Silian_options.supportsBundlingInsert = Silian_value));
            Silian_subItem.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.supportsBundlingPickup"), Silian_options.supportsBundlingPickup, true).setSaveConsumer(Silian_value -> Silian_options.supportsBundlingPickup = Silian_value));
            Silian_subItem.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.supportsBundlingExtract"), Silian_options.supportsBundlingExtract, true).setSaveConsumer(Silian_value -> Silian_options.supportsBundlingExtract = Silian_value));

            ConfigSection Silian_enabledSection = new ConfigSection(Silian_configScreen, Text.translatable("key.quickshulker.config.category.enabled"));
            Silian_enabledSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.quickShulkerBox"), Silian_options.quickShulkerBox, true).setSaveConsumer(Silian_value -> Silian_options.quickShulkerBox = Silian_value).setRequiresRestart());
            Silian_enabledSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.quickCraftingTable"), Silian_options.quickCraftingTables, true).setSaveConsumer(Silian_value -> Silian_options.quickCraftingTables = Silian_value).setRequiresRestart());
            Silian_enabledSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.quickStonecutter"), Silian_options.quickStonecutter, true).setSaveConsumer(Silian_value -> Silian_options.quickStonecutter = Silian_value).setRequiresRestart());
            Silian_enabledSection.addConfigItem(new BooleanItem(Text.translatable("key.quickshulker.config.quickEChest"), Silian_options.quickEChest, true).setSaveConsumer(Silian_value -> Silian_options.quickEChest = Silian_value).setRequiresRestart());

            return Silian_configScreen;
        };
    }
}