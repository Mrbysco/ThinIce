package com.mrbysco.thinice.mixin;

import com.mrbysco.thinice.block.SlipperyCarpet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(Entity.class)
public abstract class EntityMixin {

	@Shadow
	public abstract Level level();

	@Shadow
	@Deprecated
	public abstract BlockPos getOnPosLegacy();

	@Inject(method = "applyEffectsFromBlocks(Ljava/util/List;Z)V",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/level/block/Block;stepOn(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/Entity;)V",
					ordinal = 0
			)
	)
	private void getBlockFriction(List<Entity.Movement> movements, boolean accumulateFallDistace, CallbackInfo ci) {
		Entity entity = (Entity) (Object) this;
		BlockPos abovePos = this.getOnPosLegacy().above();
		BlockState aboveState = level().getBlockState(abovePos);
		if (aboveState.getBlock() instanceof SlipperyCarpet) {
			aboveState.getBlock().stepOn(this.level(), abovePos, aboveState, entity);
		}
	}
}
