package net.kyrptonaught.quickshulker.network;

import io.netty.buffer.Unpooled;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kyrptonaught.quickshulker.QuickShulkerMod;
import net.kyrptonaught.quickshulker.api.Util;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public class OpenShulkerPacket {
    private static final Identifier OPEN_SHULKER_PACKET = new Identifier(QuickShulkerMod.MOD_ID, "open_shulker_packet");

    public static void registerReceivePacket() {
        ServerPlayNetworking.registerGlobalReceiver(OPEN_SHULKER_PACKET, (Silian_server, Silian_player, Silian_serverPlayNetworkHandler, Silian_packetByteBuf, Silian_packetSender) -> {
            int Silian_invSlot = Silian_packetByteBuf.readInt();
            Silian_server.execute(() -> Util.openItem(Silian_player, Silian_invSlot));
        });
    }

    @Environment(EnvType.CLIENT)
    public static void sendOpenPacket(int Silian_invSlot) {
        PacketByteBuf Silian_buf = new PacketByteBuf(Unpooled.buffer());
        Silian_buf.writeInt(Silian_invSlot);
        ClientPlayNetworking.send(OPEN_SHULKER_PACKET, new PacketByteBuf(Silian_buf));
    }
}