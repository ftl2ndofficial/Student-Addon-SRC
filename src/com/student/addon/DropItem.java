package com.student.addon;

import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.client.gui.screen.ingame.HandledScreen;

/* JADX INFO: compiled from: DropItem.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:DropItem.class */
public class DropItem extends Module {
    private final SettingGroup Dm;
    private final Setting<Keybind> ln;
    

    

    

    public DropItem() {
        super(StudentAddon_o.ql, "Drop-Item", "Tự động drop toàn bộ item được chọn.");
        this.Dm = this.settings.getDefaultGroup();
        this.ln = this.Dm.add(((KeybindSetting.Builder) ((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("drop-key")).description("Phím nhấn để drop hết item đang hover.")).defaultValue(Keybind.none())).action(this::kN).build());
    }

    private void kN() {
        Slot b;
        if (this.mc.player == null || this.mc.interactionManager == null || !(this.mc.currentScreen instanceof HandledScreen) || (b = this.mc.currentScreen.getFocusedSlot()) == null || !b.hasStack()) {
            return;
        }
        Item c = b.getStack().getItem();
        for (Slot a : this.mc.player.currentScreenHandler.slots) {
            if (a.hasStack() && a.getStack().getItem() == c) {
                this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, a.id, 1, SlotActionType.THROW, this.mc.player);
            }
        }
    }
}
