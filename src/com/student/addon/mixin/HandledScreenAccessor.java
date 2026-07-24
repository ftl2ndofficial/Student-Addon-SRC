package com.student.addon.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/HandledScreenAccessor.class */
@Mixin({HandledScreen.class})
public interface HandledScreenAccessor {
    @Invoker("onSlotChangedState")
    void invokeOnSlotChangedState(int i, int i2, boolean z);
}
