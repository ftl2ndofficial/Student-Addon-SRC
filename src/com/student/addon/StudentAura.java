package com.student.addon;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.entity.SortPriority;
import meteordevelopment.meteorclient.utils.entity.TargetUtils;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.math.MathHelper;

/* JADX INFO: compiled from: StudentAura.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:StudentAura.class */
public class StudentAura extends Module {
    private final SettingGroup oA;
    private final SettingGroup wN;
    private final SettingGroup tp;
    private final Setting<Double> ur;
    private final Setting<Double> rp;
    private final Setting<Set<EntityType<?>>> sH;
    private final Setting<SortPriority> Fa;
    private final Setting<Boolean> Ad;
    private final Setting<Boolean> dZ;
    private final Setting<Boolean> kV;
    private final Setting<StudentAura_bO> ib;
    private final Setting<Double> cp;
    private final Setting<Boolean> oR;
    private final Setting<Boolean> EN;
    private final Setting<Boolean> pf;
    private final Setting<Double> de;
    private final Setting<Boolean> sD;
    private final Setting<Boolean> sd;
    private final Setting<Boolean> vM;
    private final Setting<Boolean> bY;
    private final List<Entity> yG;
    private float De;
    private float Fn;
    private Entity bQ;
    private int Dj;
    private int ra;
    private static final int jG = 1;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v141, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v151, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v161, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v50, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v69, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v96, types: [boolean, int] */
    public StudentAura() {
        super(StudentAddon_o.xS, "Student-Aura", "Better Kill Aura.");
        this.oA = this.settings.getDefaultGroup();
        this.wN = this.settings.createGroup("Crit");
        this.tp = this.settings.createGroup("Bypass");
        this.ur = this.oA.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("range")).description("Attack range.")).defaultValue(3.1d).min(1.0d).sliderMax(10.0d).build());
        this.rp = this.oA.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("wall-range")).description("Through-wall range.")).defaultValue(0.0d).min(0.0d).sliderMax(10.0d).build());
        SettingGroup settingGroup = this.oA;
        EntityTypeListSetting.Builder builder = (EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) new EntityTypeListSetting.Builder().name("targets")).description("Entities to attack.");
        EntityType[] class_1299VarArr = new EntityType[1];
        class_1299VarArr[0] = EntityType.PLAYER;
        this.sH = settingGroup.add(builder.defaultValue(class_1299VarArr).build());
        this.Fa = this.oA.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("priority")).defaultValue(SortPriority.ClosestAngle)).build());
        this.Ad = this.oA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("only-weapon")).description("Only attack with sword/axe in hand.")).defaultValue(Boolean.valueOf(0L))).build());
        this.dZ = this.oA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("pause-on-use")).description("Pause while using item.")).defaultValue(Boolean.valueOf(0))).build());
        this.kV = this.oA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("lock-target")).description("Giữ nguyên target cho đến khi chết hoặc ra ngoài range.")).defaultValue(Boolean.valueOf(1L))).build());
        this.ib = this.oA.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("rotate")).description("Khi nào rotate về phía target.")).defaultValue(StudentAura_bO.lu)).build());
        this.cp = this.oA.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("rotate-fov")).description("Góc tầm nhìn tối đa (độ) để rotate.")).defaultValue(180.0d).min(1.0d).max(180.0d).sliderMax(180.0d).visible(() -> {
            return this.ib.get() != StudentAura_bO.yu ? 1: 0;
        })).build());
        this.oR = this.oA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate-client")).description("Xoay camera phía client (nhìn thấy được).")).defaultValue(Boolean.valueOf(1L))).visible(() -> {
            return this.ib.get() != StudentAura_bO.yu ? 1: 0;
        })).build());
        this.EN = this.oA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("ignore-creative")).description("Ignore creative mode players.")).defaultValue(Boolean.valueOf(1))).build());
        this.pf = this.wN.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("smart-crit")).description("Only attack when can deal critical hit.")).defaultValue(Boolean.valueOf(1))).build());
        this.de = this.wN.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("attack-cooldown")).defaultValue(0.9d).min(0.5d).sliderMax(1.0d).build());
        this.sD = this.wN.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-jump")).description("Auto jump to get critical hits.")).defaultValue(Boolean.valueOf(1))).build());
        this.sd = this.tp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("drop-sprint")).description("Stop sprinting before hit to get crits.")).defaultValue(Boolean.valueOf(1L))).build());
        this.vM = this.tp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("return-sprint")).description("Re-enable sprint after hit.")).defaultValue(Boolean.valueOf(1L))).build());
        this.bY = this.tp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("shield-breaker")).description("Silent swap to axe to break shields.")).defaultValue(Boolean.valueOf(1L))).build());
        this.yG = new ArrayList();
        this.bQ = null;
        this.Dj = 0;
        this.ra = 0;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.De = this.mc.player.getYaw();
        this.Fn = this.mc.player.getPitch();
        this.Dj = 0;
        this.ra = 0;
    }

    public void onDeactivate() {
        this.yG.clear();
        this.bQ = null;
    }

    @EventHandler
    private void tN(TickEvent.Pre event) {
        if (this.ib.get() == StudentAura_bO.lu && this.mc.player.isAlive()) {
            if (this.bQ == null) {
                this.yG.clear();
                TargetUtils.getList(this.yG, this::tS, (SortPriority) this.Fa.get(), 10);
                if (this.yG.isEmpty()) {
                    return;
                } else {
                    this.bQ = (Entity) this.yG.getFirst();
                }
            }
            tP(this.bQ);
            if (((Boolean) this.oR.get()).booleanValue()) {
                this.mc.player.setYaw(this.De);
                this.mc.player.setPitch(this.Fn);
            }
            Rotations.rotate(this.De, this.Fn);
        }
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [boolean, int] */
    @EventHandler
    private void tO(TickEvent.Pre event) {
        if (this.mc.player.isAlive()) {
            if (((Boolean) this.dZ.get()).booleanValue() && this.mc.player.isUsingItem()) {
                return;
            }
            if (!((Boolean) this.Ad.get()).booleanValue() || tT()) {
                if (this.Dj > 0) {
                    this.Dj -= 1;
                    return;
                }
                this.yG.clear();
                TargetUtils.getList(this.yG, this::tS, (SortPriority) this.Fa.get(), 10);
                if (this.yG.isEmpty()) {
                    this.bQ = null;
                    this.ra = 0;
                    return;
                }
                if (this.bQ == null || !this.yG.contains(this.bQ) || !((Boolean) this.kV.get()).booleanValue()) {
                    this.bQ = (Entity) this.yG.getFirst();
                }
                Entity b = this.bQ;
                tP(b);
                if (this.ra > 0) {
                    this.ra -= 1;
                    return;
                }
                if (tQ(b)) {
                    this.ra = 1;
                    switch (((StudentAura_bO) this.ib.get()).ordinal()) {
                        case 0:
                            tR(b);
                            this.Dj = 11;
                            break;
                        case jG /* 1 */:
                            if (((Boolean) this.oR.get()).booleanValue()) {
                                this.mc.player.setYaw(this.De);
                                this.mc.player.setPitch(this.Fn);
                            }
                            Rotations.rotate(this.De, this.Fn, 50, 0, () -> {
                                tR(b);
                                this.Dj = 7;
                            });
                            break;
                        case 2:
                            tR(b);
                            this.Dj = 11;
                            break;
                    }
                }
            }
        }
    }

    private void tP(Entity target) {
        Vec3d b = target.getEntityPos().add(0.0d, ((double) target.getEyeHeight(target.getPose())) * 0.9d, 0.0d);
        float c = (float) (Math.toDegrees(Math.atan2(b.z - this.mc.player.getZ(), b.x - this.mc.player.getX())) - 90.0d);
        double d = Math.sqrt(Math.pow(b.x - this.mc.player.getX(), 2.0d) + Math.pow(b.z - this.mc.player.getZ(), 2.0d));
        float e = (float) (-Math.toDegrees(Math.atan2(b.y - (this.mc.player.getY() + ((double) this.mc.player.getEyeHeight(this.mc.player.getPose()))), d)));
        this.De = c;
        this.Fn = MathHelper.clamp(e, -90.0f, 90.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [boolean, int] */
    private boolean tQ(Entity target) {
        if (!((Boolean) this.pf.get()).booleanValue()) {
            return 1;
        }
        if (this.mc.player.getAttackCooldownProgress(0.5f) < ((Double) this.de.get()).floatValue()) {
            return 0;
        }
        if (!this.mc.player.isOnGround()) {
            return this.mc.player.getVelocity().y < 0.0d ? 1: 0;
        }
        if (((Boolean) this.sD.get()).booleanValue()) {
            this.mc.player.jump();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void tR(Entity target) {
        int b;
        if (((Boolean) this.TreeFarm_bY.get()).booleanValue() && (target instanceof PlayerEntity)) {
            PlayerEntity c = (PlayerEntity) target;
            if (c.isBlocking() && (b = tU()) != -1) {
                int a = this.mc.player.getInventory().getSelectedSlot();
                this.mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(b));
                this.mc.interactionManager.attackEntity(this.mc.player, target);
                this.mc.player.swingHand(Hand.MAIN_HAND);
                this.mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(a));
                return;
            }
        }
        boolean e = this.mc.player.isSprinting();
        if (e && ((Boolean) this.sd.get()).booleanValue()) {
            this.mc.player.setSprinting(0);
            this.mc.getNetworkHandler().sendPacket(new ClientCommandC2SPacket(this.mc.player, ClientCommandC2SPacket.class_2849.STOP_SPRINTING));
        }
        this.mc.interactionManager.attackEntity(this.mc.player, target);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        if (e && ((Boolean) this.sd.get()).booleanValue() && ((Boolean) this.vM.get()).booleanValue()) {
            this.mc.player.setSprinting(1);
            this.mc.getNetworkHandler().sendPacket(new ClientCommandC2SPacket(this.mc.player, ClientCommandC2SPacket.class_2849.START_SPRINTING));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v62, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v68, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v73, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v87, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v94, types: [boolean, int] */
    private boolean tS(Entity entity) {
        if (entity.equals(this.mc.player)) {
            return 0;
        }
        if (entity instanceof ArmorStandEntity) {
            return 0;
        }
        if (!(entity instanceof LivingEntity)) {
            return 0;
        }
        LivingEntity d = (LivingEntity) entity;
        if (d.isDead() || !entity.isAlive()) {
            return 0;
        }
        if (!((Set) this.sH.get()).contains(entity.getType())) {
            return 0;
        }
        Box e = entity.getBoundingBox();
        boolean f = PlayerUtils.isWithin(MathHelper.clamp(this.mc.player.getX(), e.minX, e.maxX), MathHelper.clamp(this.mc.player.getY(), e.minY, e.maxY), MathHelper.clamp(this.mc.player.getZ(), e.minZ, e.maxZ), ((Double) this.ur.get()).doubleValue());
        int i = (((Double) this.rp.get()).doubleValue() <= 0.0d || !PlayerUtils.isWithin(entity, ((Double) this.rp.get()).doubleValue())) ? 0: 1;
        if (!f && i == 0) {
            return 0;
        }
        if (!PlayerUtils.canSeeEntity(entity) && i == 0) {
            return 0;
        }
        if (entity instanceof PlayerEntity) {
            PlayerEntity b = (PlayerEntity) entity;
            if (((Boolean) this.EN.get()).booleanValue() && b.isCreative()) {
                return 0;
            }
            if (!Friends.get().shouldAttack(b)) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    private boolean tT() {
        ItemStack a = this.mc.player.getMainHandStack();
        return (a.isIn(ItemTags.SWORDS) || (a.getItem() instanceof AxeItem)) ? 1: 0;
    }

    private int tU() {
        for (int a = 0; a < 9; a += jG) {
            if (this.mc.player.getInventory().getStack(a).getItem() instanceof AxeItem) {
                return a;
            }
        }
        return -1;
    }

    public String getInfoString() {
        if (this.bQ == null) {
            return null;
        }
        return this.StudentFreeCam.getName().getString();
    }
}
