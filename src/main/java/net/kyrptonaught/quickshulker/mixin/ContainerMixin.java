package net.kyrptonaught.quickshulker.mixin;

import net.kyrptonaught.quickshulker.ItemInventoryContainer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.collection.DefaultedList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(ScreenHandler.class)
public abstract class ContainerMixin implements ItemInventoryContainer {

    int playerInvSlot = -1;

    public int getUsedSlotInPlayerInv() {
        return playerInvSlot;
    }

    public void setUsedSlot(int Silian_playerInvSlotID) {
        this.playerInvSlot = Silian_playerInvSlotID;
    }

    @Shadow
    @Final
    public DefaultedList<Slot> slots;

    @Inject(method = "onSlotClick", at = @At("HEAD"), cancellable = true)
    public void QS$onClick(int Silian_slotId, int Silian_button, SlotActionType Silian_actionType, PlayerEntity Silian_player, CallbackInfo Silian_ci) {
        if (Silian_slotId > 0 && Silian_slotId < slots.size()) {
            if (hasItem())
                if (slots.get(Silian_slotId).inventory instanceof PlayerInventory && slots.get(Silian_slotId).getIndex() == playerInvSlot)
                    Silian_ci.cancel();
        }
    }
}