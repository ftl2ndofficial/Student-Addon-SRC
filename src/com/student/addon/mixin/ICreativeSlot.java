package com.student.addon.mixin;

import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/ICreativeSlot.class */
@Mixin(targets = {"net/minecraft/CreativeInventoryScreen$class_484"})
public interface ICreativeSlot {
    @Accessor("slot")
    Slot getInnerSlot();
}
