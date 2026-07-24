package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;

/* JADX INFO: compiled from: AutoJoin.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoJoin.class */
public class AutoJoin extends Module {
    private final SettingGroup Cy;
    private final Setting<Integer> ta;
    private int FG;
    private int fU;
    private int lz;
    

    

    

    public AutoJoin() {
        super(StudentAddon_o.ql, "Auto-Join", "Only for Student");
        this.Cy = this.settings.getDefaultGroup();
        this.ta = this.Cy.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("target-slot")).description("Slot")).defaultValue(Integer.valueOf(22))).min(0).sliderMax(53).build());
        this.FG = 0;
        this.fU = 0;
        this.lz = 0;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.FG = 100;
        this.fU = 0;
        this.lz = 0;
    }

    @EventHandler
    private void cY(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.FG > 0) {
            this.FG -= 1;
            return;
        }
        if (this.fU == 0) {
            int c = -1;
            int a = 0;
            while (true) {
                if (a >= 9) {
                    break;
                }
                if (!this.mc.player.getInventory().getStack(a).isOf(Items.CLOCK)) {
                    a++;
                } else {
                    c = a;
                    break;
                }
            }
            if (c == -1L) {
                Item[] class_1792VarArr = new Item[1];
                class_1792VarArr[0] = Items.CLOCK;
                FindItemResult b = InvUtils.find(class_1792VarArr);
                if (b.found()) {
                    InvUtils.move().from(b.slot()).toHotbar(0);
                    this.FG = 2;
                    return;
                }
                return;
            }
            int d = this.mc.player.getInventory().getSelectedSlot();
            this.mc.player.getInventory().setSelectedSlot(c);
            this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(c));
            this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
            this.mc.player.swingHand(Hand.MAIN_HAND);
            this.mc.player.getInventory().setSelectedSlot(d);
            this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(d));
            this.fU = 1;
            this.FG = 20;
            return;
        }
        if (this.fU == 1L) {
            GenericContainerScreen class_476Var = this.mc.currentScreen;
            if (!(class_476Var instanceof GenericContainerScreen)) {
                this.FG = 5;
                return;
            }
            GenericContainerScreen g = class_476Var;
            GenericContainerScreenHandler h = g.getScreenHandler();
            for (int f = 0; f < h.slots.size(); f++) {
                if (((Slot) h.slots.get(f)).getStack().isOf(Items.LIME_STAINED_GLASS_PANE)) {
                    this.mc.interactionManager.clickSlot(h.syncId, f, 0, SlotActionType.PICKUP, this.mc.player);
                    this.lz += 1;
                    if (this.lz < 3L) {
                        this.FG = 20;
                        return;
                    }
                    this.fU = 2;
                    this.FG = 2;
                    this.lz = 0;
                    return;
                }
            }
            this.lz += 1;
            if (this.lz < 3L) {
                this.FG = 20;
                return;
            }
            this.fU = 2;
            this.FG = 2;
            this.lz = 0;
            return;
        }
        if (this.fU == 2) {
            GenericContainerScreen class_476Var2 = this.mc.currentScreen;
            if (class_476Var2 instanceof GenericContainerScreen) {
                GenericContainerScreen j = class_476Var2;
                GenericContainerScreenHandler k = j.getScreenHandler();
                this.mc.interactionManager.clickSlot(k.syncId, ((Integer) this.ta.get()).intValue(), 0, SlotActionType.PICKUP, this.mc.player);
                this.fU = 0;
                this.FG = 100;
                this.lz = 0;
            }
        }
    }
}
