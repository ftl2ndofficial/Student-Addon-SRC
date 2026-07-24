package com.student.addon;

import java.lang.reflect.Field;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;

/* JADX INFO: compiled from: AutoFirework.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoFirework.class */
public class AutoFirework extends Module {
    private final SettingGroup rr;
    private final Setting<Integer> ri;
    private final Setting<Integer> FU;
    private int lB;
    

    

    

    public AutoFirework() {
        super(StudentAddon_o.ql, "Auto Firework", "Auto refill and use firework rockets.");
        this.rr = this.settings.getDefaultGroup();
        this.ri = this.rr.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay-ticks")).description("Thời gian giữa mỗi lần dùng firework (ticks).")).defaultValue(Integer.valueOf(20))).min(1).sliderMax(5000).build());
        this.FU = this.rr.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("hotbar-slot")).description("Slot hotbar để giữ firework (1-9).")).defaultValue(Integer.valueOf(1))).min(1).max(9).build());
        this.lB = 0;
    }

    public void onActivate() {
        if (StudentAddon_o.Z()) {
            this.lB = 0;
        } else {
            toggle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int cE() {
        try {
            Field declaredField = this.mc.player.getInventory().getClass().getDeclaredField("selectedSlot");
            declaredField.setAccessible(1);
            return ((Integer) declaredField.get(this.mc.player.getInventory())).intValue();
        } catch (Exception b) {
            b.printStackTrace();
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    private void cF(int slot) {
        try {
            Field declaredField = this.mc.player.getInventory().getClass().getDeclaredField("selectedSlot");
            declaredField.setAccessible(1);
            declaredField.set(this.mc.player.getInventory(), Integer.valueOf(slot));
        } catch (Exception b) {
            b.printStackTrace();
        }
    }

    @EventHandler
    private void cG(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null || !this.mc.player.isGliding()) {
            return;
        }
        int c = ((Integer) this.FU.get()).intValue() - 1;
        if (!this.mc.player.getInventory().getStack(c).isOf(Items.FIREWORK_ROCKET)) {
            Item[] class_1792VarArr = new Item[1];
            class_1792VarArr[0] = Items.FIREWORK_ROCKET;
            FindItemResult a = InvUtils.find(class_1792VarArr);
            if (a.found()) {
                InvUtils.move().from(a.slot()).toHotbar(c);
                return;
            }
            return;
        }
        this.lB += 1;
        if (this.lB < ((Integer) this.ri.get()).intValue()) {
            return;
        }
        this.lB = 0;
        int d = cE();
        cF(c);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(c));
        this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        cF(d);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(d));
    }
}
