package com.student.addon.mixin;

import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends Input {
   @Inject(method = "method_3129", at = @At("TAIL"))
   private void onTick(CallbackInfo ci) {
      AutoTotemStudent module = (AutoTotemStudent)Modules.get().get(AutoTotemStudent.class);
      if (module != null && module.isActive() && module.eL()) {
         this.field_54155 = new PlayerInput(false, false, false, false, this.field_54155.jump(), this.field_54155.sneak(), false);
         this.field_55868 = Vec2f.ZERO;
      }
   }
}
