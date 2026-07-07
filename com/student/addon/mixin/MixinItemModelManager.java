package com.student.addon.mixin;

import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelManager.class)
public class MixinItemModelManager {
   @ModifyVariable(method = "method_65596", at = @At("HEAD"), argsOnly = true, index = 2)
   private ItemStack fakeModel(ItemStack stack) {
      Dupe mod = (Dupe)Modules.get().get(Dupe.class);
      if (mod != null && mod.isActive()) {
         Identifier heldModel = mod.kW();
         if (heldModel == null) {
            return stack;
         }

         ItemStack fake = stack.copy();
         fake.set(DataComponentTypes.ITEM_MODEL, heldModel);
         return fake;
      } else {
         return stack;
      }
   }
}
