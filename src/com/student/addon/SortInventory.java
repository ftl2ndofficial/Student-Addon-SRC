package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.mixin.HandledScreenAccessor;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.InventorySorter;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.client.gui.screen.ingame.HandledScreen;

/* JADX INFO: renamed from: bx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SortInventory.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bx.class */
public class SortInventory extends Module {
    private final SettingGroup zf;
    private final Setting<Keybind> mL;
    private boolean tV;
    private InventorySorter bs;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public SortInventory() {
        super(StudentAddon_o.ql, "Sort-Inventory", "Sort items A-Z theo vung chuot dang o.");
        this.zf = this.settings.getDefaultGroup();
        this.mL = this.zf.add(((KeybindSetting.Builder) ((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("sort-key")).description("Nhan phim nay de sort vung chuot dang o.")).defaultValue(Keybind.none())).build());
        this.tV = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @EventHandler
    private void rB(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.interactionManager == null) {
            return;
        }
        while (this.bs != null && !this.bs.tick(0)) {
        }
        if (this.bs != null && this.bs.tick(0)) {
            this.bs = null;
        }
        if (this.mc.currentScreen instanceof HandledScreen) {
            boolean b = ((Keybind) this.mL.get()).isPressed();
            if (!b) {
                this.tV = 0;
                return;
            }
            if (this.tV) {
                return;
            }
            this.tV = 1;
            if (this.bs != null) {
                return;
            }
            HandledScreenAccessor handledScreenAccessor = (HandledScreen) this.mc.currentScreen;
            Slot d = handledScreenAccessor.meteor$getFocusedSlot();
            if (d == null) {
                return;
            }
            this.bs = new InventorySorter(handledScreenAccessor, d);
        }
    }
}
