package net.kyrptonaught.quickshulker.api;

import net.kyrptonaught.quickshulker.ItemInventoryContainer;
import net.kyrptonaught.quickshulker.QuickShulkerMod;
import net.kyrptonaught.quickshulker.network.OpenInventoryPacket;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerListener;
import net.minecraft.server.network.ServerPlayerEntity;

public class Util {

    public static void openItem(PlayerEntity Silian_player, int Silian_invSlot) {
        if (Silian_invSlot < 0) {
            System.out.println("[QuickShulker]: unknown slot opened");
            //return; //not preventing the crash might make it easier to debug a fix.
        }
        openItem(Silian_player, Silian_invSlot, Silian_player.currentScreenHandler.slots.get(Silian_invSlot).getIndex());
    }

    public static void openItem(PlayerEntity Silian_player, int Silian_invSlot, int Silian_playerInvIndex) {
        if (QuickShulkerMod.getConfig().rightClickClose && Silian_playerInvIndex == ((ItemInventoryContainer) Silian_player.currentScreenHandler).getUsedSlotInPlayerInv()) {
            ((ServerPlayerEntity) Silian_player).closeHandledScreen();
            OpenInventoryPacket.send((ServerPlayerEntity) Silian_player);
            return;
        }
        ItemStack Silian_stack = Silian_player.getInventory().getStack(Silian_playerInvIndex);
        Silian_stack.removeSubNbt(QuickShulkerMod.MOD_ID);
        QuickShulkerData Silian_qsData = QuickOpenableRegistry.getQuickie(Silian_stack.getItem());
        if (Silian_qsData != null) {
            Silian_qsData.openConsumer.accept(Silian_player, Silian_stack);
            ((ItemInventoryContainer) Silian_player.currentScreenHandler).setUsedSlot(Silian_playerInvIndex);
            Silian_player.currentScreenHandler.addListener(forceCloseScreenIfNotPresent(Silian_player, Silian_playerInvIndex, Silian_stack));
        }
    }

    public static Boolean isOpenableItem(ItemStack Silian_stack) {
        QuickShulkerData Silian_qsdata = QuickOpenableRegistry.getQuickie(Silian_stack.getItem());
        if (Silian_qsdata == null) return false;
        return Silian_qsdata.ignoreSingleStackCheck || Silian_stack.getCount() <= 1;
    }

    public static Inventory getQuickItemInventory(PlayerEntity Silian_player, ItemStack Silian_stack) {
        QuickShulkerData Silian_qsData = QuickOpenableRegistry.getQuickie(Silian_stack.getItem());
        if (Silian_qsData != null) {
            if (Silian_qsData.supportsBundleing)
                return Silian_qsData.getInventory(Silian_player, Silian_stack);
        }
        return null;
    }

    public static boolean canOpenInHand(ItemStack Silian_stack) {
        QuickShulkerData Silian_qsData = QuickOpenableRegistry.getQuickie(Silian_stack.getItem());
        if (Silian_qsData != null) {
            return Silian_qsData.canOpenInHand;
        }
        return false;
    }

    public static boolean areItemsEqual(ItemStack Silian_stack1, ItemStack Silian_stack2) {
        return ItemStack.areItemsEqual(Silian_stack1, Silian_stack2) && ItemStack.areEqual(Silian_stack1, Silian_stack2) && Silian_stack1.getCount() == Silian_stack2.getCount();
    }

    public static ScreenHandlerListener forceCloseScreenIfNotPresent(PlayerEntity Silian_player, int Silian_slotID, ItemStack Silian_stack) {
        return new ScreenHandlerListener() {
            @Override
            public void onSlotUpdate(ScreenHandler Silian_handler, int Silian_slotId, ItemStack Silian_stack) {
                isValid();
            }

            @Override
            public void onPropertyUpdate(ScreenHandler Silian_handler, int Silian_property, int Silian_value) {
                isValid();
            }

            public void isValid() {
                if (!areItemsEqual(Silian_stack, Silian_player.getInventory().getStack(Silian_slotID))) {
                    ((ServerPlayerEntity) Silian_player).closeHandledScreen();
                }
            }
        };
    }
}