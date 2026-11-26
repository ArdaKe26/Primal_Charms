package io.github.ardake26.primalcharms.item;

import java.util.function.Function;

import io.github.ardake26.primalcharms.PrimalCharms;
import io.github.ardake26.primalcharms.ModConstants.BEAR_CHARM_CONSTANTS;
import io.github.ardake26.primalcharms.ModConstants.CHEETAH_CHARM_CONSTANTS;
import io.github.ardake26.primalcharms.ModConstants.MOLE_CHARM_CONSTANTS;
import io.github.ardake26.primalcharms.ModConstants.TURTLE_CHARM_CONSTANTS;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {
        public static final Item COMMON_CHEETAH_CHARM = registerItem(CHEETAH_CHARM_CONSTANTS.COMMON_ITEM_ID,
                        new Item.Properties().stacksTo(CHEETAH_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.UNCOMMON),
                        props -> new CheetahCharmItem(props, CHEETAH_CHARM_CONSTANTS.COMMON_CHEETAH_CHARM_SPEED_BUFF,
                                        CHEETAH_CHARM_CONSTANTS.COMMON_CHEETAH_CHARM_HUNGER_COST));
        public static final Item RARE_CHEETAH_CHARM = registerItem(CHEETAH_CHARM_CONSTANTS.RARE_ITEM_ID,
                        new Item.Properties().stacksTo(CHEETAH_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.RARE),
                        props -> new CheetahCharmItem(props, CHEETAH_CHARM_CONSTANTS.RARE_CHEETAH_CHARM_SPEED_BUFF,
                                        CHEETAH_CHARM_CONSTANTS.RARE_CHEETAH_CHARM_HUNGER_COST));
        public static final Item LEGENDARY_CHEETAH_CHARM = registerItem(CHEETAH_CHARM_CONSTANTS.LEGENDARY_ITEM_ID,
                        new Item.Properties().stacksTo(CHEETAH_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.EPIC),
                        props -> new CheetahCharmItem(props, CHEETAH_CHARM_CONSTANTS.LEGENDARY_CHEETAH_CHARM_SPEED_BUFF,
                                        CHEETAH_CHARM_CONSTANTS.LEGENDARY_CHEETAH_CHARM_HUNGER_COST));

        public static final Item COMMON_BEAR_CHARM = registerItem(BEAR_CHARM_CONSTANTS.COMMON_ITEM_ID,
                        new Item.Properties().stacksTo(BEAR_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.UNCOMMON),
                        props -> new BearCharmItem(props, BEAR_CHARM_CONSTANTS.COMMON_BEAR_CHARM_MAX_HEALTH,
                                        BEAR_CHARM_CONSTANTS.COMMON_BEAR_CHARM_KNOCKBACK_RESISTANCE,
                                        BEAR_CHARM_CONSTANTS.COMMON_BEAR_CHARM_SPEED_COST));
        public static final Item RARE_BEAR_CHARM = registerItem(BEAR_CHARM_CONSTANTS.RARE_ITEM_ID,
                        new Item.Properties().stacksTo(BEAR_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.RARE),
                        props -> new BearCharmItem(props, BEAR_CHARM_CONSTANTS.RARE_BEAR_CHARM_MAX_HEALTH,
                                        BEAR_CHARM_CONSTANTS.RARE_BEAR_CHARM_KNOCKBACK_RESISTANCE,
                                        BEAR_CHARM_CONSTANTS.RARE_BEAR_CHARM_SPEED_COST));
        public static final Item LEGENDARY_BEAR_CHARM = registerItem(BEAR_CHARM_CONSTANTS.LEGENDARY_ITEM_ID,
                        new Item.Properties().stacksTo(BEAR_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.EPIC),
                        props -> new BearCharmItem(props, BEAR_CHARM_CONSTANTS.LEGENDARY_BEAR_CHARM_MAX_HEALTH,
                                        BEAR_CHARM_CONSTANTS.LEGENDARY_BEAR_CHARM_KNOCKBACK_RESISTANCE,
                                        BEAR_CHARM_CONSTANTS.LEGENDARY_BEAR_CHARM_SPEED_COST));

        public static final Item COMMON_TURTLE_CHARM = registerItem(TURTLE_CHARM_CONSTANTS.COMMON_ITEM_ID,
                        new Item.Properties().stacksTo(TURTLE_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.UNCOMMON),
                        props -> new TurtleCharmItem(props, TURTLE_CHARM_CONSTANTS.COMMON_TURTLE_CHARM_ARMOR,
                                        TURTLE_CHARM_CONSTANTS.COMMON_TURTLE_CHARM_ARMOR_TOUGHNESS,
                                        TURTLE_CHARM_CONSTANTS.COMMON_TURTLE_CHARM_ATTACK_SPEED_COST));
        public static final Item RARE_TURTLE_CHARM = registerItem(TURTLE_CHARM_CONSTANTS.RARE_ITEM_ID,
                        new Item.Properties().stacksTo(TURTLE_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.RARE),
                        props -> new TurtleCharmItem(props, TURTLE_CHARM_CONSTANTS.RARE_TURTLE_CHARM_ARMOR,
                                        TURTLE_CHARM_CONSTANTS.RARE_TURTLE_CHARM_ARMOR_TOUGHNESS,
                                        TURTLE_CHARM_CONSTANTS.RARE_TURTLE_CHARM_ATTACK_SPEED_COST));
        public static final Item LEGENDARY_TURTLE_CHARM = registerItem(TURTLE_CHARM_CONSTANTS.LEGENDARY_ITEM_ID,
                        new Item.Properties().stacksTo(TURTLE_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.EPIC),
                        props -> new TurtleCharmItem(props, TURTLE_CHARM_CONSTANTS.LEGENDARY_TURTLE_CHARM_ARMOR,
                                        TURTLE_CHARM_CONSTANTS.LEGENDARY_TURTLE_CHARM_ARMOR_TOUGHNESS,
                                        TURTLE_CHARM_CONSTANTS.LEGENDARY_TURTLE_CHARM_ATTACK_SPEED_COST));

        public static final Item COMMON_MOLE_CHARM = registerItem(MOLE_CHARM_CONSTANTS.COMMON_ITEM_ID,
                        new Item.Properties().stacksTo(MOLE_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.UNCOMMON),
                        props -> new MoleCharmItem(props, MOLE_CHARM_CONSTANTS.COMMON_MOLE_CHARM_MINING_SPEED,
                                        MOLE_CHARM_CONSTANTS.COMMON_MOLE_CHARM_ATTACK_DAMAGE_COST));
        public static final Item RARE_MOLE_CHARM = registerItem(MOLE_CHARM_CONSTANTS.RARE_ITEM_ID,
                        new Item.Properties().stacksTo(MOLE_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.RARE),
                        props -> new MoleCharmItem(props, MOLE_CHARM_CONSTANTS.RARE_MOLE_CHARM_MINING_SPEED,
                                        MOLE_CHARM_CONSTANTS.RARE_MOLE_CHARM_ATTACK_DAMAGE_COST));
        public static final Item LEGENDARY_MOLE_CHARM = registerItem(MOLE_CHARM_CONSTANTS.LEGENDARY_ITEM_ID,
                        new Item.Properties().stacksTo(MOLE_CHARM_CONSTANTS.STACK_SIZE).rarity(Rarity.EPIC),
                        props -> new MoleCharmItem(props, MOLE_CHARM_CONSTANTS.LEGENDARY_MOLE_CHARM_MINING_SPEED,
                                        MOLE_CHARM_CONSTANTS.LEGENDARY_MOLE_CHARM_ATTACK_DAMAGE_COST));

        private static Item registerItem(String itemName, Item.Properties properties,
                        Function<Item.Properties, Item> factory) {
                ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, PrimalCharms.id(itemName));
                properties.setId(key);
                Item item = factory.apply(properties);
                return Registry.register(BuiltInRegistries.ITEM, key, item);
        }

        public static void initialize() {
        }
}
