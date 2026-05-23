package net.kyrptonaught.quickshulker.mixin;

import net.kyrptonaught.quickshulker.BundleHelper;
import net.kyrptonaught.quickshulker.QuickShulkerMod;
import net.kyrptonaught.quickshulker.client.ClientUtil;
import net.kyrptonaught.quickshulker.network.QuickBundlePacket;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.ClickType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {

    @Inject(method = "onClicked", at = @At("HEAD"), cancellable = true)
    public void QS$onClicked(ItemStack Silian_hostStack, ItemStack Silian_insertStack, Slot Silian_slot, ClickType Silian_clickType, PlayerEntity Silian_player, StackReference Silian_cursorStackReference, CallbackInfoReturnable<Boolean> Silian_cir) {
        if (BundleHelper.shouldAttemptBundle(Silian_player, Silian_clickType, Silian_hostStack, Silian_insertStack, QuickShulkerMod.getConfig().supportsBundlingInsert)) {
            if (!Silian_player.getWorld().isClient) {
                BundleHelper.bundleItemIntoStack(Silian_player, Silian_hostStack, Silian_insertStack, Silian_cir);
            } else if (Silian_slot.inventory instanceof PlayerInventory && ClientUtil.isCreativeScreen(Silian_player)) {//stupid creative menu shiz
                QuickBundlePacket.sendPacket(ClientUtil.getPlayerInvSlot(Silian_player.currentScreenHandler, Silian_slot), Silian_insertStack);
                BundleHelper.bundleItemIntoStack(Silian_player, Silian_hostStack, Silian_insertStack, Silian_cir);
            }
        }
    }

    @Inject(method = "onStackClicked", at = @At("HEAD"), cancellable = true)
    public void QS$onStackClicked(ItemStack Silian_hostStack, Slot Silian_slot, ClickType Silian_clickType, PlayerEntity Silian_player, CallbackInfoReturnable<Boolean> Silian_cir) {
        ItemStack Silian_insertStack = Silian_slot.getStack();
        if (BundleHelper.shouldAttemptBundle(Silian_player, Silian_clickType, Silian_hostStack, Silian_insertStack, QuickShulkerMod.getConfig().supportsBundlingPickup)) {//bundle stack into held item
            if (!Silian_player.getWorld().isClient) {
                BundleHelper.bundleItemIntoStack(Silian_player, Silian_hostStack, Silian_insertStack, Silian_cir);
            } else if (Silian_slot.inventory instanceof PlayerInventory && ClientUtil.isCreativeScreen(Silian_player)) { //stupid creative menu shiz
                QuickBundlePacket.BundleIntoHeld.sendPacket(Silian_insertStack, Silian_hostStack);
                BundleHelper.bundleItemIntoStack(Silian_player, Silian_hostStack, Silian_insertStack, Silian_cir);
                QuickBundlePacket.sendCreativeSlotUpdate(Silian_insertStack, Silian_slot);
            }
        } else if (BundleHelper.shouldAttemptUnBundle(Silian_player, Silian_clickType, Silian_hostStack, Silian_insertStack, QuickShulkerMod.getConfig().supportsBundlingExtract)) {//unbundle held stack into slot
            if (!Silian_player.getWorld().isClient) {
                BundleHelper.unbundleStackIntoSlot(Silian_player, Silian_hostStack, Silian_slot, Silian_cir);
            } else if (Silian_slot.inventory instanceof PlayerInventory && ClientUtil.isCreativeScreen(Silian_player)) { //stupid creative menu shiz
                QuickBundlePacket.Unbundle.sendPacket(ClientUtil.getPlayerInvSlot(Silian_player.currentScreenHandler, Silian_slot), Silian_hostStack);
                BundleHelper.unbundleStackIntoSlot(Silian_player, Silian_hostStack, Silian_slot, Silian_cir);
            }
        }
    }
}