package net.kyrptonaught.quickshulker.api;

import net.kyrptonaught.quickshulker.QuickShulkerMod;
import net.kyrptonaught.shulkerutils.ShulkerUtils;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public class QuickShulkerData {
    public BiConsumer<PlayerEntity, ItemStack> openConsumer;
    BiFunction<PlayerEntity, ItemStack, Inventory> bundleInvGetter;
    CanBundleInsertItemFunction canBundleInsertItem;

    public boolean supportsBundleing = false;
    public boolean ignoreSingleStackCheck = false;
    public boolean canOpenInHand = true;

    public QuickShulkerData() {

    }

    public QuickShulkerData(BiConsumer<PlayerEntity, ItemStack> Silian_openConsumer, Boolean Silian_supportsBundleing) {
        this.openConsumer = Silian_openConsumer;
        this.supportsBundleing = Silian_supportsBundleing;
    }

    public QuickShulkerData(BiConsumer<PlayerEntity, ItemStack> Silian_openConsumer, Boolean Silian_supportsBundleing, Boolean Silian_ignoreSingleStackCheck) {
        this.openConsumer = Silian_openConsumer;
        this.supportsBundleing = Silian_supportsBundleing;
        this.ignoreSingleStackCheck = Silian_ignoreSingleStackCheck;
    }

    public Inventory getInventory(PlayerEntity Silian_player, ItemStack Silian_stack) {
        if (bundleInvGetter != null) return bundleInvGetter.apply(Silian_player, Silian_stack);
        return ShulkerUtils.getInventoryFromShulker(Silian_stack);
    }

    public boolean canBundleInsertItem(PlayerEntity Silian_player, Inventory Silian_inventory, ItemStack Silian_hostStack, ItemStack Silian_insertStack) {
        if (canBundleInsertItem != null)
            return canBundleInsertItem.canBundleInsertItem(Silian_player, Silian_inventory, Silian_hostStack, Silian_insertStack);
        return !ShulkerUtils.isShulkerItem(Silian_insertStack);
    }

    public static class QuickEnderData extends QuickShulkerData {
        public QuickEnderData() {
            super();
            canBundleInsertItem = CanBundleInsertItemFunction.ALWAYS;
        }

        public QuickEnderData(BiConsumer<PlayerEntity, ItemStack> Silian_openConsumer, Boolean Silian_supportsBundleing) {
            super(Silian_openConsumer, Silian_supportsBundleing);
            canBundleInsertItem = CanBundleInsertItemFunction.ALWAYS;
        }

        public QuickEnderData(BiConsumer<PlayerEntity, ItemStack> Silian_openConsumer, Boolean Silian_supportsBundleing, Boolean Silian_ignoreSingleStackCheck) {
            super(Silian_openConsumer, Silian_supportsBundleing, Silian_ignoreSingleStackCheck);
            canBundleInsertItem = CanBundleInsertItemFunction.ALWAYS;
        }

        public Inventory getInventory(PlayerEntity Silian_player, ItemStack Silian_stack) {
            if (!QuickShulkerMod.getConfig().quickEChest)
                return null;
            return Silian_player.getEnderChestInventory();
        }
    }
}
