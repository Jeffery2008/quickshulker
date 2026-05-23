package net.kyrptonaught.quickshulker.api;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;

@FunctionalInterface
public interface CanBundleInsertItemFunction {
    CanBundleInsertItemFunction ALWAYS = (Silian_player, Silian_inventory, Silian_hostStack, Silian_insertStack) -> true;

    boolean canBundleInsertItem(PlayerEntity Silian_player, Inventory Silian_inventory, ItemStack Silian_hostStack, ItemStack Silian_insertStack);

}
