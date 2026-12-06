package com.mojorecorder.mixin;

import com.mojorecorder.FrameCapture;
import com.mojorecorder.RecordingManager;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.renderer.GameRenderer;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    @Inject(method = "render", at = @At("TAIL"))
    private void mojoRecorder$afterRender(CallbackInfo ci) {
        if (RecordingManager.isRecording()) {
            FrameCapture.captureFrame();
        }
    }
}
