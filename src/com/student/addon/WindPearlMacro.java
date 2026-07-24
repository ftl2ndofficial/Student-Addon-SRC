package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

/* JADX INFO: compiled from: WindPearlMacro.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:WindPearlMacro.class */
public class WindPearlMacro extends Module {
    private final SettingGroup EU;
    private final Setting<Integer> Ct;
    private int mx;
    private boolean fB;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public WindPearlMacro() {
        super(StudentAddon_o.xS, "Wind-Pearl-Macro", "Throws an ender pearl then uses a wind charge after a delay.");
        this.EU = this.settings.getDefaultGroup();
        this.Ct = this.EU.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay")).description("Delay in ticks between pearl throw and wind charge.")).defaultValue(Integer.valueOf(8))).min(1).sliderMax(20).build());
        this.mx = 0;
        this.fB = 0;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null) {
            toggle();
            return;
        }
        int a = xk(Items.ENDER_PEARL);
        if (a == -1L) {
            toggle();
            return;
        }
        InvUtils.swap(a, 1);
        this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        InvUtils.swapBack();
        this.fB = 1;
        this.mx = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        this.fB = 0;
        this.mx = 0;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
    @EventHandler
    private void xj(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (!this.fB || this.mc.player == null) {
            return;
        }
        this.mx += 1;
        if (this.mx < ((Integer) this.Ct.get()).intValue()) {
            return;
        }
        int b = xk(Items.WIND_CHARGE);
        if (b == -1L) {
            toggle();
            return;
        }
        InvUtils.swap(b, 1);
        this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        InvUtils.swapBack();
        toggle();
    }

    private int xk(Item item) {
        for (int a = 0; a < 9; a++) {
            if (this.mc.player.getInventory().getStack(a).isOf(item)) {
                return a;
            }
        }
        return -1;
    }
}
