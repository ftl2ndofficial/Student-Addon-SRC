package com.student.addon.mixin;

import com.student.addon.C0073v;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/MixinGameRenderer.class */
@Mixin({GameRenderer.class})
public class MixinGameRenderer {
    @Inject(method = {"renderWorld"}, at = {@At("HEAD")})
    private void onRenderWorld(RenderTickCounter renderTickCounter, CallbackInfo ci) {
        float tickDelta = renderTickCounter.getTickProgress(true);
        AimAssist module = (AimAssist) Modules.get().get(AimAssist.class);
        if (module != null && module.isActive() && module.aY()) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null) {
                return;
            }
            mc.player.setYaw(MathHelper.lerpAngleDegrees(tickDelta, mc.player.lastYaw, module.nD));
            mc.player.setPitch(MathHelper.lerp(tickDelta, mc.player.lastPitch, module.pM));
        }
    }
}
