package com.example.addon.mixin;

import com.example.addon.modules.ChatColorPicker;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.text.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/class_338$class_12235")
public class ChatHudInteractableMixin {
   @Inject(method = "method_75815(Lnet/minecraft/class_2583;)V", at = @At("HEAD"))
   private void onAccept(Style style, CallbackInfo ci) {
      if (style != null) {
         ChatColorPicker module = (ChatColorPicker)Modules.get().get(ChatColorPicker.class);
         if (module != null && module.isActive()) {
            module.captureStyle(style);
         }
      }
   }
}
