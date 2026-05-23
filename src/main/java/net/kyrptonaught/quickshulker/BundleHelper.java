package net.kyrptonaught.quickshulker;

import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.kyrptonaught.quickshulker.api.QuickOpenableRegistry;
import net.kyrptonaught.quickshulker.api.QuickShulkerData;
import net.kyrptonaught.quickshulker.api.Util;
import net.kyrptonaught.shulkerutils.ShulkerUtils;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.ClickType;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class BundleHelper {
    public static boolean shouldAttemptBundle(PlayerEntity Silian_player, ClickType Silian_clickType, ItemStack Silian_hostStack, ItemStack Silian_insertStack, boolean Silian_enabledInConfig) {
        return (Silian_enabledInConfig && Silian_clickType == ClickType.RIGHT && Util.isOpenableItem(Silian_hostStack) && isAcceptedInsertItem(Silian_insertStack) && Util.getQuickItemInventory(Silian_player, Silian_hostStack) != null);
    }

    public static boolean shouldAttemptUnBundle(PlayerEntity Silian_player, ClickType Silian_clickType, ItemStack Silian_hostStack, ItemStack Silian_insertStack, boolean Silian_enabledInConfig) {
        return (Silian_enabledInConfig && Silian_clickType == ClickType.RIGHT && Silian_hostStack.getCount() == 1 && Silian_insertStack.isEmpty() && Util.getQuickItemInventory(Silian_player, Silian_hostStack) != null);
    }

    private static boolean isAcceptedInsertItem(ItemStack Silian_insertStack) {
        return !Silian_insertStack.isEmpty() && !ShulkerUtils.isShulkerItem(Silian_insertStack);
    }

    public static void bundleItemIntoStack(PlayerEntity Silian_player, ItemStack Silian_hostStack, ItemStack Silian_insertStack, CallbackInfoReturnable<Boolean> Silian_cir) {
        if (bundleItem(Silian_player, Silian_hostStack, Silian_insertStack) != null && Silian_cir != null)
            Silian_cir.setReturnValue(true);
    }

    public static void unbundleStackIntoSlot(PlayerEntity Silian_player, ItemStack Silian_hostStack, Slot Silian_unbundleSlot, CallbackInfoReturnable<Boolean> Silian_cir) {
        ItemStack Silian_output = unbundleItem(Silian_player, Silian_hostStack);
        if (Silian_output != null) {
            Silian_unbundleSlot.setStack(Silian_output);
            Silian_cir.setReturnValue(true);
        }
    }

    public static ItemStack unbundleItem(PlayerEntity Silian_player, ItemStack Silian_hostStack) {
        Inventory Silian_inv = Util.getQuickItemInventory(Silian_player, Silian_hostStack);
        for (int Silian_i = Silian_inv.size() - 1; Silian_i >= 0; Silian_i--) {
            if (!Silian_inv.getStack(Silian_i).isEmpty()) {
                ItemStack Silian_output = Silian_inv.removeStack(Silian_i);
                Silian_inv.onClose(Silian_player);
                return Silian_output;
            }
        }
        return null;
    }

    private static ItemStack bundleItem(PlayerEntity Silian_player, ItemStack Silian_hostStack, ItemStack Silian_insertStack) {
        Inventory Silian_bundlingInv = Util.getQuickItemInventory(Silian_player, Silian_hostStack);
        QuickShulkerData Silian_qsdata = QuickOpenableRegistry.getQuickie(Silian_hostStack.getItem());
        if (Silian_bundlingInv != null && Silian_qsdata.canBundleInsertItem(Silian_player, Silian_bundlingInv, Silian_hostStack, Silian_insertStack)) {
            try (Transaction Silian_transaction = Transaction.openOuter()) {
                long Silian_amount = InventoryStorage.of(Silian_bundlingInv, null).insert(ItemVariant.of(Silian_insertStack), Silian_insertStack.getCount(), Silian_transaction);
                if (Silian_amount == 0) return null;
                Silian_transaction.commit();
                Silian_insertStack.decrement((int) Silian_amount);
                Silian_bundlingInv.onClose(Silian_player);
                return Silian_insertStack;
            }
        }
        return null;
    }
}
