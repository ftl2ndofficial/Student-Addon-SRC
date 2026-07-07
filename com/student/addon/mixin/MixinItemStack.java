package com.student.addon.mixin;

import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class MixinItemStack {
   @Inject(method = "method_7964", at = @At("RETURN"), cancellable = true)
   private void fakeName(CallbackInfoReturnable<Text> cir) {
      Dupe mod = (Dupe)Modules.get().get(Dupe.class);
      if (mod != null && mod.isActive()) {
         if (Dupe.nq.get()) {
            Text heldName = mod.kX();
            if (heldName != null) {
               cir.setReturnValue(heldName.copy());
            }
         }
      }
   }
}
