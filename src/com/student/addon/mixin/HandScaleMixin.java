package com.student.addon.mixin;

import com.student.addon.bR;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.util.Hand;
import net.minecraft.util.Arm;
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/HandScaleMixin.class */
@Mixin({HeldItemRenderer.class})
public class HandScaleMixin {
    @Inject(method = {"renderFirstPersonItem"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderFirstPersonItem(AbstractClientPlayerEntity player, float tickProgress, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, CallbackInfo ci) {
        ItemDisplayContext class_811Var;
        SwingHand mod = (SwingHand) Modules.get().get(SwingHand.class);
        if (mod == null || !mod.isActive() || item.isEmpty()) {
            return;
        }
        boolean isMainHand = hand == Hand.MAIN_HAND;
        Arm arm = isMainHand ? player.getMainArm() : player.getMainArm().getOpposite();
        float dir = arm == Arm.RIGHT ? 1.0f : -1.0f;
        matrices.push();
        float speed = ((Double) mod.ja.get()).floatValue() / 100.0f;
        float swingAmount = MathHelper.sin(MathHelper.sqrt(Math.min(swingProgress / speed, 1.0f)) * 3.1415927f);
        matrices.translate(((Double) mod.Dq.get()).floatValue() * dir, ((Double) mod.EG.get()).floatValue(), ((Double) mod.Eg.get()).floatValue());
        float swingRotX = MathHelper.lerp(swingAmount, 0.0f, ((Double) mod.ItemSwap.get()).floatValue());
        float swingRotY = MathHelper.lerp(swingAmount, 0.0f, ((Double) mod.FV.get()).floatValue() * dir);
        float swingRotZ = MathHelper.lerp(swingAmount, 0.0f, ((Double) mod.lD.get()).floatValue());
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(((Double) mod.pi.get()).floatValue() + swingRotX));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(((Double) mod.jN.get()).floatValue() + swingRotY));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(((Double) mod.dT.get()).floatValue() + swingRotZ));
        float s = ((Double) mod.cA.get()).floatValue();
        matrices.scale(s, s, s);
        MinecraftClient client = MinecraftClient.getInstance();
        if (arm == Arm.RIGHT) {
            class_811Var = ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
        } else {
            class_811Var = ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
        }
        ItemDisplayContext ctx = class_811Var;
        ItemRenderState itemRenderState = new ItemRenderState();
        client.getItemModelManager().clearAndUpdate(itemRenderState, item, ctx, client.world, player, player.getId() + ctx.ordinal());
        itemRenderState.render(matrices, orderedRenderCommandQueue, light, OverlayTexture.DEFAULT_UV, 0);
        matrices.pop();
        BlockUtil.cancel();
    }
}
