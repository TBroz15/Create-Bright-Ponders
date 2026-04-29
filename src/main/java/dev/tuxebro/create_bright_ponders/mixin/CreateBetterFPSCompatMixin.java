package dev.tuxebro.create_bright_ponders.mixin;

import com.moepus.createbetterfps.renderer.SodiumByteBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = SodiumByteBuffer.class, priority = 2000)
public class CreateBetterFPSCompatMixin {
    @ModifyVariable(method = "SodiumRenderInto", at = @At("STORE"), name = "applyDiffuse")
    private boolean disableDiffuse(boolean applyDiffuse) {
        return false;
    }
}
