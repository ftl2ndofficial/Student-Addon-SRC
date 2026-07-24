package com.student.addon.mixin;

import com.student.addon.C0063l;
import com.student.addon.C0066o;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/MixinTitleScreen.class */
@Mixin({TitleScreen.class})
public class MixinTitleScreen {
    private static boolean keyChecked = false;

    @Inject(method = {"init"}, at = {@At("HEAD")})
    private void onInit(CallbackInfo ci) {
        if (keyChecked) {
            return;
        }
        keyChecked = true;
        if (StudentAddon_o.Z()) {
            return;
        }
        String hwid = StudentAddon_o.aj();
        MinecraftClient.getInstance().setScreen(new KeyScreen(hwid, (TitleScreen) this));
    }
}
