package io.github.ardake26.primalcharms.item;

import com.google.common.collect.Multimap;

import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketItem;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class TurtleCharmItem extends TrinketItem {
    private final double armor;
    private final double armorToughness;
    private final double attackSpeedCost;

    public TurtleCharmItem(Item.Properties properties, double armor, double armorToughness, double attackSpeedCost) {
        super(properties);
        this.armor = armor;
        this.armorToughness = armorToughness;
        this.attackSpeedCost = attackSpeedCost;
    }

    @Override
    public Multimap<Holder<Attribute>, AttributeModifier> getModifiers(ItemStack stack, SlotReference slot,
            LivingEntity entity, Identifier slotIdentifier) {
        Multimap<Holder<Attribute>, AttributeModifier> map = super.getModifiers(stack, slot, entity, slotIdentifier);

        map.put(Attributes.ARMOR,
                new AttributeModifier(slotIdentifier, armor, AttributeModifier.Operation.ADD_VALUE));
        if (armorToughness != 0) {
            map.put(Attributes.ARMOR_TOUGHNESS,
                    new AttributeModifier(slotIdentifier, armorToughness,
                            AttributeModifier.Operation.ADD_VALUE));
        }
        if (attackSpeedCost != 0) {
            map.put(Attributes.ATTACK_SPEED,
                    new AttributeModifier(slotIdentifier, attackSpeedCost,
                            AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }

        return map;
    }
}
