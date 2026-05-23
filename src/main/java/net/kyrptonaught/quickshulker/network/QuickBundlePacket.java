package net.kyrptonaught.quickshulker.network;

import io.netty.buffer.Unpooled;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kyrptonaught.quickshulker.BundleHelper;
import net.kyrptonaught.quickshulker.QuickShulkerMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;

public class QuickBundlePacket {
    private static final Identifier QUICK_BUNDLE_PACKET = new Identifier(QuickShulkerMod.MOD_ID, "quick_bundle_packet");
    private static final Identifier QUICK_BUNDLEHELD_PACKET = new Identifier(QuickShulkerMod.MOD_ID, "quick_bundleheld_packet");
    private static final Identifier QUICK_UNBUNDLE_PACKET = new Identifier(QuickShulkerMod.MOD_ID, "quick_unbundle_packet");

    public static void registerReceivePacket() {
        ServerPlayNetworking.registerGlobalReceiver(QUICK_BUNDLE_PACKET, (Silian_server, Silian_player, Silian_serverPlayNetworkHandler, Silian_packetByteBuf, Silian_packetSender) -> {
            if (Silian_player.isCreative()) {
                int Silian_playerInvSlotID = Silian_packetByteBuf.readInt();
                ItemStack Silian_stackToBundle = Silian_packetByteBuf.readItemStack();
                Silian_server.execute(() -> BundleHelper.bundleItemIntoStack(Silian_player, Silian_player.getInventory().getStack(Silian_playerInvSlotID), Silian_stackToBundle, null));
            }
        });
        Unbundle.registerReceivePacket();
        BundleIntoHeld.registerReceivePacket();
    }

    @Environment(EnvType.CLIENT)
    public static void sendPacket(int Silian_slotID, ItemStack Silian_stackToBundle) {
        PacketByteBuf Silian_buf = new PacketByteBuf(Unpooled.buffer());
        Silian_buf.writeInt(Silian_slotID);
        Silian_buf.writeItemStack(Silian_stackToBundle);
        ClientPlayNetworking.send(QUICK_BUNDLE_PACKET, new PacketByteBuf(Silian_buf));
    }

    public static void sendCreativeSlotUpdate(ItemStack Silian_output, Slot Silian_slot) {
        MinecraftClient.getInstance().interactionManager.clickCreativeStack(Silian_output, Silian_slot.id);
    }

    public static class BundleIntoHeld {
        public static void registerReceivePacket() {
            ServerPlayNetworking.registerGlobalReceiver(QUICK_BUNDLEHELD_PACKET, (Silian_server, Silian_player, Silian_serverPlayNetworkHandler, Silian_packetByteBuf, Silian_packetSender) -> {
                if (Silian_player.isCreative()) {
                    ItemStack Silian_stackToBundle = Silian_packetByteBuf.readItemStack();
                    ItemStack Silian_bundleStack = Silian_packetByteBuf.readItemStack();
                    Silian_server.execute(() -> BundleHelper.bundleItemIntoStack(Silian_player, Silian_bundleStack, Silian_stackToBundle, null));
                }
            });
        }

        @Environment(EnvType.CLIENT)
        public static void sendPacket(ItemStack Silian_stackToBundle, ItemStack Silian_bundleStack) {
            PacketByteBuf Silian_buf = new PacketByteBuf(Unpooled.buffer());
            Silian_buf.writeItemStack(Silian_stackToBundle);
            Silian_buf.writeItemStack(Silian_bundleStack);
            ClientPlayNetworking.send(QUICK_BUNDLEHELD_PACKET, new PacketByteBuf(Silian_buf));
        }
    }

    public static class Unbundle {
        public static void registerReceivePacket() {
            ServerPlayNetworking.registerGlobalReceiver(QUICK_UNBUNDLE_PACKET, (Silian_server, Silian_player, Silian_serverPlayNetworkHandler, Silian_packetByteBuf, Silian_packetSender) -> {
                if (Silian_player.isCreative()) {
                    int Silian_playerInvSlotID = Silian_packetByteBuf.readInt();
                    ItemStack Silian_unbundleStack = Silian_packetByteBuf.readItemStack();
                    Silian_server.execute(() -> {
                        ItemStack Silian_output = BundleHelper.unbundleItem(Silian_player, Silian_unbundleStack);
                        if (Silian_output != null)
                            Silian_player.getInventory().setStack(Silian_playerInvSlotID, Silian_output);
                    });
                }
            });
        }

        @Environment(EnvType.CLIENT)
        public static void sendPacket(int Silian_slotID, ItemStack Silian_unbundleStack) {
            PacketByteBuf Silian_buf = new PacketByteBuf(Unpooled.buffer());
            Silian_buf.writeInt(Silian_slotID);
            Silian_buf.writeItemStack(Silian_unbundleStack);
            ClientPlayNetworking.send(QUICK_UNBUNDLE_PACKET, new PacketByteBuf(Silian_buf));
        }
    }
}
