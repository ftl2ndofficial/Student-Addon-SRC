package com.student.addon.mixin;

import com.student.addon.C0018ar;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.screen.CrafterScreenHandler;
import net.minecraft.client.gui.screen.ingame.CrafterScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/CrafterScreenMixin.class */
@Mixin({CrafterScreen.class})
public class CrafterScreenMixin {
    /* JADX WARN: Multi-variable type inference failed */
    @Inject(method = {"init"}, at = {@At("TAIL")})
    private void onInit(CallbackInfo ci) {
        CrafterSetup module = (CrafterSetup) Modules.get().get(CrafterSetup.class);
        if (module == null || !module.je()) {
            return;
        }
        CrafterScreen screen = (CrafterScreen) this;
        CrafterScreenHandler handler = screen.getScreenHandler();
        HandledScreenAccessor accessor = (HandledScreenAccessor) this;
        for (int i = 0; i < 9; i++) {
            boolean ticked = module.jd(i);
            handler.setSlotEnabled(i, !ticked);
            accessor.invokeOnSlotChangedState(i, handler.syncId, !ticked);
        }
    }
}
