package canon250.maxedvanilladifficulty.mixin;

import net.minecraft.world.DifficultyInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DifficultyInstance.class)
public class LocalDifficultyMixin {

    // Sets regional difficulty to 6.75
    @Inject(method = "getEffectiveDifficulty", at = @At("HEAD"), cancellable = true)
    private void forceMaxDifficulty(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(6.75F);
    }

    // Sets the clamped regional difficulty multiplier to 1.0
    @Inject(method = "getSpecialMultiplier", at = @At("HEAD"), cancellable = true)
    private void forceMaxClampedDifficulty(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(1.0F);
    }
}