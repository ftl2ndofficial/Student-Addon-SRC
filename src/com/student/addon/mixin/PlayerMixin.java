package com.student.addon.mixin;

import com.student.addon.aN;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/PlayerMixin.class */
@Mixin({ClientPlayerEntity.class})
public class PlayerMixin {
    @Inject(method = {"sendMovementPackets"}, at = {@At("HEAD")}, cancellable = true)
    private void onSendMovementPackets(CallbackInfo ci) {
        if (Modules.get().isActive(FreezePlayer.class)) {
            BlockUtil.cancel();
        }
    }
}
