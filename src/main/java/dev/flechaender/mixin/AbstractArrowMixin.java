package dev.flechaender.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import dev.flechaender.FlechaEnderMod;

@Mixin(AbstractArrow.class)
public abstract class AbstractArrowMixin {
	@Shadow
	protected abstract boolean isInGround();

	// Rastro roxo enquanto voa, para diferenciar da flecha comum.
	@Inject(method = "tick", at = @At("TAIL"))
	private void flechaEnder$rastro(CallbackInfo ci) {
		AbstractArrow arrow = (AbstractArrow) (Object) this;
		if (flechaEnder$especial(arrow) && !isInGround() && arrow.level() instanceof ServerLevel level) {
			level.sendParticles(ParticleTypes.PORTAL, arrow.getX(), arrow.getY(), arrow.getZ(), 4, 0.1, 0.1, 0.1, 0.0);
		}
	}

	@Inject(method = "onHitBlock", at = @At("TAIL"))
	private void flechaEnder$bateuNoBloco(BlockHitResult hit, CallbackInfo ci) {
		Direction face = hit.getDirection();
		// Afasta o jogador do bloco para ele não ficar preso na parede ou no teto.
		double y = face == Direction.DOWN ? -1.85 : face == Direction.UP ? 0.05 : 0.0;
		Vec3 destino = hit.getLocation().add(face.getStepX() * 0.35, y, face.getStepZ() * 0.35);
		flechaEnder$teleportar(destino);
	}

	@Inject(method = "onHitEntity", at = @At("HEAD"))
	private void flechaEnder$bateuNaEntidade(EntityHitResult hit, CallbackInfo ci) {
		AbstractArrow arrow = (AbstractArrow) (Object) this;
		if (hit.getEntity() != arrow.getOwner()) {
			flechaEnder$teleportar(hit.getEntity().position());
		}
	}

	private void flechaEnder$teleportar(Vec3 destino) {
		AbstractArrow arrow = (AbstractArrow) (Object) this;
		if (!flechaEnder$especial(arrow) || arrow.isRemoved()) return;
		if (!(arrow.level() instanceof ServerLevel level)) return;
		if (!(arrow.getOwner() instanceof ServerPlayer player)) return;
		if (!player.isAlive() || player.level() != level) return;

		if (player.isPassenger()) player.stopRiding();
		player.teleport(new TeleportTransition(level, destino, Vec3.ZERO,
				player.getYRot(), player.getXRot(), TeleportTransition.DO_NOTHING));
		player.resetFallDistance();
		level.playSound(null, destino.x, destino.y, destino.z, SoundEvents.PLAYER_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
		arrow.discard(); // a flecha é consumida
	}

	private static boolean flechaEnder$especial(AbstractArrow arrow) {
		return arrow.getPickupItemStackOrigin().is(FlechaEnderMod.FLECHA_DO_ENDER);
	}
}
