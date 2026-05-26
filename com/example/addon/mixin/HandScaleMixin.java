package com.example.addon.mixin;

import com.example.addon.modules.SwingHand;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HandScaleMixin {
   @Inject(method = "method_3228", at = @At("HEAD"), cancellable = true)
   private void onRenderFirstPersonItem(
      AbstractClientPlayerEntity player,
      float tickProgress,
      float pitch,
      Hand hand,
      float swingProgress,
      ItemStack item,
      float equipProgress,
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int light,
      CallbackInfo ci
   ) {
      SwingHand mod = (SwingHand)Modules.get().get(SwingHand.class);
      if (mod != null && mod.isActive()) {
         if (!item.isEmpty()) {
            boolean isMainHand = hand == Hand.MAIN_HAND;
            Arm arm = isMainHand ? player.method_6068() : player.method_6068().getOpposite();
            float dir = arm == Arm.RIGHT ? 1.0F : -1.0F;
            matrices.push();
            float speed = ((Double)mod.speed.get()).floatValue() / 100.0F;
            float swingAmount = MathHelper.sin(MathHelper.sqrt(Math.min(swingProgress / speed, 1.0F)) * (float) Math.PI);
            matrices.translate(((Double)mod.xPos.get()).floatValue() * dir, ((Double)mod.yPos.get()).floatValue(), ((Double)mod.zPos.get()).floatValue());
            float swingRotX = MathHelper.lerp(swingAmount, 0.0F, ((Double)mod.xSwingRot.get()).floatValue());
            float swingRotY = MathHelper.lerp(swingAmount, 0.0F, ((Double)mod.ySwingRot.get()).floatValue() * dir);
            float swingRotZ = MathHelper.lerp(swingAmount, 0.0F, ((Double)mod.zSwingRot.get()).floatValue());
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(((Double)mod.rotX.get()).floatValue() + swingRotX));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(((Double)mod.rotY.get()).floatValue() + swingRotY));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(((Double)mod.rotZ.get()).floatValue() + swingRotZ));
            float s = ((Double)mod.scale.get()).floatValue();
            matrices.scale(s, s, s);
            MinecraftClient client = MinecraftClient.getInstance();
            ItemDisplayContext ctx = arm == Arm.RIGHT ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
            ItemRenderState itemRenderState = new ItemRenderState();
            client.getItemModelManager().clearAndUpdate(itemRenderState, item, ctx, client.world, player, player.method_5628() + ctx.ordinal());
            itemRenderState.render(matrices, orderedRenderCommandQueue, light, OverlayTexture.DEFAULT_UV, 0);
            matrices.pop();
            ci.cancel();
         }
      }
   }
}
