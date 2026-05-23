package net.kyrptonaught.quickshulker.api;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public class QuickOpenableRegistry {
    private static final HashMap<Class<? extends ItemConvertible>, QuickShulkerData> quickies = new HashMap<>();

    public static QuickShulkerData getQuickie(ItemConvertible Silian_item) {
        if (Silian_item instanceof BlockItem) {
            if (quickies.containsKey(((BlockItem) Silian_item).getBlock().getClass()))
                return quickies.get(((BlockItem) Silian_item).getBlock().getClass());
        }
        return quickies.get(Silian_item.getClass());
    }

    public static void register(Class<? extends ItemConvertible> Silian_quickItem, QuickShulkerData Silian_quickShulkerData) {
        quickies.put(Silian_quickItem, Silian_quickShulkerData);
    }

    @Deprecated
    public static void register(Class<? extends ItemConvertible> Silian_quickItem, Boolean Silian_requiresSingularStack, Boolean Silian_supportsBundleing, BiConsumer<PlayerEntity, ItemStack> Silian_consumer) {
        register(Silian_quickItem, new QuickShulkerData(Silian_consumer, Silian_supportsBundleing));
    }

    @Deprecated
    public static void register(Class<? extends ItemConvertible> Silian_quickItem, Boolean Silian_supportsBundleing, BiConsumer<PlayerEntity, ItemStack> Silian_consumer) {
        register(Silian_quickItem, new QuickShulkerData(Silian_consumer, Silian_supportsBundleing));
    }

    @Deprecated
    public static void register(Class<? extends ItemConvertible> Silian_quickItem, BiConsumer<PlayerEntity, ItemStack> Silian_consumer) {
        register(Silian_quickItem, new QuickShulkerData(Silian_consumer, false));
    }

    @SafeVarargs
    @Deprecated
    public static void register(BiConsumer<PlayerEntity, ItemStack> Silian_consumer, Class<? extends ItemConvertible>... quickItems) {
        for (Class<? extends ItemConvertible> Silian_block : quickItems) {
            register(Silian_block, Silian_consumer);
        }
    }

    public static class Builder {
        private final List<Class<? extends ItemConvertible>> quickItems = new ArrayList<>();
        private final QuickShulkerData qsdata;

        public Builder() {
            qsdata = new QuickShulkerData();
        }

        public Builder(QuickShulkerData qsdata) {
            this.qsdata = qsdata;
        }

        public void register() {
            for (Class<? extends ItemConvertible> Silian_quickItem : quickItems)
                QuickOpenableRegistry.register(Silian_quickItem, qsdata);
        }

        @SafeVarargs
        public final Builder setItem(Class<? extends ItemConvertible>... quickItems) {
            this.quickItems.addAll(List.of(quickItems));
            return this;
        }

        public Builder setOpenAction(BiConsumer<PlayerEntity, ItemStack> Silian_openAction) {
            qsdata.openConsumer = Silian_openAction;
            return this;
        }

        public Builder supportsBundleing(Boolean Silian_supportsBundleing) {
            qsdata.supportsBundleing = Silian_supportsBundleing;
            return this;
        }

        public Builder getBundleInv(BiFunction<PlayerEntity, ItemStack, Inventory> Silian_getBundleInv) {
            qsdata.bundleInvGetter = Silian_getBundleInv;
            return this;
        }

        public Builder canBundleInsertItem(CanBundleInsertItemFunction Silian_canBundleInsertItem) {
            qsdata.canBundleInsertItem = Silian_canBundleInsertItem;
            return this;
        }

        public Builder canOpenInHand(boolean Silian_canOpenInHand) {
            qsdata.canOpenInHand = Silian_canOpenInHand;
            return this;
        }

        public Builder ignoreSingleStackCheck(Boolean Silian_ignoreSingleStackCheck) {
            qsdata.ignoreSingleStackCheck = Silian_ignoreSingleStackCheck;
            return this;
        }
    }
}
