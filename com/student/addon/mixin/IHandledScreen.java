package com.student.addon.mixin;

import java.util.Set;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(HandledScreen.class)
public interface IHandledScreen {
   @Accessor("field_2787")
   @Nullable
   Slot getFocusedSlot();

   @Accessor("field_2794")
   boolean isCursorDragging();

   @Invoker("method_64240")
   @Nullable
   Slot invokeGetSlotAt(double var1, double var3);

   @Accessor("field_2793")
   Set<Slot> getCursorDragSlots();

   @Accessor("field_2798")
   boolean isCancelNextRelease();
}
