package io.github.quiveee.purpir.common.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.EnumSet;
import java.util.Comparator;

public class GlimmerlingEntity extends PathfinderMob implements GeoEntity {
    private static final RawAnimation STAND = RawAnimation.begin().thenLoop("glimmerling_stand");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("glimmerling_walk");
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("glimmerling_run");
    private static final RawAnimation SCARE = RawAnimation.begin().thenPlay("glimmerling_scare");
    private static final RawAnimation DIE = RawAnimation.begin().thenPlay("glimmerling_die");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private boolean fleeing;
    private int fleeTicks;
    public GlimmerlingEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main", state -> {
            if (state.isMoving()) return state.setAndContinue(fleeing ? RUN : WALK);
            return state.setAndContinue(STAND);
        }).triggerableAnim("scare", SCARE).triggerableAnim("run", RUN).triggerableAnim("die", DIE));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new Goal() {
            private Player threat;

            {
                setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            }

            @Override
            public boolean canUse() {
                threat = level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(10.0D),
                                player -> player.isAlive() && !player.isCrouching())
                        .stream()
                        .min(Comparator.comparingDouble(GlimmerlingEntity.this::distanceToSqr))
                        .orElse(null);
                return threat != null && !fleeing;
            }

            @Override
            public boolean canContinueToUse() {
                return fleeing && fleeTicks < 10 && threat != null && threat.isAlive();
            }

            @Override
            public void start() {
                startFleeing();
                navigation.stop();
            }

            @Override
            public void tick() {
                if (threat != null && threat.isAlive()) lookControl.setLookAt(threat, 180.0F, 180.0F);
                navigation.stop();
            }
        });
        // Crouching players are ignored; otherwise it bolts at roughly 10x player walking speed.
        goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 10.0F, 10.0D, 10.0D,
                player -> !player.isCrouching()) {
            @Override
            public void start() {
                super.start();
                startFleeing();
            }
        });
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 10.0F));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;
        if (fleeing) {
            fleeTicks++;
            if (fleeTicks == 10) triggerAnim("main", "run");
            if (fleeTicks == 60) {
                navigation.stop();
                triggerAnim("main", "die");
            }
            if (fleeTicks >= 80) {
                discard();
                return;
            }
        }
        long dayTime = level().getDayTime() % 24000L;
        if (dayTime >= 12000L || level().getBrightness(LightLayer.SKY, blockPosition()) < 7) discard();
    }

    private void startFleeing() {
        if (fleeing || level().isClientSide) return;
        fleeing = true;
        fleeTicks = 0;
        triggerAnim("main", "scare");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 2.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.1D)
                .add(Attributes.FOLLOW_RANGE, 10.0D);
    }
}
