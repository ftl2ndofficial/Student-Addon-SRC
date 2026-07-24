package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

/* JADX INFO: compiled from: KeyPearl.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:KeyPearl.class */
public class KeyPearl extends Module {
    private final Setting<Keybind> ev;
    private boolean kF;
    

    

    

    public KeyPearl() {
        super(StudentAddon_o.xS, "key-pear", "Throw pearl even if not in hotbar.");
        this.ev = this.settings.getDefaultGroup().add(((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("throw-key")).description("Throw pearl from inventory.")).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    @EventHandler
    private void nM(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (((Keybind) this.ev.get()).isPressed()) {
            if (!this.kF) {
                nN();
                this.kF = 1;
                return;
            }
            return;
        }
        this.kF = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    private void nN() {
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.ENDER_PEARL;
        FindItemResult a = InvUtils.find(class_1792VarArr);
        if (a.found()) {
            int b = this.mc.player.getInventory().getSelectedSlot();
            if (a.slot() >= 9L) {
                InvUtils.move().from(a.slot()).toHotbar(b);
            } else {
                InvUtils.swap(a.slot(), 0);
            }
            this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
            InvUtils.swap(b, 0);
        }
    }
}
