package com.student.addon.mixin;

import com.student.addon.aH;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/MixinEntityRenderDispatcher.class */
@Mixin({EntityRenderer.class})
public class MixinEntityRenderDispatcher {
    @Inject(method = {"render"}, at = {@At("HEAD")}, cancellable = true)
    private void onRender(EntityRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraState, CallbackInfo ci) {
        if (EntityHider.lm(state.entityType)) {
            BlockUtil.cancel();
        }
    }
}
