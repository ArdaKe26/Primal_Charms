package io.github.ardake26.primalcharms;

public class ModConstants {
    public static final class CHEETAH_CHARM_CONSTANTS {
        public static final String COMMON_ITEM_ID = "common_cheetah_charm";
        public static final String RARE_ITEM_ID = "rare_cheetah_charm";
        public static final String LEGENDARY_ITEM_ID = "legendary_cheetah_charm";
        public static final int STACK_SIZE = 1;
        public static final double COMMON_CHEETAH_CHARM_SPEED_BUFF = 0.1;
        public static final double RARE_CHEETAH_CHARM_SPEED_BUFF = 0.2;
        public static final double LEGENDARY_CHEETAH_CHARM_SPEED_BUFF = 0.3;
        public static final float COMMON_CHEETAH_CHARM_HUNGER_COST = 0.005f;
        public static final float RARE_CHEETAH_CHARM_HUNGER_COST = 0.0025f;
        public static final float LEGENDARY_CHEETAH_CHARM_HUNGER_COST = 0f;
    }

    public static final class BEAR_CHARM_CONSTANTS {
        public static final String COMMON_ITEM_ID = "common_bear_charm";
        public static final String RARE_ITEM_ID = "rare_bear_charm";
        public static final String LEGENDARY_ITEM_ID = "legendary_bear_charm";
        public static final int STACK_SIZE = 1;
        public static final double COMMON_BEAR_CHARM_MAX_HEALTH = 2;
        public static final double RARE_BEAR_CHARM_MAX_HEALTH = 4;
        public static final double LEGENDARY_BEAR_CHARM_MAX_HEALTH = 6;
        public static final double COMMON_BEAR_CHARM_KNOCKBACK_RESISTANCE = 0.1;
        public static final double RARE_BEAR_CHARM_KNOCKBACK_RESISTANCE = 0.2;
        public static final double LEGENDARY_BEAR_CHARM_KNOCKBACK_RESISTANCE = 0.3;
        public static final double COMMON_BEAR_CHARM_SPEED_COST = -0.15;
        public static final double RARE_BEAR_CHARM_SPEED_COST = -0.08;
        public static final double LEGENDARY_BEAR_CHARM_SPEED_COST = 0;
    }

    public static final class TURTLE_CHARM_CONSTANTS {
        public static final String COMMON_ITEM_ID = "common_turtle_charm";
        public static final String RARE_ITEM_ID = "rare_turtle_charm";
        public static final String LEGENDARY_ITEM_ID = "legendary_turtle_charm";
        public static final int STACK_SIZE = 1;
        public static final double COMMON_TURTLE_CHARM_ARMOR = 2;
        public static final double RARE_TURTLE_CHARM_ARMOR = 4;
        public static final double LEGENDARY_TURTLE_CHARM_ARMOR = 6;
        public static final double COMMON_TURTLE_CHARM_ARMOR_TOUGHNESS = 0;
        public static final double RARE_TURTLE_CHARM_ARMOR_TOUGHNESS = 1;
        public static final double LEGENDARY_TURTLE_CHARM_ARMOR_TOUGHNESS = 2;
        public static final double COMMON_TURTLE_CHARM_ATTACK_SPEED_COST = -0.15;
        public static final double RARE_TURTLE_CHARM_ATTACK_SPEED_COST = -0.08;
        public static final double LEGENDARY_TURTLE_CHARM_ATTACK_SPEED_COST = 0;
    }

    public static final class MOLE_CHARM_CONSTANTS {
        public static final String COMMON_ITEM_ID = "common_mole_charm";
        public static final String RARE_ITEM_ID = "rare_mole_charm";
        public static final String LEGENDARY_ITEM_ID = "legendary_mole_charm";
        public static final int STACK_SIZE = 1;
        public static final double COMMON_MOLE_CHARM_MINING_SPEED = 0.2;
        public static final double RARE_MOLE_CHARM_MINING_SPEED = 0.4;
        public static final double LEGENDARY_MOLE_CHARM_MINING_SPEED = 0.6;
        public static final double COMMON_MOLE_CHARM_ATTACK_DAMAGE_COST = -0.15;
        public static final double RARE_MOLE_CHARM_ATTACK_DAMAGE_COST = -0.08;
        public static final double LEGENDARY_MOLE_CHARM_ATTACK_DAMAGE_COST = 0;
    }

    public static final class LOOT_TABLE_RATES {
        public static final float COMMON_CHEETAH_SAVANNA_VILLAGE = 0.1f;
        public static final float COMMON_CHEETAH_DESERT_VILLAGE = 0.1f;
        public static final float RARE_CHEETAH_DESERT_VILLAGE = 0.04f;
        public static final float RARE_CHEETAH_SAVANNA_VILLAGE = 0.04f;
        public static final float RARE_CHEETAH_DESERT_PYRAMID = 0.08f;
        public static final float RARE_CHEETAH_JUNGLE_TEMPLE = 0.08f;
        public static final float LEGENDARY_CHEETAH_DESERT_PYRAMID = 0.02f;
        public static final float LEGENDARY_CHEETAH_JUNGLE_TEMPLE = 0.02f;

        public static final float COMMON_BEAR_TAIGA_VILLAGE = 0.1f;
        public static final float COMMON_BEAR_SNOWY_VILLAGE = 0.1f;
        public static final float RARE_BEAR_TAIGA_VILLAGE = 0.04f;
        public static final float RARE_BEAR_SNOWY_VILLAGE = 0.04f;
        public static final float RARE_BEAR_IGLOO = 0.08f;
        public static final float RARE_BEAR_WOODLAND_MANSION = 0.08f;
        public static final float LEGENDARY_BEAR_IGLOO = 0.02f;
        public static final float LEGENDARY_BEAR_WOODLAND_MANSION = 0.02f;

        public static final float COMMON_TURTLE_SHIPWRECK_SUPPLY = 0.1f;
        public static final float COMMON_TURTLE_UNDERWATER_RUIN_SMALL = 0.1f;
        public static final float RARE_TURTLE_SHIPWRECK_SUPPLY = 0.04f;
        public static final float RARE_TURTLE_UNDERWATER_RUIN_SMALL = 0.04f;
        public static final float RARE_TURTLE_UNDERWATER_RUIN_BIG = 0.08f;
        public static final float RARE_TURTLE_SHIPWRECK_TREASURE = 0.08f;
        public static final float LEGENDARY_TURTLE_SHIPWRECK_TREASURE = 0.02f;
        public static final float LEGENDARY_TURTLE_BURIED_TREASURE = 0.05f;

        public static final float COMMON_MOLE_ABANDONED_MINESHAFT = 0.1f;
        public static final float COMMON_MOLE_SIMPLE_DUNGEON = 0.1f;
        public static final float RARE_MOLE_ABANDONED_MINESHAFT = 0.04f;
        public static final float RARE_MOLE_SIMPLE_DUNGEON = 0.04f;
        public static final float RARE_MOLE_STRONGHOLD_CORRIDOR = 0.08f;
        public static final float RARE_MOLE_STRONGHOLD_CROSSING = 0.08f;
        public static final float LEGENDARY_MOLE_STRONGHOLD_CORRIDOR = 0.02f;
        public static final float LEGENDARY_MOLE_STRONGHOLD_CROSSING = 0.02f;
    }
}
