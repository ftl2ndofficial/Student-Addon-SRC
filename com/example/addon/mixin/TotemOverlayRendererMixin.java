package com.example.addon.mixin;

import com.example.addon.modules.TotemSize;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.DiffuseLighting.Type;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class TotemOverlayRendererMixin {
   @Shadow
   @Nullable
   private ItemStack field_59972;
   @Shadow
   private int field_59973;
   @Shadow
   private float field_59974;
   @Shadow
   private float field_59975;

   @Inject(method = "method_70939", at = @At("HEAD"), cancellable = true)
   private void onRenderFloatingItem(MatrixStack matrices, float tickProgress, OrderedRenderCommandQueue queue, CallbackInfo ci) {
      TotemSize mod = (TotemSize)Modules.get().get(TotemSize.class);
      if (mod != null && mod.isActive()) {
         if (this.field_59972 != null && this.field_59973 > 0) {
            ci.cancel();
            int i = 40 - this.field_59973;
            float f = (i + tickProgress) / 40.0F;
            float g = f * f;
            float h = f * g;
            float j = 10.25F * h * g - 24.95F * g * g + 25.5F * h - 13.8F * g + 4.0F * f;
            float k = j * (float) Math.PI;
            MinecraftClient client = MinecraftClient.getInstance();
            float l = (float)client.getWindow().getFramebufferWidth() / client.getWindow().getFramebufferHeight();
            float m = this.field_59974 * 0.3F * l;
            float n = this.field_59975 * 0.3F;
            float userScale = ((Double)mod.scale.get()).floatValue();
            matrices.push();
            matrices.translate(m * MathHelper.abs(MathHelper.sin(k * 2.0F)), n * MathHelper.abs(MathHelper.sin(k * 2.0F)), -10.0F + 9.0F * MathHelper.sin(k));
            float o = 0.8F * userScale;
            matrices.scale(o, o, o);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(900.0F * MathHelper.abs(MathHelper.sin(k))));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(6.0F * MathHelper.cos(f * 8.0F)));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(6.0F * MathHelper.cos(f * 8.0F)));
            client.gameRenderer.getDiffuseLighting().setShaderLights(Type.ITEMS_3D);
            ItemRenderState itemRenderState = new ItemRenderState();
            client.getItemModelManager().clearAndUpdate(itemRenderState, this.field_59972, ItemDisplayContext.FIXED, client.world, null, 0);
            itemRenderState.render(matrices, queue, 15728880, OverlayTexture.DEFAULT_UV, 0);
            matrices.pop();
         }
      }
   }
}
