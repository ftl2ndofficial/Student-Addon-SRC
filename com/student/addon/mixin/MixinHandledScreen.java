package com.student.addon.mixin;

import java.util.List;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public class MixinHandledScreen {
   @Inject(method = "method_51454(Lnet/minecraft/class_1799;)Ljava/util/List;", at = @At("HEAD"))
   private void flagOn(ItemStack stack, CallbackInfoReturnable<List<Text>> cir) {
      Dupe mod = (Dupe)Modules.get().get(Dupe.class);
      if (mod != null && mod.isActive()) {
         Dupe.nq.set(true);
      }
   }

   @Inject(method = "method_51454(Lnet/minecraft/class_1799;)Ljava/util/List;", at = @At("RETURN"))
   private void injectFakeLore(ItemStack stack, CallbackInfoReturnable<List<Text>> cir) {
      Dupe.nq.set(false);
      Dupe mod = (Dupe)Modules.get().get(Dupe.class);
      if (mod != null && mod.isActive()) {
         List<Text> lore = mod.kY();
         int color = mod.kZ();
         Text heldName = mod.kX();
         if (heldName != null) {
            ItemStack held = MinecraftClient.getInstance().player.method_6047();
            if (stack != held && stack.getItem() != held.getItem()) {
               if (stack.getItem() != Registries.ITEM.method_63535(mod.kW())) {
                  List<Text> tooltip = (List<Text>)cir.getReturnValue();
                  if (tooltip != null && !tooltip.isEmpty()) {
                     tooltip.set(0, Text.literal(heldName.getString()).setStyle(Style.EMPTY.withColor(color)));
                     tooltip.subList(1, tooltip.size()).clear();
                     if (lore != null) {
                        tooltip.addAll(lore);
                     }
                  }
               }
            }
         }
      }
   }
}
