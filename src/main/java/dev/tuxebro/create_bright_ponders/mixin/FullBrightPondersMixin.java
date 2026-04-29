package dev.tuxebro.create_bright_ponders.mixin;

import dev.tuxebro.create_bright_ponders.config.Config;
import net.createmod.catnip.render.ShadeSeparatingSuperByteBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = ShadeSeparatingSuperByteBuffer.class, priority = 2000)
public class FullBrightPondersMixin {
    @ModifyVariable(method = "renderInto", at = @At("STORE"), name = "applyDiffuse")
    private boolean disableDiffuse(boolean applyDiffuse) {
        return !Config.client.fullBrightEnabled.get();
    }
}
