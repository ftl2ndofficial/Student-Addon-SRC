package com.student.addon.mixin;

import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {
   @Inject(method = "method_3188", at = @At("HEAD"))
   private void onRenderWorld(RenderTickCounter renderTickCounter, CallbackInfo ci) {
      float tickDelta = renderTickCounter.getTickProgress(true);
      AimAssist1 module = (AimAssist1)Modules.get().get(AimAssist1.class);
      if (module != null && module.isActive() && module.aZ()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null) {
            mc.player.method_36456(MathHelper.lerpAngleDegrees(tickDelta, mc.player.field_5982, module.sr));
            mc.player.method_36457(MathHelper.lerp(tickDelta, mc.player.field_6004, module.rt));
         }
      }
   }
}
