package com.student.addon.mixin;

import com.student.addon.C0024ax;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/InGameHudMixin.class */
@Mixin({InGameHud.class})
public class InGameHudMixin {
    @Inject(method = {"renderCrosshair"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderCrosshair(DrawContext context, RenderTickCounter counter, CallbackInfo ci) {
        CustomCrosshair mod = (CustomCrosshair) Modules.get().get(CustomCrosshair.class);
        if (mod != null && mod.isActive()) {
            mod.kh(context);
            BlockUtil.cancel();
        }
    }
}
