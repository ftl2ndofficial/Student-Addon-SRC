package com.student.addon.mixin;

import com.student.addon.C0004ad;
import com.student.addon.bQ;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/MouseMixin.class */
@Mixin({Mouse.class})
public abstract class MouseMixin {

    @Shadow
    private double cursorDeltaX;

    @Shadow
    private double cursorDeltaY;

    @Inject(method = {"updateMouse"}, at = {@At("HEAD")}, cancellable = true)
    private void onUpdateMouse(CallbackInfo ci) {
        StudentFreeCam freecam = (StudentFreeCam) Modules.get().get(StudentFreeCam.class);
        if (freecam != null && freecam.isActive()) {
            freecam.uc(this.cursorDeltaX, this.cursorDeltaY);
            this.cursorDeltaX = 0.0d;
            this.cursorDeltaY = 0.0d;
            BlockUtil.cancel();
        }
    }

    @Inject(method = {"onMouseButton"}, at = {@At("HEAD")})
    private void onMouseButton(long window, MouseInput input, int action, CallbackInfo ci) {
        ChatColorPicker module;
        if (action != 1 || input.comp_4801() != 0 || (module = (ChatColorPicker) Modules.get().get(ChatColorPicker.class)) == null || !module.isActive()) {
            return;
        }
        module.gJ();
    }
}
