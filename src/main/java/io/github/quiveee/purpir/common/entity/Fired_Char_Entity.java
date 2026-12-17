package io.github.quiveee.purpir.common.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class Fired_Char_Entity extends PathfinderMob {

    public Fired_Char_Entity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    // Define basic mob attributes (Health, Movement Speed, Attack Damage, etc.)
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D);
    }
}