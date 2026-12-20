package com.mrbysco.thinice.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mrbysco.thinice.block.SlipperyCarpet;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.extensions.IBlockStateExtension;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(IBlockStateExtension.class)
public interface IBlockStateExtensionMixin {
	@WrapMethod(method = "getFriction(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/Entity;)F")
	default float thinice$getFriction(LevelReader level, BlockPos pos, @Nullable Entity entity, Operation<Float> original) {
		BlockState self = (BlockState) (Object) this;
		if (self.getBlock() instanceof SlipperyCarpet) {
			return original.call(level, pos, entity);
		}
		BlockState aboveState = level.getBlockState(pos.above());
		if (aboveState.getBlock() instanceof SlipperyCarpet) {
			return aboveState.getFriction(level, pos, entity);
		}
		return original.call(level, pos, entity);
	}
}
