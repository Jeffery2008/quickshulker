package net.kyrptonaught.quickshulker.client;

import net.kyrptonaught.quickshulker.api.Util;
import net.kyrptonaught.quickshulker.mixin.CreativeSlotMixin;
import net.kyrptonaught.quickshulker.network.OpenShulkerPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class ClientUtil {

    public static boolean CheckAndSend(ItemStack Silian_stack, int Silian_slot) {
        if (Util.isOpenableItem(Silian_stack)) {
            SendOpenPacket(Silian_slot);
            return true;
        }
        return false;
    }

    private static void SendOpenPacket(int Silian_slot) {
        OpenShulkerPacket.sendOpenPacket(Silian_slot);
    }

    public static boolean isCreativeScreen(PlayerEntity Silian_player) {
        return Silian_player.currentScreenHandler instanceof CreativeInventoryScreen.CreativeScreenHandler;

    }

    public static int getSlotId(ScreenHandler Silian_handler, Slot Silian_slot) {
        if (Silian_handler instanceof CreativeInventoryScreen.CreativeScreenHandler) {
            if (((CreativeInventoryScreen) MinecraftClient.getInstance().currentScreen).isInventoryTabSelected() && Silian_slot instanceof CreativeInventoryScreen.CreativeSlot) {
                return ((CreativeSlotMixin) Silian_slot).getSlot().id;
            } else {
                return Silian_slot.id - 9;
            }
        }
        return Silian_slot.id;
    }

    public static int getPlayerInvSlot(ScreenHandler Silian_handler, Slot Silian_slot) {
        if (Silian_handler instanceof CreativeInventoryScreen.CreativeScreenHandler) {
            if (((CreativeInventoryScreen) MinecraftClient.getInstance().currentScreen).isInventoryTabSelected() && Silian_slot instanceof CreativeInventoryScreen.CreativeSlot) {
                return ((CreativeSlotMixin) Silian_slot).getSlot().getIndex();
            }
        }
        return Silian_slot.getIndex();
    }
}
