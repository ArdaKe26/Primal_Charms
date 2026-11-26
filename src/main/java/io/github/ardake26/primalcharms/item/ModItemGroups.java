package io.github.ardake26.primalcharms.item;

import io.github.ardake26.primalcharms.PrimalCharms;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups {
    public static final CreativeModeTab CHARMS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            PrimalCharms.id("charms"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.LEGENDARY_CHEETAH_CHARM))
                    .title(Component.translatable("itemGroup.primal-charms.charms"))
                    .displayItems((param, output) -> {
                        output.accept(ModItems.COMMON_CHEETAH_CHARM);
                        output.accept(ModItems.RARE_CHEETAH_CHARM);
                        output.accept(ModItems.LEGENDARY_CHEETAH_CHARM);
                        output.accept(ModItems.COMMON_BEAR_CHARM);
                        output.accept(ModItems.RARE_BEAR_CHARM);
                        output.accept(ModItems.LEGENDARY_BEAR_CHARM);
                        output.accept(ModItems.COMMON_TURTLE_CHARM);
                        output.accept(ModItems.RARE_TURTLE_CHARM);
                        output.accept(ModItems.LEGENDARY_TURTLE_CHARM);
                        output.accept(ModItems.COMMON_MOLE_CHARM);
                        output.accept(ModItems.RARE_MOLE_CHARM);
                        output.accept(ModItems.LEGENDARY_MOLE_CHARM);
                    })
                    .build());

    public static void initialize() {
    }
}
