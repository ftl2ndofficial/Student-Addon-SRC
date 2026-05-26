package com.example.addon.mixin;

import com.example.addon.modules.CrafterSetup;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.gui.screen.ingame.CrafterScreen;
import net.minecraft.screen.CrafterScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CrafterScreen.class)
public class CrafterScreenMixin {
   @Inject(method = "method_25426", at = @At("TAIL"))
   private void onInit(CallbackInfo ci) {
      CrafterSetup module = (CrafterSetup)Modules.get().get(CrafterSetup.class);
      if (module != null && module.shouldAutoApply()) {
         CrafterScreen screen = (CrafterScreen)this;
         CrafterScreenHandler handler = (CrafterScreenHandler)screen.method_17577();
         HandledScreenAccessor accessor = (HandledScreenAccessor)this;

         for (int i = 0; i < 9; i++) {
            boolean ticked = module.isSlotEnabled(i);
            handler.setSlotEnabled(i, !ticked);
            accessor.invokeOnSlotChangedState(i, handler.field_7763, !ticked);
         }
      }
   }
}
