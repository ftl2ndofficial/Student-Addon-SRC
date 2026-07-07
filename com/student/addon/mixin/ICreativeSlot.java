package com.student.addon.mixin;

import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "net/minecraft/class_481$class_484")
public interface ICreativeSlot {
   @Accessor("field_2898")
   Slot getInnerSlot();
}
