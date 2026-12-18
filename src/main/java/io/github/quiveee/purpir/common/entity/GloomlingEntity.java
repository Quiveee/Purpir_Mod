package io.github.quiveee.purpir.common.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.util.GeckoLibUtil;

public class GloomlingEntity extends Monster implements GeoEntity {
    private boolean torchExposed;
    private boolean moonlit;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public GloomlingEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main", state ->
                software.bernie.geckolib.animation.PlayState.STOP));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    public boolean isIlluminated() {
        return torchExposed;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, false));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;

        long time = level().getDayTime() % 24000L;
        if (time >= 0 && time < 12000L) {
            if (level().canSeeSky(blockPosition()) && level().getBrightness(LightLayer.SKY, blockPosition()) >= 12) {
                discard();
                return;
            }
        }
        if (time >= 12000L && time < 13000L) {
            // Night begins around sunset; do not despawn during dusk.
        } else if (time >= 0 && time < 12000L && !level().canSeeSky(blockPosition())) {
            // Keep it alive under a roof during daytime, but sunrise kills exposed Gloomlings.
        } else if (time < 12000L) {
            return;
        }

        boolean litByTorch = hasNearbyTorch(blockPosition());
        moonlit = level().canSeeSky(blockPosition()) && level().getBrightness(LightLayer.SKY, blockPosition()) > 0;
        if (litByTorch != torchExposed) {
            torchExposed = litByTorch;
            AttributeInstance health = getAttribute(Attributes.MAX_HEALTH);
            if (health != null) {
                health.setBaseValue(litByTorch ? 1.0D : 20.0D);
                setHealth(litByTorch ? 1.0F : 20.0F);
            }
        }
        AttributeInstance speed = getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) speed.setBaseValue(litByTorch ? 0.0D : moonlit ? 0.23D : 0.2D);
    }

    private boolean hasNearbyTorch(BlockPos center) {
        int radius = 7;
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-radius, -radius, -radius), center.offset(radius, radius, radius))) {
            if (pos.distSqr(center) <= radius * radius
                    && (level().getBlockState(pos).is(Blocks.TORCH) || level().getBlockState(pos).is(Blocks.WALL_TORCH))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean doHurtTarget(net.minecraft.world.entity.Entity target) {
        AttributeInstance damage = getAttribute(Attributes.ATTACK_DAMAGE);
        if (damage != null) damage.setBaseValue(torchExposed ? 0.0D : moonlit ? 2.0D : 4.0D);
        return !torchExposed && super.doHurtTarget(target);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.FOLLOW_RANGE, 10.0D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D);
    }
}
