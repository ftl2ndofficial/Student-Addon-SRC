package com.student.addon;

import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;

/* JADX INFO: compiled from: ItemSwap.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ItemSwap.class */
public class ItemSwap extends Module {
    private final SettingGroup Fq;
    private final Setting<Integer> sx;
    

    

    

    public ItemSwap() {
        super(StudentAddon_o.xS, "item-swap", "Swaps to a slot when attacking, works with Kill Aura.");
        this.Fq = this.settings.getDefaultGroup();
        this.sx = this.Fq.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("swap-slot")).description("Slot to swap to when attacking.")).defaultValue(Integer.valueOf(1))).min(0).max(8).build());
    }

    @EventHandler
    private void nv(AttackEntityEvent event) {
        int b;
        int c;
        if (this.mc.player == null || (b = this.mc.player.getInventory().getSelectedSlot()) == (c = ((Integer) this.sx.get()).intValue())) {
            return;
        }
        this.mc.player.getInventory().setSelectedSlot(c);
        this.mc.interactionManager.attackEntity(this.mc.player, event.entity);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.mc.player.getInventory().setSelectedSlot(b);
    }
}
