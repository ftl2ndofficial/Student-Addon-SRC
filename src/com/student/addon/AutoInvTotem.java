package com.student.addon;

import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.OpenScreenEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;

/* JADX INFO: compiled from: AutoInvTotem.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoInvTotem.class */
public class AutoInvTotem extends Module {
    private final SettingGroup xG;
    private final Setting<Integer> ow;
    private final Setting<Boolean> O;
    private final Setting<Boolean> ci;
    private final Setting<Integer> eX;
    private final Setting<Integer> ov;
    private boolean hg;
    private int sK;
    private boolean gb;
    private boolean pR;
    private int lr;
    private int FM;
    private boolean Bp;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v43, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48, types: [boolean, int] */
    public AutoInvTotem() {
        super(StudentAddon_o.xS, "Auto-Inv-Totem", "Auto fill totem to offhand when open inventory.");
        this.xG = this.settings.getDefaultGroup();
        this.ow = this.xG.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay")).description("Delay in ticks before moving totem")).defaultValue(Integer.valueOf(3))).min(1).max(20).sliderMin(1).sliderMax(20).build());
        this.O = this.xG.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("move-from-hotbar")).description("Also move totems from hotbar slots")).defaultValue(Boolean.valueOf(1L))).build());
        this.ci = this.xG.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("open-inv")).description("Automatically open inventory when totem pops")).defaultValue(Boolean.valueOf(0L))).build());
        this.eX = this.xG.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("inv-open-delay")).description("Ticks to wait before opening inventory after totem pop")).defaultValue(Integer.valueOf(2))).min(1).max(10).sliderMin(1).sliderMax(10).visible(() -> {
            return ((Boolean) this.BlockUtil.get()).booleanValue();
        })).build());
        this.ov = this.xG.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("inv-close-delay")).description("Ticks to wait before closing inventory after opening")).defaultValue(Integer.valueOf(8))).min(5).max(20).sliderMin(5).sliderMax(20).visible(() -> {
            return ((Boolean) this.BlockUtil.get()).booleanValue();
        })).build());
        this.hg = 0;
        this.sK = 0;
        this.gb = 0;
        this.pR = 0;
        this.lr = 0;
        this.FM = 0;
        this.Bp = 0;
    }

    public void onActivate() {
        if (StudentAddon_o.Z()) {
            cJ();
        } else {
            toggle();
        }
    }

    public void onDeactivate() {
        cK();
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    private void cJ() {
        if (this.mc.player != null) {
            this.gb = cT();
            this.hg = 0;
            this.sK = 0;
            cK();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    private void cK() {
        this.pR = 0;
        this.lr = 0;
        this.FM = 0;
        this.Bp = 0;
    }

    @EventHandler
    private void cL(GameJoinedEvent event) {
        cJ();
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    @EventHandler
    private void cM(PacketEvent.Receive event) {
        EntityStatusS2CPacket class_2663Var = event.packet;
        if (class_2663Var instanceof EntityStatusS2CPacket) {
            EntityStatusS2CPacket a = class_2663Var;
            if (a.getStatus() == (35) && this.mc.player != null && a.getEntity(this.mc.world) == this.mc.player && ((Boolean) this.BlockUtil.get()).booleanValue() && this.mc.currentScreen == null) {
                this.pR = 1;
                this.lr = ((Integer) this.eX.get()).intValue();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void cN(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null) {
            return;
        }
        cO();
        boolean b = cT();
        if (this.gb && !b) {
            this.hg = 1;
            if (this.mc.currentScreen instanceof InventoryScreen) {
                this.sK = ((Integer) this.ow.get()).intValue();
            }
        }
        this.gb = b;
        if (b && this.hg) {
            this.hg = 0;
            this.sK = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v30, types: [boolean, int] */
    private void cO() {
        if (this.pR && this.lr > 0) {
            this.lr -= 1;
            if (this.lr == 0 && this.mc.currentScreen == null) {
                this.mc.setScreen(new InventoryScreen(this.mc.player));
                this.Bp = 1;
                this.FM = ((Integer) this.ov.get()).intValue();
                this.pR = 0;
            }
        }
        if (this.Bp && this.FM > 0) {
            this.FM -= 1;
            if (this.FM == 0 && (this.mc.currentScreen instanceof InventoryScreen)) {
                this.mc.setScreen((Screen) null);
                this.Bp = 0;
            }
        }
        if (this.Bp && !(this.mc.currentScreen instanceof InventoryScreen)) {
            this.Bp = 0;
            this.FM = 0;
        }
    }

    @EventHandler
    private void cP(OpenScreenEvent event) {
        if ((event.screen instanceof InventoryScreen) && this.hg && this.mc.player != null) {
            this.sK = ((Integer) this.ow.get()).intValue();
        }
    }

    @EventHandler
    private void cQ(TickEvent.Post event) {
        if (this.sK <= 0 || this.mc.player == null) {
            return;
        }
        this.sK -= 1;
        if (this.sK == 0) {
            cR();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void cR() {
        int c = cS();
        if (c == -1L) {
            return;
        }
        try {
            int a = c < 9? c + 36: c;
            ItemStack b = this.mc.player.getOffHandStack();
            if (b.isEmpty()) {
                this.mc.interactionManager.clickSlot(0, a, 40, SlotActionType.SWAP, this.mc.player);
            } else {
                this.mc.interactionManager.clickSlot(0, a, 0, SlotActionType.PICKUP, this.mc.player);
                this.mc.interactionManager.clickSlot(0, 45, 0, SlotActionType.PICKUP, this.mc.player);
                this.mc.interactionManager.clickSlot(0, a, 0, SlotActionType.PICKUP, this.mc.player);
            }
            this.hg = 0;
        } catch (Exception e) {
        }
    }

    private int cS() {
        for (int a = 9; a < 36; a++) {
            if (this.mc.player.getInventory().getStack(a).getItem() == Items.TOTEM_OF_UNDYING) {
                return a;
            }
        }
        if (((Boolean) this.AutoMinePlus.get()).booleanValue()) {
            for (int b = 0; b < 9L; b++) {
                if (this.mc.player.getInventory().getStack(b).getItem() == Items.TOTEM_OF_UNDYING) {
                    return b;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    private boolean cT() {
        if (this.mc.player == null) {
            return 0;
        }
        ItemStack a = this.mc.player.getOffHandStack();
        return (a.isEmpty() || a.getItem() != Items.TOTEM_OF_UNDYING) ? 0: 1;
    }
}
