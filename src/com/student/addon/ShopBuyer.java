package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

/* JADX INFO: renamed from: bw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShopBuyer.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bw.class */
public class ShopBuyer extends Module {
    private final SettingGroup ro;
    private final Setting<Integer> xr;
    private final Setting<Boolean> wq;
    private final Setting<Integer> xR;
    private final Setting<ShopBuyer_br> yy;
    private final Setting<ShopBuyer_bs> Db;
    private final Setting<ShopBuyer_bv> qF;
    private final Setting<ShopBuyer_bu> jX;
    private final Setting<ShopBuyer_bt> bU;
    private int bj;
    private int tR;
    private int tB;
    private boolean rd;
    private int nT;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public ShopBuyer() {
        super(StudentAddon_o.ql, "Shop Buyer", "Auto buy shop.");
        this.ro = this.settings.getDefaultGroup();
        this.xr = this.ro.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay")).defaultValue(Integer.valueOf(10))).min(1).max(100).build());
        this.wq = this.ro.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("infinite")).defaultValue(Boolean.valueOf(0))).build());
        this.xR = this.ro.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("buy-amount")).defaultValue(Integer.valueOf(5))).min(1).sliderMax(100).visible(() -> {
            return !((Boolean) this.wq.get()).booleanValue() ? 1: 0;
        })).build());
        this.yy = this.ro.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("category")).defaultValue(ShopBuyer_br.bu)).build());
        this.Db = this.ro.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("end-items")).visible(() -> {
            return this.yy.get() == ShopBuyer_br.bu ? 1: 0;
        })).defaultValue(ShopBuyer_bs.aj)).build());
        this.qF = this.ro.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("nether-items")).visible(() -> {
            return this.yy.get() == ShopBuyer_br.gG ? 1: 0;
        })).defaultValue(ShopBuyer_bv.AV)).build());
        this.jX = this.ro.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("gear-items")).visible(() -> {
            return this.yy.get() == ShopBuyer_br.fb ? 1: 0;
        })).defaultValue(ShopBuyer_bu.b)).build());
        this.bU = this.ro.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("food-items")).visible(() -> {
            return this.yy.get() == ShopBuyer_br.nJ ? 1: 0;
        })).defaultValue(ShopBuyer_bt.nG)).build());
        this.bj = 0;
        this.tR = 0;
        this.tB = 0;
        this.rd = 0;
        this.nT = 0;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.bj = 0;
        this.tR = 0;
        this.tB = 0;
        this.rd = 0;
        this.nT = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v101, types: [boolean, int] */
    @EventHandler
    private void rj(TickEvent.Pre event) throws MatchException {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null) {
            return;
        }
        rs();
        if (rt()) {
            ChatUtils.info("Inventory full! Module stopped.", new Object[0]);
            toggle();
            return;
        }
        if (!((Boolean) this.wq.get()).booleanValue() && this.tB >= ((Integer) this.xR.get()).intValue()) {
            toggle();
            return;
        }
        if (this.bj > 0) {
            this.bj -= 1;
            return;
        }
        ScreenHandler g = this.mc.player.currentScreenHandler;
        if (this.tR != 0 && !(g instanceof GenericContainerScreenHandler)) {
            ChatUtils.info("Shop GUI closed. Module stopped.", new Object[0]);
            toggle();
            return;
        }
        if (!(g instanceof GenericContainerScreenHandler)) {
            ChatUtils.sendPlayerMsg("/shop");
            this.bj = ((Integer) this.xr.get()).intValue();
            return;
        }
        GenericContainerScreenHandler h = (GenericContainerScreenHandler) g;
        if (this.tR == 0) {
            rm(h);
            this.tR = 1;
            this.bj = ((Integer) this.xr.get()).intValue();
            return;
        }
        if (this.tR == 1) {
            if (rk(h, rl()) == -1) {
                this.bj = ((Integer) this.xr.get()).intValue();
                return;
            }
            rn(h);
            this.tR = 2;
            this.bj = ((Integer) this.xr.get()).intValue();
            return;
        }
        if (this.tR == 2) {
            if (!h.getSlot(13).getStack().isOf(rl())) {
                this.tR = 0;
                this.rd = 0;
                this.bj = ((Integer) this.xr.get()).intValue();
                return;
            } else {
                if (!this.rd) {
                    this.mc.interactionManager.clickSlot(h.syncId, 17, 0, SlotActionType.PICKUP, this.mc.player);
                    this.rd = 1;
                    this.bj = ((Integer) this.xr.get()).intValue();
                    return;
                }
                this.tR = 3;
            }
        }
        if (this.tR == 3L) {
            if (!h.getSlot(13).getStack().isOf(rl())) {
                this.tR = 0;
                this.rd = 0;
                this.bj = ((Integer) this.xr.get()).intValue();
                return;
            }
            if (((Boolean) this.wq.get()).booleanValue() || this.nT < ((Integer) this.xR.get()).intValue()) {
                this.mc.interactionManager.clickSlot(h.syncId, 23, 0, SlotActionType.PICKUP, this.mc.player);
                Item e = rl();
                for (int d = 0; d < this.mc.player.getInventory().size(); d++) {
                    ItemStack b = this.mc.player.getInventory().getStack(d);
                    if (!b.isEmpty() && b.isOf(e)) {
                        int c = -1;
                        int a = 0;
                        while (true) {
                            if (a >= this.mc.player.currentScreenHandler.slots.size()) {
                                break;
                            }
                            if (((Slot) this.mc.player.currentScreenHandler.slots.get(a)).inventory != this.mc.player.getInventory() || ((Slot) this.mc.player.currentScreenHandler.slots.get(a)).getIndex() != d) {
                                a++;
                            } else {
                                c = a;
                                break;
                            }
                        }
                        if (c != -1L) {
                            this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, c, 1, SlotActionType.THROW, this.mc.player);
                        }
                    }
                }
                this.nT += 1;
                this.bj = ((Integer) this.xr.get()).intValue();
                return;
            }
            toggle();
        }
    }

    private int rk(GenericContainerScreenHandler handler, Item target) {
        for (int a = 0; a < handler.getRows() * 9; a++) {
            if (handler.getSlot(a).getStack().isOf(target)) {
                return a;
            }
        }
        return -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item rl() throws MatchException {
        switch (((ShopBuyer_br) this.yy.get()).ordinal()) {
            case 0:
                return ro();
            case 1:
                return rp();
            case 2:
                return rq();
            case 3:
                return rr();
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private void rm(GenericContainerScreenHandler handler) throws MatchException {
        Item class_1792Var;
        switch (((ShopBuyer_br) this.yy.get()).ordinal()) {
            case 0:
                class_1792Var = Items.END_STONE;
                break;
            case 1:
                class_1792Var = Items.NETHERRACK;
                break;
            case 2:
                class_1792Var = Items.TOTEM_OF_UNDYING;
                break;
            case 3:
                class_1792Var = Items.COOKED_BEEF;
                break;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
        Item c = class_1792Var;
        for (int a = 0; a < handler.getRows() * 9L; a++) {
            if (handler.getSlot(a).getStack().isOf(c)) {
                this.mc.interactionManager.clickSlot(handler.syncId, a, 0, SlotActionType.PICKUP, this.mc.player);
                return;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private void rn(GenericContainerScreenHandler handler) throws MatchException {
        Item b = rl();
        int c = rk(handler, b);
        if (c != -1) {
            this.mc.interactionManager.clickSlot(handler.syncId, c, 0, SlotActionType.PICKUP, this.mc.player);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item ro() throws MatchException {
        switch (((ShopBuyer_bs) this.Db.get()).ordinal()) {
            case 0:
                return Items.ENDER_CHEST;
            case 1:
                return Items.ENDER_PEARL;
            case 2:
                return Items.END_STONE;
            case 3:
                return Items.DRAGON_BREATH;
            case 4:
                return Items.END_ROD;
            case 5:
                return Items.CHORUS_FRUIT;
            case 6:
                return Items.POPPED_CHORUS_FRUIT;
            case 7:
                return Items.SHULKER_SHELL;
            case 8:
                return Items.SHULKER_BOX;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item rp() throws MatchException {
        switch (((ShopBuyer_bv) this.qF.get()).ordinal()) {
            case 0:
                return Items.BLAZE_ROD;
            case 1:
                return Items.NETHER_WART;
            case 2:
                return Items.GLOWSTONE_DUST;
            case 3:
                return Items.MAGMA_CREAM;
            case 4:
                return Items.GHAST_TEAR;
            case 5:
                return Items.QUARTZ;
            case 6:
                return Items.SOUL_SAND;
            case 7:
                return Items.MAGMA_BLOCK;
            case 8:
                return Items.CRYING_OBSIDIAN;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item rq() throws MatchException {
        switch (((ShopBuyer_bu) this.jX.get()).ordinal()) {
            case 0:
                return Items.OBSIDIAN;
            case 1:
                return Items.END_CRYSTAL;
            case 2:
                return Items.RESPAWN_ANCHOR;
            case 3:
                return Items.GLOWSTONE;
            case 4:
                return Items.TOTEM_OF_UNDYING;
            case 5:
                return Items.ENDER_PEARL;
            case 6:
                return Items.GOLDEN_APPLE;
            case 7:
                return Items.EXPERIENCE_BOTTLE;
            case 8:
                return Items.TIPPED_ARROW;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item rr() throws MatchException {
        switch (((ShopBuyer_bt) this.TrapBuild_bU.get()).ordinal()) {
            case 0:
                return Items.POTATO;
            case 1:
                return Items.SWEET_BERRIES;
            case 2:
                return Items.MELON_SLICE;
            case 3:
                return Items.CARROT;
            case 4:
                return Items.APPLE;
            case 5:
                return Items.COOKED_CHICKEN;
            case 6:
                return Items.COOKED_BEEF;
            case 7:
                return Items.GOLDEN_CARROT;
            case 8:
                return Items.GOLDEN_APPLE;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    private void rs() {
        int b = this.mc.player.getInventory().getSelectedSlot();
        if (this.mc.player.getInventory().getStack(b).isEmpty()) {
            return;
        }
        for (int a = 0; a < 9L; a++) {
            if (this.mc.player.getInventory().getStack(a).isEmpty()) {
                this.mc.player.getInventory().setSelectedSlot(a);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean rt() {
        for (int a = 0; a < this.mc.player.getInventory().size(); a++) {
            if (this.mc.player.getInventory().getStack(a).isEmpty()) {
                return 0;
            }
        }
        return 1;
    }
}
