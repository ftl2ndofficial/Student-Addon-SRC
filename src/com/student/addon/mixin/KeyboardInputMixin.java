package com.student.addon.mixin;

import com.student.addon.T;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.input.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/KeyboardInputMixin.class */
@Mixin({KeyboardInput.class})
public abstract class KeyboardInputMixin extends Input {
    @Inject(method = {"tick"}, at = {@At("TAIL")})
    private void onTick(CallbackInfo ci) {
        AutoTotemStudent module = (AutoTotemStudent) Modules.get().get(AutoTotemStudent.class);
        if (module != null && module.isActive() && module.eK()) {
            this.playerInput = new PlayerInput(false, false, false, false, this.playerInput.comp_3163(), this.playerInput.comp_3164(), false);
            this.movementVector = Vec2f.ZERO;
        }
    }
}
