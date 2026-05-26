package com.example.addon.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(HandledScreen.class)
public interface HandledScreenAccessor {
   @Invoker("method_54590")
   void invokeOnSlotChangedState(int var1, int var2, boolean var3);
}
