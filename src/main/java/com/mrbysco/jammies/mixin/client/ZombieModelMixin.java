package com.mrbysco.jammies.mixin.client;

import com.mrbysco.jammies.capability.DancingData;
import com.mrbysco.jammies.client.DanceHandler;
import com.mrbysco.jammies.client.JamAnimations;
import com.mrbysco.jammies.util.DanceUtil;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ZombieModel.class)
public abstract class ZombieModelMixin<S extends ZombieRenderState> extends HumanoidModel<S> {
	protected ZombieModelMixin(ModelPart modelPart) {
		super(modelPart);
	}

	@Inject(method = "setupAttackAnimation(Lnet/minecraft/client/renderer/entity/state/ZombieRenderState;)V",
			at = @At(value = "HEAD")
	)
	public void jammies$setupAnim(S state, CallbackInfo ci) {
		DancingData cap = DanceUtil.getDancingAttachment(state);
		if (cap != null && cap.isDancing()) {
			//Reset pos
			head.resetPose();
			hat.resetPose();
			body.resetPose();
			rightArm.resetPose();
			leftArm.resetPose();
			rightLeg.resetPose();
			leftLeg.resetPose();
		}
	}

	@Inject(method = "setupAttackAnimation(Lnet/minecraft/client/renderer/entity/state/ZombieRenderState;)V",
			at = @At(value = "TAIL")
	)
	public void jammies$setupAnim2(S state, CallbackInfo ci) {
		DanceHandler.doALittleDance(state, JamAnimations.THRILLER, (ZombieModel) (Object) this, 1.0F);
	}
}
