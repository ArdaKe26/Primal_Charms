package io.github.ardake26.primalcharms.loot;

import static io.github.ardake26.primalcharms.ModConstants.LOOT_TABLE_RATES.*;
import io.github.ardake26.primalcharms.item.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

public class ModLootTable {
        public static void initialize() {
                LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
                        if (!source.isBuiltin()) {
                                return;
                        }
                        if (key.equals(BuiltInLootTables.VILLAGE_SAVANNA_HOUSE)) {
                                addItemToPool(tableBuilder, ModItems.COMMON_CHEETAH_CHARM,
                                                COMMON_CHEETAH_SAVANNA_VILLAGE);
                                addItemToPool(tableBuilder, ModItems.RARE_CHEETAH_CHARM,
                                                RARE_CHEETAH_SAVANNA_VILLAGE);
                        }
                        if (key.equals(BuiltInLootTables.VILLAGE_DESERT_HOUSE)) {
                                addItemToPool(tableBuilder, ModItems.COMMON_CHEETAH_CHARM,
                                                COMMON_CHEETAH_DESERT_VILLAGE);
                                addItemToPool(tableBuilder, ModItems.RARE_CHEETAH_CHARM,
                                                RARE_CHEETAH_DESERT_VILLAGE);
                        }
                        if (key.equals(BuiltInLootTables.DESERT_PYRAMID)) {
                                addItemToPool(tableBuilder, ModItems.RARE_CHEETAH_CHARM,
                                                RARE_CHEETAH_DESERT_PYRAMID);
                                addItemToPool(tableBuilder, ModItems.LEGENDARY_CHEETAH_CHARM,
                                                LEGENDARY_CHEETAH_DESERT_PYRAMID);
                        }
                        if (key.equals(BuiltInLootTables.JUNGLE_TEMPLE)) {
                                addItemToPool(tableBuilder, ModItems.RARE_CHEETAH_CHARM,
                                                RARE_CHEETAH_JUNGLE_TEMPLE);
                                addItemToPool(tableBuilder, ModItems.LEGENDARY_CHEETAH_CHARM,
                                                LEGENDARY_CHEETAH_JUNGLE_TEMPLE);
                        }

                        // ----------------------------------------------------------------------------------------------

                        if (key.equals(BuiltInLootTables.VILLAGE_TAIGA_HOUSE)) {
                                addItemToPool(tableBuilder, ModItems.COMMON_BEAR_CHARM,
                                                COMMON_BEAR_TAIGA_VILLAGE);
                                addItemToPool(tableBuilder, ModItems.RARE_BEAR_CHARM,
                                                RARE_BEAR_TAIGA_VILLAGE);
                        }
                        if (key.equals(BuiltInLootTables.VILLAGE_SNOWY_HOUSE)) {
                                addItemToPool(tableBuilder, ModItems.COMMON_BEAR_CHARM,
                                                COMMON_BEAR_SNOWY_VILLAGE);
                                addItemToPool(tableBuilder, ModItems.RARE_BEAR_CHARM,
                                                RARE_BEAR_SNOWY_VILLAGE);
                        }
                        if (key.equals(BuiltInLootTables.IGLOO_CHEST)) {
                                addItemToPool(tableBuilder, ModItems.RARE_BEAR_CHARM,
                                                RARE_BEAR_IGLOO);
                                addItemToPool(tableBuilder, ModItems.LEGENDARY_BEAR_CHARM,
                                                LEGENDARY_BEAR_IGLOO);
                        }
                        if (key.equals(BuiltInLootTables.WOODLAND_MANSION)) {
                                addItemToPool(tableBuilder, ModItems.RARE_BEAR_CHARM,
                                                RARE_BEAR_WOODLAND_MANSION);
                                addItemToPool(tableBuilder, ModItems.LEGENDARY_BEAR_CHARM,
                                                LEGENDARY_BEAR_WOODLAND_MANSION);
                        }

                        // ---------------------------------------------------------------------------

                        if (key.equals(BuiltInLootTables.SHIPWRECK_SUPPLY)) {
                                addItemToPool(tableBuilder, ModItems.COMMON_TURTLE_CHARM,
                                                COMMON_TURTLE_SHIPWRECK_SUPPLY);
                                addItemToPool(tableBuilder, ModItems.RARE_TURTLE_CHARM,
                                                RARE_TURTLE_SHIPWRECK_SUPPLY);
                        }
                        if (key.equals(BuiltInLootTables.UNDERWATER_RUIN_SMALL)) {
                                addItemToPool(tableBuilder, ModItems.COMMON_TURTLE_CHARM,
                                                COMMON_TURTLE_UNDERWATER_RUIN_SMALL);
                                addItemToPool(tableBuilder, ModItems.RARE_TURTLE_CHARM,
                                                RARE_TURTLE_UNDERWATER_RUIN_SMALL);
                        }
                        if (key.equals(BuiltInLootTables.UNDERWATER_RUIN_BIG)) {
                                addItemToPool(tableBuilder, ModItems.RARE_TURTLE_CHARM,
                                                RARE_TURTLE_UNDERWATER_RUIN_BIG);
                        }
                        if (key.equals(BuiltInLootTables.SHIPWRECK_TREASURE)) {
                                addItemToPool(tableBuilder, ModItems.RARE_TURTLE_CHARM,
                                                RARE_TURTLE_SHIPWRECK_TREASURE);
                                addItemToPool(tableBuilder, ModItems.LEGENDARY_TURTLE_CHARM,
                                                LEGENDARY_TURTLE_SHIPWRECK_TREASURE);
                        }
                        if (key.equals(BuiltInLootTables.BURIED_TREASURE)) {
                                addItemToPool(tableBuilder, ModItems.LEGENDARY_TURTLE_CHARM,
                                                LEGENDARY_TURTLE_BURIED_TREASURE);
                        }

                        // ----------------------------------------------------------------------------------------------

                        if (key.equals(BuiltInLootTables.ABANDONED_MINESHAFT)) {
                                addItemToPool(tableBuilder, ModItems.COMMON_MOLE_CHARM,
                                                COMMON_MOLE_ABANDONED_MINESHAFT);
                                addItemToPool(tableBuilder, ModItems.RARE_MOLE_CHARM,
                                                RARE_MOLE_ABANDONED_MINESHAFT);
                        }
                        if (key.equals(BuiltInLootTables.SIMPLE_DUNGEON)) {
                                addItemToPool(tableBuilder, ModItems.COMMON_MOLE_CHARM,
                                                COMMON_MOLE_SIMPLE_DUNGEON);
                                addItemToPool(tableBuilder, ModItems.RARE_MOLE_CHARM,
                                                RARE_MOLE_SIMPLE_DUNGEON);
                        }
                        if (key.equals(BuiltInLootTables.STRONGHOLD_CORRIDOR)) {
                                addItemToPool(tableBuilder, ModItems.RARE_MOLE_CHARM,
                                                RARE_MOLE_STRONGHOLD_CORRIDOR);
                                addItemToPool(tableBuilder, ModItems.LEGENDARY_MOLE_CHARM,
                                                LEGENDARY_MOLE_STRONGHOLD_CORRIDOR);
                        }
                        if (key.equals(BuiltInLootTables.STRONGHOLD_CROSSING)) {
                                addItemToPool(tableBuilder, ModItems.RARE_MOLE_CHARM,
                                                RARE_MOLE_STRONGHOLD_CROSSING);
                                addItemToPool(tableBuilder, ModItems.LEGENDARY_MOLE_CHARM,
                                                LEGENDARY_MOLE_STRONGHOLD_CROSSING);
                        }
                });

        }

        private static void addItemToPool(LootTable.Builder tableBuilder, Item charm, float chance) {
                LootPool.Builder lootPool = LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .when(LootItemRandomChanceCondition.randomChance(chance))
                                .add(LootItem.lootTableItem(charm));

                tableBuilder.withPool(lootPool);
        }
}
