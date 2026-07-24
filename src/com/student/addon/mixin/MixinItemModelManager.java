package com.student.addon.mixin;

import com.student.addon.aG;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.component.DataComponentTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/* JADX INFO: loaded from: Student-1.21.11.jar:com/student/addon/mixin/MixinItemModelManager.class */
@Mixin({ItemModelManager.class})
public class MixinItemModelManager {
    @ModifyVariable(method = {"update"}, at = @At("HEAD"), argsOnly = true, index = 2)
    private ItemStack fakeModel(ItemStack stack) {
        Dupe mod = (Dupe) Modules.get().get(Dupe.class);
        if (mod == null || !mod.isActive()) {
            return stack;
        }
        Identifier heldModel = mod.kV();
        if (heldModel == null) {
            return stack;
        }
        ItemStack fake = stack.copy();
        fake.set(DataComponentTypes.ITEM_MODEL, heldModel);
        return fake;
    }
}
