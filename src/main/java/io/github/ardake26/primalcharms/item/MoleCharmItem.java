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
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class MoleCharmItem extends TrinketItem {
    private final double blockBreakSpeed;
    private final double attackDamageCost;

    public MoleCharmItem(Item.Properties properties, double blockBreakSpeed, double attackDamageCost) {
        super(properties);
        this.blockBreakSpeed = blockBreakSpeed;
        this.attackDamageCost = attackDamageCost;
    }

    @Override
    public Multimap<Holder<Attribute>, AttributeModifier> getModifiers(ItemStack stack, SlotReference slot,
            LivingEntity entity, Identifier slotIdentifier) {
        Multimap<Holder<Attribute>, AttributeModifier> map = super.getModifiers(stack, slot, entity, slotIdentifier);

        map.put(Attributes.BLOCK_BREAK_SPEED,
                new AttributeModifier(slotIdentifier, blockBreakSpeed, Operation.ADD_MULTIPLIED_BASE));
        if (attackDamageCost != 0) {
            map.put(Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(slotIdentifier, attackDamageCost, Operation.ADD_MULTIPLIED_TOTAL));
        }

        return map;
    }
}
