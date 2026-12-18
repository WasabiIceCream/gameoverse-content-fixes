package net.gameoverse.contentfixes.mixin;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.ItemLike;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Kaleidoscope Cookery 1.7 gives bees, foxes, chickens and every EnderMan a tempt goal for its candied skewers, and
 * adds minecraft:tempt_range to vanilla's EnderMan attributes only. Modded EnderMan subclasses that build their own
 * attributes (Eternal Nether's Warped Enderman, before 2.0.5 our Enderman Overhaul port) lack it, so the goal threw
 * "Can't find attribute minecraft:tempt_range" on every AI tick (Neruina suspended the mob). Skip the goal for any
 * mob without the attribute.
 */
@Mixin(targets = "com.github.ysbbbbbb.kaleidoscopecookery.event.EntityJoinWorldEvent", remap = false)
public abstract class KaleidoscopeSkewerTemptMixin {
    @Inject(method = "addSkewerGoal", at = @At("HEAD"), cancellable = true)
    private static void gameoverse$needsTemptRange(PathfinderMob mob, double speed, ItemLike[] items, CallbackInfo ci) {
        if (!mob.getAttributes().hasAttribute(Attributes.TEMPT_RANGE)) {
            ci.cancel();
        }
    }
}
