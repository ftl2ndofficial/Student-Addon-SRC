package com.student.addon;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;

/* JADX INFO: compiled from: MaceElytraMacro.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:MaceElytraMacro.class */
public class MaceElytraMacro extends Module {
    private final SettingGroup jU;
    private final SettingGroup yY;
    private final Setting<Double> pn;
    private final Setting<Integer> EI;
    private final Setting<List<Item>> jj;
    private final Setting<Set<EntityType<?>>> hJ;
    private final Setting<Boolean> Fz;
    private final Setting<Boolean> Fd;
    private int Ek;
    private int Gh;
    private Entity Fp;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v58, types: [boolean, int] */
    public MaceElytraMacro() {
        super(StudentAddon_o.xS, "Mace-Elytra-Macro", "Support pvp mace with elytra");
        this.jU = this.settings.getDefaultGroup();
        this.yY = this.settings.createGroup("Rotation");
        this.pn = this.jU.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("range")).description("Range to detect entities.")).defaultValue(4.0d).min(1.0d).sliderMax(10.0d).build());
        this.EI = this.jU.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("re-equip-delay")).description("Ticks to wait before re-equipping elytra after attack.")).defaultValue(Integer.valueOf(5))).min(0).sliderMax(40).build());
        SettingGroup settingGroup = this.jU;
        ItemListSetting.Builder builder = (ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("attack-items")).description("Items to use for attacking (uses first match found in hotbar).");
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.MACE;
        this.jj = settingGroup.add(builder.defaultValue(class_1792VarArr).build());
        SettingGroup settingGroup2 = this.jU;
        EntityTypeListSetting.Builder builder2 = (EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) new EntityTypeListSetting.Builder().name("entities")).description("Entities to target.");
        EntityType[] class_1299VarArr = new EntityType[1];
        class_1299VarArr[0] = EntityType.PLAYER;
        this.hJ = settingGroup2.add(builder2.defaultValue(class_1299VarArr).build());
        this.Fz = this.yY.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate toward target before attacking.")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup3 = this.yY;
        BoolSetting.Builder builder3 = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotate")).description("Send rotation packet only, no visual change.")).defaultValue(Boolean.valueOf(0));
        Setting<Boolean> setting = this.Fz;
        Objects.requireNonNull(setting);
        this.Fd = settingGroup3.add(((BoolSetting.Builder) builder3.visible(setting::get)).build());
        this.Ek = 0;
        this.Gh = 0;
        this.Fp = null;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.Ek = 0;
        this.Gh = 0;
        this.Fp = null;
    }

    public void onDeactivate() {
        this.Ek = 0;
        this.Gh = 0;
        this.Fp = null;
    }

    @EventHandler
    private void nQ(TickEvent.Pre event) {
        Entity a;
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        if (this.mc.player == null || this.mc.world == null || this.mc.interactionManager == null) {
            return;
        }
        if (this.Fp != null && !this.Fp.isRemoved() && this.Ek < 2) {
            nS(this.Fp);
        }
        if (this.Gh > 0) {
            this.Gh -= 1;
            return;
        }
        switch (this.Ek) {
            case 0:
                if (this.mc.player.isGliding() && (a = nR()) != null) {
                    this.Fp = a;
                    int b = nU();
                    if (b != -1L) {
                        PlayerScreenHandler c = this.mc.player.playerScreenHandler;
                        this.mc.interactionManager.clickSlot(c.syncId, b, 0, SlotActionType.PICKUP, this.mc.player);
                        this.mc.interactionManager.clickSlot(c.syncId, 6, 0, SlotActionType.PICKUP, this.mc.player);
                        this.mc.interactionManager.clickSlot(c.syncId, b, 0, SlotActionType.PICKUP, this.mc.player);
                        this.Ek = 1;
                        this.Gh = 2;
                        break;
                    }
                }
                break;
            case 1:
                int d = nT();
                if (d != -1) {
                    this.mc.player.getInventory().setSelectedSlot(d);
                }
                if (this.Fp != null && !this.Fp.isRemoved()) {
                    this.mc.interactionManager.attackEntity(this.mc.player, this.Fp);
                    this.mc.player.swingHand(Hand.MAIN_HAND);
                }
                this.Ek = 2;
                this.Gh = ((Integer) this.EI.get()).intValue();
                break;
            case 2:
                int f = nV();
                if (f != -1) {
                    PlayerScreenHandler e = this.mc.player.playerScreenHandler;
                    this.mc.interactionManager.clickSlot(e.syncId, f, 0, SlotActionType.PICKUP, this.mc.player);
                    this.mc.interactionManager.clickSlot(e.syncId, 6, 0, SlotActionType.PICKUP, this.mc.player);
                    this.mc.interactionManager.clickSlot(e.syncId, f, 0, SlotActionType.PICKUP, this.mc.player);
                }
                this.Fp = null;
                this.Ek = 0;
                break;
        }
    }

    private Entity nR() {
        double d = ((Double) this.pn.get()).doubleValue();
        LivingEntity class_1309Var = null;
        double f = Double.MAX_VALUE;
        for (LivingEntity class_1309Var2 : this.mc.world.getEntities()) {
            if (class_1309Var2 != this.mc.player && (class_1309Var2 instanceof LivingEntity)) {
                LivingEntity a = class_1309Var2;
                if (!a.isDead() && ((Set) this.hJ.get()).contains(class_1309Var2.getType())) {
                    double b = this.mc.player.distanceTo(class_1309Var2);
                    if (b <= d && b < f) {
                        f = b;
                        class_1309Var = class_1309Var2;
                    }
                }
            }
        }
        return class_1309Var;
    }

    private void nS(Entity target) {
        if (((Boolean) this.Fz.get()).booleanValue()) {
            Vec3d b = target.getBoundingBox().getCenter();
            float c = (float) Rotations.getYaw(b);
            float d = (float) Rotations.getPitch(b);
            if (!((Boolean) this.Fd.get()).booleanValue()) {
                this.mc.player.setYaw(c);
                this.mc.player.setPitch(d);
                Rotations.rotate(c, d, 0, (Runnable) null);
                return;
            }
            Rotations.rotate(c, d, 0, (Runnable) null);
        }
    }

    private int nT() {
        for (Item b : (List) this.jj.get()) {
            for (int a = 0; a < 9L; a++) {
                if (this.mc.player.getInventory().getStack(a).getItem() == b) {
                    return a;
                }
            }
        }
        return -1;
    }

    private int nU() {
        for (int b = 0; b < 9L; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (nW(a.getItem())) {
                return b + 36;
            }
        }
        for (int d = 9; d < 36L; d++) {
            ItemStack c = this.mc.player.getInventory().getStack(d);
            if (nW(c.getItem())) {
                return d;
            }
        }
        return -1;
    }

    private int nV() {
        for (int b = 0; b < 9L; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.getItem() == Items.ELYTRA) {
                return b + 36;
            }
        }
        for (int d = 9; d < 36L; d++) {
            ItemStack c = this.mc.player.getInventory().getStack(d);
            if (c.getItem() == Items.ELYTRA) {
                return d;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean nW(Item item) {
        return (item == Items.NETHERITE_CHESTPLATE || item == Items.DIAMOND_CHESTPLATE || item == Items.IRON_CHESTPLATE || item == Items.GOLDEN_CHESTPLATE || item == Items.CHAINMAIL_CHESTPLATE || item == Items.LEATHER_CHESTPLATE) ? 1: 0;
    }
}
