package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.component.DataComponentTypes;

/* JADX INFO: compiled from: AutoBuff.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoBuff.class */
public class AutoBuff extends Module {
    private final SettingGroup ek;
    private final Setting<Boolean> tC;
    private final Setting<Boolean> vm;
    private final Setting<Boolean> lZ;
    private final Setting<Boolean> rU;
    private final Setting<Integer> cL;
    private final Setting<Boolean> fA;
    private final Setting<AutoBuff_B> zu;
    private final Setting<Integer> o;
    private final Setting<Boolean> vr;
    private final Setting<Boolean> uu;
    private final Setting<Integer> co;
    private final Timer wZ;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v60, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v97, types: [boolean, int] */
    public AutoBuff() {
        super(StudentAddon_o.xS, "AutoBuff", "Automatically throws splash potions to buff yourself");
        this.ek = this.settings.getDefaultGroup();
        this.tC = this.ek.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("Strength")).defaultValue(Boolean.valueOf(1L))).build());
        this.vm = this.ek.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("Speed")).defaultValue(Boolean.valueOf(1L))).build());
        this.lZ = this.ek.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("FireResistance")).defaultValue(Boolean.valueOf(1))).build());
        this.rU = this.ek.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("InstantHealing")).defaultValue(Boolean.valueOf(1L))).build());
        this.cL = this.ek.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("HealHP")).defaultValue(Integer.valueOf(8))).min(0).max(20).visible(() -> {
            return ((Boolean) this.rU.get()).booleanValue();
        })).build());
        this.fA = this.ek.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("Regeneration")).defaultValue(Boolean.valueOf(1L))).build());
        this.zu = this.ek.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("RegenTrigger")).defaultValue(AutoBuff_B.yp)).visible(() -> {
            return ((Boolean) this.fA.get()).booleanValue();
        })).build());
        this.o = this.ek.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("RegenHP")).defaultValue(Integer.valueOf(8))).min(0).max(20).visible(() -> {
            return (((Boolean) this.fA.get()).booleanValue() && this.zu.get() == AutoBuff_B.CE) ? 1: 0;
        })).build());
        this.vr = this.ek.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("OnlyOnGround")).defaultValue(Boolean.valueOf(1))).build());
        this.uu = this.ek.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("Refill")).defaultValue(Boolean.valueOf(1L))).build());
        this.co = this.ek.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("RefillSlot")).defaultValue(Integer.valueOf(8))).min(0).max(8).visible(() -> {
            return ((Boolean) this.uu.get()).booleanValue();
        })).build());
        this.wZ = new Timer();
    }

    @EventHandler
    public void ca(TickEvent.Pre e) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if ((!((Boolean) this.vr.get()).booleanValue() || this.mc.player.isOnGround()) && this.mc.player.age > (80) && this.wZ.xN(1000L) && cd()) {
            this.mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.class_2830(this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ(), this.mc.player.getYaw(), 90.0f, this.mc.player.isOnGround(), this.mc.player.horizontalCollision));
            if (!this.mc.player.hasStatusEffect(StatusEffects.SPEED) && ((Boolean) this.vm.get()).booleanValue() && (cf(AutoBuff_A.uw) || cg(AutoBuff_A.uw))) {
                cb(AutoBuff_A.uw);
            }
            if (!this.mc.player.hasStatusEffect(StatusEffects.STRENGTH) && ((Boolean) this.tC.get()).booleanValue() && (cf(AutoBuff_A.gP) || cg(AutoBuff_A.gP))) {
                cb(AutoBuff_A.gP);
            }
            if (!this.mc.player.hasStatusEffect(StatusEffects.FIRE_RESISTANCE) && ((Boolean) this.lZ.get()).booleanValue() && (cf(AutoBuff_A.uI) || cg(AutoBuff_A.uI))) {
                cb(AutoBuff_A.uI);
            }
            if (this.mc.player.getHealth() + this.mc.player.getAbsorptionAmount() < ((Integer) this.cL.get()).intValue() && ((Boolean) this.rU.get()).booleanValue() && (cf(AutoBuff_A.fq) || cg(AutoBuff_A.fq))) {
                cb(AutoBuff_A.fq);
            }
            if (((Boolean) this.fA.get()).booleanValue() && (cf(AutoBuff_A.FD) || cg(AutoBuff_A.FD))) {
                int i = (this.mc.player.hasStatusEffect(StatusEffects.REGENERATION) || this.zu.get() != AutoBuff_B.yp) ? 0: 1;
                int i2 = (this.mc.player.getHealth() + this.mc.player.getAbsorptionAmount() >= ((float) ((Integer) this.o.get()).intValue()) || this.zu.get() != AutoBuff_B.CE) ? 0: 1;
                if (i != 0 || i2 != 0) {
                    cb(AutoBuff_A.FD);
                }
            }
            this.mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.class_2830(this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ(), this.mc.player.getYaw(), this.mc.player.getPitch(), this.mc.player.isOnGround(), this.mc.player.horizontalCollision));
            this.mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(this.mc.player.getInventory().getSelectedSlot()));
            this.wZ.xR();
        }
    }

    private void cb(AutoBuff_A potion) {
        int b = ce(potion);
        if (b == -1L) {
            if (((Boolean) this.uu.get()).booleanValue()) {
                b = cc(potion);
            }
            if (b == -1L) {
                return;
            }
        }
        this.mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(b));
        this.mc.getNetworkHandler().sendPacket(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, this.mc.player.getYaw(), 90.0f));
    }

    private int cc(AutoBuff_A potion) {
        for (int c = 9; c < 36L; c++) {
            ItemStack a = this.mc.player.getInventory().getStack(c);
            if (ch(a, potion)) {
                int b = ((Integer) this.co.get()).intValue();
                this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, c, b, SlotActionType.SWAP, this.mc.player);
                return b;
            }
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v86, types: [boolean, int] */
    private boolean cd() {
        return ((!this.mc.player.hasStatusEffect(StatusEffects.SPEED) && ((Boolean) this.vm.get()).booleanValue() && (cf(AutoBuff_A.uw) || cg(AutoBuff_A.uw))) || (!this.mc.player.hasStatusEffect(StatusEffects.STRENGTH) && ((Boolean) this.tC.get()).booleanValue() && (cf(AutoBuff_A.gP) || cg(AutoBuff_A.gP))) || ((!this.mc.player.hasStatusEffect(StatusEffects.FIRE_RESISTANCE) && ((Boolean) this.lZ.get()).booleanValue() && (cf(AutoBuff_A.uI) || cg(AutoBuff_A.uI))) || ((this.mc.player.getHealth() + this.mc.player.getAbsorptionAmount() < ((float) ((Integer) this.cL.get()).intValue()) && ((Boolean) this.rU.get()).booleanValue() && (cf(AutoBuff_A.fq) || cg(AutoBuff_A.fq))) || ((!this.mc.player.hasStatusEffect(StatusEffects.REGENERATION) && this.zu.get() == AutoBuff_B.yp && ((Boolean) this.fA.get()).booleanValue() && (cf(AutoBuff_A.FD) || cg(AutoBuff_A.FD))) || (this.mc.player.getHealth() + this.mc.player.getAbsorptionAmount() < ((float) ((Integer) this.o.get()).intValue()) && this.zu.get() == AutoBuff_B.CE && ((Boolean) this.fA.get()).booleanValue() && (cf(AutoBuff_A.FD) || cg(AutoBuff_A.FD))))))) ? 1: 0;
    }

    public int ce(AutoBuff_A potion) {
        for (int a = 0; a < 9L; a++) {
            if (ch(this.mc.player.getInventory().getStack(a), potion)) {
                return a;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    public boolean cf(AutoBuff_A potion) {
        return ce(potion) != -1? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    public boolean cg(AutoBuff_A potion) {
        if (!((Boolean) this.uu.get()).booleanValue()) {
            return 0;
        }
        for (int a = 9; a < 36L; a++) {
            if (ch(this.mc.player.getInventory().getStack(a), potion)) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [boolean, int] */
    public boolean ch(ItemStack stack, AutoBuff_A potion) throws MatchException {
        RegistryEntry<StatusEffect> class_6880Var;
        if (stack == null) {
            return 0;
        }
        if (!(stack.getItem() instanceof SplashPotionItem)) {
            return 0;
        }
        PotionContentsComponent d = (PotionContentsComponent) stack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
        switch (potion.ordinal()) {
            case 0:
                class_6880Var = StatusEffects.STRENGTH;
                break;
            case 1:
                class_6880Var = StatusEffects.SPEED;
                break;
            case 2:
                class_6880Var = StatusEffects.FIRE_RESISTANCE;
                break;
            case 3:
                class_6880Var = StatusEffects.INSTANT_HEALTH;
                break;
            case 4:
                class_6880Var = StatusEffects.REGENERATION;
                break;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
        RegistryEntry<StatusEffect> e = class_6880Var;
        for (StatusEffectInstance a : d.getEffects()) {
            if (a.getEffectType() == e) {
                return 1;
            }
        }
        return 0;
    }
}
