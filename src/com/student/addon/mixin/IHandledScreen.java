package com.student.addon.mixin;

import java.util.Set;
import net.minecraft.screen.slot.Slot;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/IHandledScreen.class */
@Mixin({HandledScreen.class})
public interface IHandledScreen {
    @Accessor("focusedSlot")
    @Nullable
    Slot getFocusedSlot();

    @Accessor("cursorDragging")
    boolean isCursorDragging();

    @Invoker("getSlotAt")
    @Nullable
    Slot invokeGetSlotAt(double d, double d2);

    @Accessor("cursorDragSlots")
    Set<Slot> getCursorDragSlots();

    @Accessor("cancelNextRelease")
    boolean isCancelNextRelease();
}
