package com.student.addon.mixin;

import com.student.addon.aG;
import java.util.Collection;
import java.util.List;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.text.Style;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.registry.Registries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/MixinHandledScreen.class */
@Mixin({HandledScreen.class})
public class MixinHandledScreen {
    @Inject(method = {"getTooltipFromItem(Lnet/minecraft/ItemStack;)Ljava/util/List;"}, at = {@At("HEAD")})
    private void flagOn(ItemStack stack, CallbackInfoReturnable<List<Text>> cir) {
        Dupe mod = (Dupe) Modules.get().get(Dupe.class);
        if (mod == null || !mod.isActive()) {
            return;
        }
        Dupe.eK.set(true);
    }

    @Inject(method = {"getTooltipFromItem(Lnet/minecraft/ItemStack;)Ljava/util/List;"}, at = {@At("RETURN")})
    private void injectFakeLore(ItemStack stack, CallbackInfoReturnable<List<Text>> cir) {
        ItemStack held;
        List<Text> tooltip;
        Dupe.eK.set(false);
        Dupe mod = (Dupe) Modules.get().get(Dupe.class);
        if (mod == null || !mod.isActive()) {
            return;
        }
        Collection<? extends Text> lore = mod.kX();
        int color = mod.kY();
        Text heldName = mod.kW();
        if (heldName == null || stack == (held = MinecraftClient.getInstance().player.getMainHandStack()) || stack.getItem() == held.getItem() || stack.getItem() == Registries.ITEM.get(mod.kV()) || (tooltip = (List) cir.getReturnValue()) == null || tooltip.isEmpty()) {
            return;
        }
        tooltip.set(0, Text.literal(heldName.getString()).setStyle(Style.EMPTY.withColor(color)));
        tooltip.subList(1, tooltip.size()).clear();
        if (lore != null) {
            tooltip.addAll(lore);
        }
    }
}
