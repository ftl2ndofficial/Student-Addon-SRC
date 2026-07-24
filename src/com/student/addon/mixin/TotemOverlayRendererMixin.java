package com.student.addon.mixin;

import com.student.addon.bT;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.util.HeldItemContext;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.item.ItemStack;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.item.ItemDisplayContext;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/TotemOverlayRendererMixin.class */
@Mixin({InGameOverlayRenderer.class})
public class TotemOverlayRendererMixin {

    @Shadow
    @Nullable
    private ItemStack floatingItem;

    @Shadow
    private int floatingItemTimer;

    @Shadow
    private float floatingItemOffsetX;

    @Shadow
    private float floatingItemOffsetY;

    @Inject(method = {"renderFloatingItem"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderFloatingItem(MatrixStack matrices, float tickProgress, OrderedRenderCommandQueue queue, CallbackInfo ci) {
        TotemSize mod = (TotemSize) Modules.get().get(TotemSize.class);
        if (mod == null || !mod.isActive() || this.floatingItem == null || this.floatingItemTimer <= 0) {
            return;
        }
        BlockUtil.cancel();
        int i = 40 - this.floatingItemTimer;
        float f = (i + tickProgress) / 40.0f;
        float g = f * f;
        float h = f * g;
        float j = (((((10.25f * h) * g) - ((24.95f * g) * g)) + (25.5f * h)) - (13.8f * g)) + (4.0f * f);
        float k = j * 3.1415927f;
        MinecraftClient client = MinecraftClient.getInstance();
        float l = client.getWindow().getFramebufferWidth() / client.getWindow().getFramebufferHeight();
        float m = this.field_0.3f * l;
        float n = this.field_0.3f;
        float userScale = ((Double) mod.vC.get()).floatValue();
        matrices.push();
        matrices.translate(m * MathHelper.abs(MathHelper.sin(k * 2.0f)), n * MathHelper.abs(MathHelper.sin(k * 2.0f)), (-10.0f) + (9.0f * MathHelper.sin(k)));
        float o = 0.8f * userScale;
        matrices.scale(o, o, o);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(900.0f * MathHelper.abs(MathHelper.sin(k))));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(6.0f * MathHelper.cos(f * 8.0f)));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(6.0f * MathHelper.cos(f * 8.0f)));
        client.gameRenderer.getDiffuseLighting().setShaderLights(DiffuseLighting.class_11274.ITEMS_3D);
        ItemRenderState itemRenderState = new ItemRenderState();
        client.getItemModelManager().clearAndUpdate(itemRenderState, this.floatingItem, ItemDisplayContext.FIXED, client.world, (HeldItemContext) null, 0);
        itemRenderState.render(matrices, queue, 15728880, OverlayTexture.DEFAULT_UV, 0);
        matrices.pop();
    }
}
