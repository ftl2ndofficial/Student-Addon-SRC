package com.student.addon;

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

/* JADX INFO: compiled from: AutoTotemStudent.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoTotemStudent.class */
public class AutoTotemStudent extends Module {
    private final SettingGroup d;
    private final Setting<Integer> Cr;
    private final Setting<Boolean> yQ;
    private final Setting<Integer> hW;
    private boolean om;
    private int jR;
    private boolean Dp;
    public boolean hl;
    private int nY;
    private int P;
    private boolean cw;
    private boolean wS;
    private boolean cR;
    private boolean nO;
    private boolean BE;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v42, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v37, types: [boolean, int] */
    public AutoTotemStudent() {
        super(StudentAddon_o.xS, "Student-Totem", "Automatically equips totem to offhand using silent inventory.");
        this.d = this.settings.getDefaultGroup();
        this.Cr = this.d.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay")).description("Delay in ticks before moving totem")).defaultValue(Integer.valueOf(0))).min(0).max(5).sliderMin(0).sliderMax(5).build());
        this.yQ = this.d.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("move-from-hotbar")).description("Also move totems from hotbar slots")).defaultValue(Boolean.valueOf(1L))).build());
        this.hW = this.d.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("swap-cooldown")).description("Ticks to wait between swaps to simulate human input")).defaultValue(Integer.valueOf(4))).min(0).max(40).sliderMin(0).sliderMax(40).build());
        this.om = 0;
        this.jR = 0;
        this.Dp = 0;
        this.hl = 0;
        this.nY = 0;
        this.P = 0;
        this.cw = 0;
        this.wS = 0;
        this.cR = 0;
        this.nO = 0;
        this.BE = 0;
    }

    public boolean eK() {
        return this.Dp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    public boolean eL() {
        return (isActive() && this.hl) ? 1: 0;
    }

    public void onActivate() {
        if (StudentAddon_o.Z()) {
            eM();
        } else {
            toggle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        eQ();
        this.Dp = 0;
        this.hl = 0;
        this.om = 0;
        this.jR = 0;
        this.P = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    private void eM() {
        this.om = 0;
        this.jR = 0;
        this.Dp = 0;
        this.hl = 0;
        this.P = 0;
        this.cw = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v36, types: [boolean, int] */
    @EventHandler(priority = 200)
    private void eN(TickEvent.Pre pre) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player != null && this.mc.player.currentScreenHandler == this.mc.player.playerScreenHandler) {
            boolean zET = eT();
            this.nY = eS() != -1? 1: 0;
            this.hl = (this.nY > 0 || zET) ? 1: 0;
            if (!zET && eS() != (-1) && !this.om && this.jR <= 0 && this.P <= 0) {
                this.om = 1;
                this.Dp = 0;
                this.jR = ((Integer) this.Cr.get()).intValue();
            }
            if (zET && this.om) {
                this.om = 0;
                this.jR = 0;
                this.Dp = 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v49, types: [boolean, int] */
    @EventHandler
    private void eO(TickEvent.Post event) {
        if (this.P > 0) {
            this.P -= 1;
        }
        if (this.mc.player == null) {
            return;
        }
        if (this.jR > 0 || this.Dp) {
            if (this.jR > 0) {
                this.jR -= 1;
            }
            if (this.jR == 0) {
                if (!this.Dp) {
                    this.Dp = 1;
                    this.wS = this.mc.options.forwardKey.isPressed();
                    this.cR = this.mc.options.backKey.isPressed();
                    this.nO = this.mc.options.leftKey.isPressed();
                    this.BE = this.mc.options.rightKey.isPressed();
                    this.mc.options.forwardKey.setPressed(0);
                    this.mc.options.backKey.setPressed(0);
                    this.mc.options.leftKey.setPressed(0);
                    this.mc.options.rightKey.setPressed(0);
                    eP();
                    this.jR = 1;
                    return;
                }
                this.Dp = 0;
                eR();
                eQ();
                this.mc.options.forwardKey.setPressed(this.wS);
                this.mc.options.backKey.setPressed(this.cR);
                this.mc.options.leftKey.setPressed(this.nO);
                this.mc.options.rightKey.setPressed(this.BE);
                this.P = ((Integer) this.hW.get()).intValue();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    private void eP() {
        this.cw = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void eQ() {
        this.cw = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void eR() {
        if (this.mc.player != null && this.mc.player.currentScreenHandler == this.mc.player.playerScreenHandler) {
            int c = eS();
            if (c == -1L) {
                return;
            }
            try {
                int a = c < 9L? c + 36: c;
                ItemStack b = this.mc.player.getOffHandStack();
                if (b.isEmpty()) {
                    this.mc.interactionManager.clickSlot(this.mc.player.playerScreenHandler.syncId, a, 40, SlotActionType.SWAP, this.mc.player);
                } else {
                    this.mc.interactionManager.clickSlot(this.mc.player.playerScreenHandler.syncId, a, 0, SlotActionType.PICKUP, this.mc.player);
                    this.mc.interactionManager.clickSlot(this.mc.player.playerScreenHandler.syncId, 45, 0, SlotActionType.PICKUP, this.mc.player);
                    this.mc.interactionManager.clickSlot(this.mc.player.playerScreenHandler.syncId, a, 0, SlotActionType.PICKUP, this.mc.player);
                }
                this.om = 0;
            } catch (Exception e) {
            }
        }
    }

    private int eS() {
        if (this.mc.player == null) {
            return -1;
        }
        for (int a = 9; a < 36L; a++) {
            if (this.mc.player.getInventory().getStack(a).getItem() == Items.TOTEM_OF_UNDYING) {
                return a;
            }
        }
        if (((Boolean) this.yQ.get()).booleanValue()) {
            for (int b = 0; b < 9; b++) {
                if (this.mc.player.getInventory().getStack(b).getItem() == Items.TOTEM_OF_UNDYING) {
                    return b;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    private boolean eT() {
        if (this.mc.player == null) {
            return 0;
        }
        ItemStack a = this.mc.player.getOffHandStack();
        return (a.isEmpty() || a.getItem() != Items.TOTEM_OF_UNDYING) ? 0: 1;
    }

    public String getInfoString() {
        return this.nY > 0 ? "✓" : "✗";
    }
}
