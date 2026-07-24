package com.student.addon.mixin;

import com.student.addon.bQ;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/CameraMixin.class */
@Mixin({Camera.class})
public abstract class CameraMixin {
    @Shadow
    protected abstract void setPos(double d, double d2, double d3);

    @Shadow
    protected abstract void setRotation(float f, float f2);

    @Inject(method = {"update"}, at = {@At("TAIL")})
    private void onUpdate(World world, Entity focusedEntity, boolean thirdPerson, boolean frontView, float tickDelta, CallbackInfo ci) {
        StudentFreeCam freecam = (StudentFreeCam) Modules.get().get(StudentFreeCam.class);
        if (freecam != null && freecam.isActive()) {
            setPos(freecam.ug(tickDelta), freecam.uh(tickDelta), freecam.ui(tickDelta));
            setRotation(freecam.uj(tickDelta), freecam.uk(tickDelta));
        }
    }

    @Inject(method = {"isThirdPerson"}, at = {@At("HEAD")}, cancellable = true)
    private void onIsThirdPerson(CallbackInfoReturnable<Boolean> cir) {
        if (Modules.get().isActive(StudentFreeCam.class)) {
            cir.setReturnValue(true);
        }
    }
}
