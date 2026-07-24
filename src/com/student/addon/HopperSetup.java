package com.student.addon;

import meteordevelopment.meteorclient.events.game.OpenScreenEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemSetting;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.SlotUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.HopperScreenHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.client.gui.screen.ingame.HopperScreen;

/* JADX INFO: compiled from: HopperSetup.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:HopperSetup.class */
public class HopperSetup extends Module {
    private final SettingGroup oc;
    private final Setting<HopperSetup_aU> qQ;
    private final Setting<Keybind> kH;
    private final Setting<Item> tX;
    private final Setting<Integer> ap;
    private final Setting<Item> zI;
    private final Setting<Integer> bZ;
    private final Setting<Item> sF;
    private final Setting<Integer> zg;
    private final Setting<Item> zy;
    private final Setting<Integer> ch;
    private final Setting<Item> nV;
    private final Setting<Integer> DW;
    private boolean hP;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public HopperSetup() {
        super(StudentAddon_o.ql, "hopper-setup", "Place items into hopper slots automatically.");
        this.oc = this.settings.getDefaultGroup();
        this.qQ = this.oc.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode")).description("Auto = fill when hopper opens. Keybind = press key to fill.")).defaultValue(HopperSetup_aU.iS)).build());
        this.kH = this.oc.add(((KeybindSetting.Builder) ((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("fill-key")).description("Key to trigger hopper fill.")).visible(() -> {
            return this.qQ.get() == HopperSetup_aU.Eb ? 1: 0;
        })).build());
        this.tX = this.oc.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("slot-1-item")).description("Item for hopper slot 1")).defaultValue(Items.AIR)).build());
        this.ap = this.oc.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("slot-1-count")).defaultValue(Integer.valueOf(1))).min(1).sliderMax(64).build());
        this.zI = this.oc.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("slot-2-item")).description("Item for hopper slot 2")).defaultValue(Items.AIR)).build());
        this.bZ = this.oc.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("slot-2-count")).defaultValue(Integer.valueOf(1))).min(1).sliderMax(64).build());
        this.sF = this.oc.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("slot-3-item")).description("Item for hopper slot 3")).defaultValue(Items.AIR)).build());
        this.zg = this.oc.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("slot-3-count")).defaultValue(Integer.valueOf(1))).min(1).sliderMax(64).build());
        this.zy = this.oc.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("slot-4-item")).description("Item for hopper slot 4")).defaultValue(Items.AIR)).build());
        this.ch = this.oc.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("slot-4-count")).defaultValue(Integer.valueOf(1))).min(1).sliderMax(64).build());
        this.nV = this.oc.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("slot-5-item")).description("Item for hopper slot 5")).defaultValue(Items.AIR)).build());
        this.DW = this.oc.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("slot-5-count")).defaultValue(Integer.valueOf(1))).min(1).sliderMax(64).build());
        this.hP = 0;
    }

    @EventHandler
    private void no(OpenScreenEvent event) {
        if (isActive() && this.qQ.get() == HopperSetup_aU.iS && (event.screen instanceof HopperScreen)) {
            nq();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void np(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (isActive() && this.qQ.get() == HopperSetup_aU.Eb && this.mc.player != null && (this.mc.player.currentScreenHandler instanceof HopperScreenHandler)) {
            if (((Keybind) this.kH.get()).isPressed()) {
                if (!this.hP) {
                    nq();
                    this.hP = 1;
                    return;
                }
                return;
            }
            this.hP = 0;
        }
    }

    private void nq() {
        Item[] b = new Item[5];
        b[0] = (Item) this.tX.get();
        b[1] = (Item) this.zI.get();
        b[2] = (Item) this.sF.get();
        b[3] = (Item) this.zy.get();
        b[4] = (Item) this.nV.get();
        int[] c = new int[5];
        c[0] = ((Integer) this.ap.get()).intValue();
        c[1] = ((Integer) this.TreeFarm_bZ.get()).intValue();
        c[2] = ((Integer) this.zg.get()).intValue();
        c[3] = ((Integer) this.WindPearlMacro.get()).intValue();
        c[4] = ((Integer) this.DW.get()).intValue();
        for (int a = 0; a < 5L; a++) {
            if (b[a] != null && b[a] != Items.AIR) {
                nr(a, b[a], c[a]);
            }
        }
    }

    private void nr(int hopperSlot, Item item, int amount) {
        int e;
        if (this.mc.player == null || this.mc.interactionManager == null) {
            return;
        }
        int j = amount;
        for (int f = 0; f <= (35) && j > 0; f++) {
            if (this.mc.player.getInventory().getStack(f).getItem() == item) {
                int c = this.mc.player.getInventory().getStack(f).getCount();
                int d = this.mc.player.currentScreenHandler.syncId;
                if (SlotUtils.isHotbar(f)) {
                    e = (32) + f;
                } else if (SlotUtils.isMain(f)) {
                    e = (5) + (f - 9);
                }
                if (c <= j) {
                    this.mc.interactionManager.clickSlot(d, e, 0, SlotActionType.PICKUP, this.mc.player);
                    this.mc.interactionManager.clickSlot(d, hopperSlot, 0, SlotActionType.PICKUP, this.mc.player);
                    j -= c;
                } else {
                    this.mc.interactionManager.clickSlot(d, e, 0, SlotActionType.PICKUP, this.mc.player);
                    for (int b = 0; b < j; b++) {
                        this.mc.interactionManager.clickSlot(d, hopperSlot, 1, SlotActionType.PICKUP, this.mc.player);
                    }
                    this.mc.interactionManager.clickSlot(d, e, 0, SlotActionType.PICKUP, this.mc.player);
                    j = 0;
                }
            }
        }
    }
}
