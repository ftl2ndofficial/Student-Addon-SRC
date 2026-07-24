package com.student.addon.mixin;

import com.student.addon.C0004ad;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.text.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/ChatHudInteractableMixin.class */
@Mixin(targets = {"net/minecraft/ChatHud$class_12235"})
public class ChatHudInteractableMixin {
    @Inject(method = {"accept(Lnet/minecraft/Style;)V"}, at = {@At("HEAD")})
    private void onAccept(Style style, CallbackInfo ci) {
        ChatColorPicker module;
        if (style != null && (module = (ChatColorPicker) Modules.get().get(ChatColorPicker.class)) != null && module.isActive()) {
            module.gH(style);
        }
    }
}
