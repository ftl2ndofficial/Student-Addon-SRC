package com.student.addon.mixin;

import com.student.addon.aG;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/MixinItemStack.class */
@Mixin({ItemStack.class})
public class MixinItemStack {
    @Inject(method = {"getName"}, at = {@At("RETURN")}, cancellable = true)
    private void fakeName(CallbackInfoReturnable<Text> cir) {
        Text heldName;
        Dupe mod = (Dupe) Modules.get().get(Dupe.class);
        if (mod == null || !mod.isActive() || !Dupe.eK.get().booleanValue() || (heldName = mod.kW()) == null) {
            return;
        }
        cir.setReturnValue(heldName.copy());
    }
}
