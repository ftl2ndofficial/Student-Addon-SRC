package com.example.addon.mixin;

import com.example.addon.modules.ChatColorPicker;
import com.example.addon.modules.StudentFreeCam;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
   @Shadow
   private double field_1789;
   @Shadow
   private double field_1787;

   @Inject(method = "method_1606", at = @At("HEAD"), cancellable = true)
   private void onUpdateMouse(CallbackInfo ci) {
      StudentFreeCam freecam = (StudentFreeCam)Modules.get().get(StudentFreeCam.class);
      if (freecam != null && freecam.isActive()) {
         freecam.changeLookDirection(this.field_1789, this.field_1787);
         this.field_1789 = 0.0;
         this.field_1787 = 0.0;
         ci.cancel();
      }
   }

   @Inject(method = "method_1601", at = @At("HEAD"))
   private void onMouseButton(long window, MouseInput input, int action, CallbackInfo ci) {
      if (action == 1 && input.button() == 0) {
         ChatColorPicker module = (ChatColorPicker)Modules.get().get(ChatColorPicker.class);
         if (module != null && module.isActive()) {
            module.onMouseClick();
         }
      }
   }
}
