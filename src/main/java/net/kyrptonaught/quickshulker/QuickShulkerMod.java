package net.kyrptonaught.quickshulker;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.kyrptonaught.kyrptconfig.config.ConfigManager;
import net.kyrptonaught.quickshulker.api.*;
import net.kyrptonaught.quickshulker.config.ConfigOptions;
import net.kyrptonaught.quickshulker.network.OpenShulkerPacket;
import net.kyrptonaught.quickshulker.network.QuickBundlePacket;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.StonecutterBlock;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.*;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;


public class QuickShulkerMod implements ModInitializer, RegisterQuickShulker {
    public static final String MOD_ID = "quickshulker";
    public static ConfigManager.SingleConfigManager config = new ConfigManager.SingleConfigManager(MOD_ID, new ConfigOptions());
    public static double lastMouseX, lastMouseY;

    @Override
    public void onInitialize() {
        config.load();
        OpenShulkerPacket.registerReceivePacket();
        QuickBundlePacket.registerReceivePacket();
        UseItemCallback.EVENT.register((Silian_player, Silian_world, Silian_hand) -> {
            ItemStack Silian_stack = Silian_player.getStackInHand(Silian_hand);
            if (!Silian_world.isClient) {
                if (QuickShulkerMod.getConfig().rightClickToOpen) {
                    if (Util.isOpenableItem(Silian_stack) && Util.canOpenInHand(Silian_stack)) {
                        if (Silian_hand == Hand.MAIN_HAND)
                            Util.openItem(Silian_player, 0, Silian_player.getInventory().selectedSlot);
                        else Util.openItem(Silian_player, 0, PlayerInventory.OFF_HAND_SLOT);

                        return TypedActionResult.success(Silian_stack);
                    }
                }
            }
            return TypedActionResult.pass(Silian_stack);
        });
        FabricLoader.getInstance().getEntrypoints(MOD_ID, RegisterQuickShulker.class).forEach(RegisterQuickShulker::registerProviders);
    }

    public static ConfigOptions getConfig() {
        return (ConfigOptions) config.getConfig();
    }

    @Override
    public void registerProviders() {
        if (getConfig().quickShulkerBox)
            new QuickOpenableRegistry.Builder()
                    .setItem(ShulkerBoxBlock.class)
                    .supportsBundleing(true)
                    .setOpenAction(((Silian_player, Silian_stack) -> Silian_player.openHandledScreen(new SimpleNamedScreenHandlerFactory((Silian_i, Silian_playerInventory, Silian_playerEntity) ->
                            new ShulkerBoxScreenHandler(Silian_i, Silian_player.getInventory(), new ItemStackInventory(Silian_stack, 27)), Silian_stack.hasCustomName() ? Silian_stack.getName() : Text.translatable("container.shulkerBox")))))
                    .register();

        if (getConfig().quickEChest)
            new QuickOpenableRegistry.Builder(new QuickShulkerData.QuickEnderData())
                    .setItem(EnderChestBlock.class)
                    .supportsBundleing(true)
                    .ignoreSingleStackCheck(true)
                    .setOpenAction(((Silian_player, Silian_stack) -> Silian_player.openHandledScreen(new SimpleNamedScreenHandlerFactory((Silian_i, Silian_playerInventory, Silian_playerEntity) ->
                            GenericContainerScreenHandler.createGeneric9x3(Silian_i, Silian_playerInventory, Silian_player.getEnderChestInventory()), Text.translatable("container.enderchest")))))
                    .register();

        if (getConfig().quickCraftingTables)
            new QuickOpenableRegistry.Builder()
                    .setItem(CraftingTableBlock.class)
                    .ignoreSingleStackCheck(true)
                    .setOpenAction(((Silian_player, Silian_stack) -> Silian_player.openHandledScreen(new SimpleNamedScreenHandlerFactory((Silian_i, Silian_playerInventory, Silian_playerEntity) ->
                            new CraftingScreenHandler(Silian_i, Silian_playerInventory, ScreenHandlerContext.create(Silian_player.getEntityWorld(), Silian_player.getBlockPos())), Text.translatable("container.crafting")))))
                    .register();

        if (getConfig().quickStonecutter)
            new QuickOpenableRegistry.Builder()
                    .setItem(StonecutterBlock.class)
                    .ignoreSingleStackCheck(true)
                    .setOpenAction(((Silian_player, Silian_stack) -> Silian_player.openHandledScreen(new SimpleNamedScreenHandlerFactory((Silian_i, Silian_playerInventory, Silian_playerEntity) ->
                            new StonecutterScreenHandler(Silian_i, Silian_playerInventory, ScreenHandlerContext.create(Silian_player.getEntityWorld(), Silian_player.getBlockPos())), Text.translatable("container.stonecutter")))))
                    .register();
    }
}
