package com.student.addon;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;

/* JADX INFO: renamed from: av, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrystalLegit.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:av.class */
public class CrystalLegit extends Module {
    private final SettingGroup dy;
    private final Setting<Keybind> iz;
    private final Setting<Double> ES;
    private final Setting<Double> fg;
    private final Setting<Boolean> gy;
    private final Setting<Boolean> pX;
    public final Setting<Boolean> bi;
    private final Setting<Double> Br;
    private final Setting<Boolean> jc;
    private int uZ;
    private int mH;
    private final Set<PlayerEntity> kx;
    private boolean ns;
    private long jE;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v77, types: [boolean, int] */
    public CrystalLegit() {
        super(StudentAddon_o.xS, "CrystalLegit", "Legit crystal place & break.");
        this.dy = this.settings.getDefaultGroup();
        this.iz = this.dy.add(((KeybindSetting.Builder) ((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("activate-key")).description("Hold to activate.")).defaultValue(Keybind.fromButton(1))).build());
        this.ES = this.dy.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("place-delay")).defaultValue(0.0d).min(0.0d).max(20.0d).sliderMax(20.0d).build());
        this.fg = this.dy.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("break-delay")).defaultValue(0.0d).min(0.0d).max(20.0d).sliderMax(20.0d).build());
        this.gy = this.dy.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("stop-on-kill")).description("Pauses the module when a nearby player dies, then resumes after 5 seconds.")).defaultValue(Boolean.valueOf(1))).build());
        this.pX = this.dy.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("place-obsidian-if-missing")).description("Tự động đặt obsidian nếu block nhìn vào không phải obsidian hoặc bedrock.")).defaultValue(Boolean.valueOf(1L))).build());
        this.bi = this.dy.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Xoay nhìn về rìa trên block trước khi đặt crystal.")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup = this.dy;
        DoubleSetting.Builder builderSliderMax = ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("rotate-fov")).description("Góc tầm nhìn tối đa (độ) để rotate.")).defaultValue(90.0d).min(1.0d).max(180.0d).sliderMax(180.0d);
        Setting<Boolean> setting = this.bi;
        Objects.requireNonNull(setting);
        this.Br = settingGroup.add(((DoubleSetting.Builder) builderSliderMax.visible(setting::get)).build());
        SettingGroup settingGroup2 = this.dy;
        BoolSetting.Builder builder = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotate")).description("Chỉ gửi packet rotation, không thay đổi góc nhìn thực của player.")).defaultValue(Boolean.valueOf(0L));
        Setting<Boolean> setting2 = this.bi;
        Objects.requireNonNull(setting2);
        this.jc = settingGroup2.add(((BoolSetting.Builder) builder.visible(setting2::get)).build());
        this.kx = new HashSet();
        this.ns = 0;
        this.jE = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.uZ = 0;
        this.mH = 0;
        this.kx.clear();
        this.ns = 0;
        this.jE = 0L;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    public void onDeactivate() {
        this.uZ = 0;
        this.mH = 0;
        this.kx.clear();
        this.ns = 0;
        this.jE = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [boolean, int] */
    @EventHandler
    private void jK(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.currentScreen != null) {
            return;
        }
        jL();
        if (this.ns && System.currentTimeMillis() >= this.jE) {
            this.ns = 0;
            this.mc.player.sendMessage(Text.literal("§7[§bCrystalLegit§7] §aResumed after stop-on-kill"), 0);
        }
        if (!this.ns && jM() && this.mc.player.getMainHandStack().isOf(Items.END_CRYSTAL)) {
            if (((Boolean) this.gy.get()).booleanValue() && jT()) {
                this.ns = 1;
                this.jE = System.currentTimeMillis() + 5000L;
                this.mc.player.sendMessage(Text.literal("§7[§bCrystalLegit§7] §cPaused due to player death (resuming in 5s)"), 0);
                return;
            }
            jO();
        }
    }

    private void jL() {
        if (this.uZ > 0) {
            this.uZ -= 1;
        }
        if (this.mH > 0) {
            this.mH -= 1;
        }
    }

    private boolean jM() {
        return ((Keybind) this.iz.get()).isPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [boolean, int] */
    private boolean jN(BlockPos pos) {
        if (!((Boolean) this.bi.get()).booleanValue()) {
            return 1;
        }
        Vec3d b = new Vec3d(((double) pos.getX()) + 0.5d, ((double) pos.getY()) + 1.0d, ((double) pos.getZ()) + 0.5d);
        double c = Rotations.getYaw(b);
        double d = this.mc.player.getYaw();
        double e = Math.abs(MathHelper.wrapDegrees((float) (c - d)));
        if (e > ((Double) this.Br.get()).doubleValue()) {
            return 0;
        }
        float f = (float) c;
        float g = (float) Rotations.getPitch(b);
        if (((Boolean) this.jc.get()).booleanValue()) {
            Rotations.rotate(f, g, 0, (Runnable) null);
        } else {
            this.mc.player.setYaw(f);
            this.mc.player.setPitch(g);
            Rotations.rotate(f, g, 0, (Runnable) null);
        }
        return 1;
    }

    private void jO() {
        HitResult c = this.mc.crosshairTarget;
        if (c instanceof BlockHitResult) {
            BlockHitResult a = (BlockHitResult) c;
            jP(a);
            jQ(a.getBlockPos());
        } else if (c instanceof EntityHitResult) {
            EntityHitResult b = (EntityHitResult) c;
            jR(b);
        }
    }

    private void jP(BlockHitResult hit) {
        if (this.uZ <= 0 && jN(hit.getBlockPos())) {
            BlockPos d = hit.getBlockPos();
            if (((BlockUtil.xo(d, Blocks.OBSIDIAN) || BlockUtil.xo(d, Blocks.BEDROCK)) ? 1: 0) == 0) {
                if (((Boolean) this.pX.get()).booleanValue()) {
                    int a = jU();
                    int b = jV();
                    if (a == (-1) || b == -1L) {
                        return;
                    }
                    this.mc.player.getInventory().setSelectedSlot(a);
                    this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(a));
                    this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, hit);
                    this.mc.player.swingHand(Hand.MAIN_HAND);
                    this.uZ = ((Double) this.ES.get()).intValue();
                    this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(b));
                    this.mc.player.getInventory().setSelectedSlot(b);
                    return;
                }
                return;
            }
            if (jS(d)) {
                this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, hit);
                this.mc.player.swingHand(Hand.MAIN_HAND);
                this.uZ = ((Double) this.ES.get()).intValue();
            }
        }
    }

    private void jQ(BlockPos blockPos) {
        if (this.mH > 0) {
            return;
        }
        BlockPos c = blockPos.up();
        Box d = new Box(c);
        for (Entity a : this.mc.world.getOtherEntities((Entity) null, d)) {
            if (a instanceof EndCrystalEntity) {
                this.mc.interactionManager.attackEntity(this.mc.player, a);
                this.mc.player.swingHand(Hand.MAIN_HAND);
                this.mH = ((Double) this.fg.get()).intValue();
                return;
            }
        }
    }

    private void jR(EntityHitResult hit) {
        if (this.mH > 0) {
            return;
        }
        Entity b = hit.getEntity();
        if ((b instanceof EndCrystalEntity) || (b instanceof SlimeEntity)) {
            this.mc.interactionManager.attackEntity(this.mc.player, b);
            this.mc.player.swingHand(Hand.MAIN_HAND);
            this.mH = ((Double) this.fg.get()).intValue();
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    private boolean jS(BlockPos pos) {
        BlockPos b = pos.up();
        return !this.mc.world.isAir(b) ? 0: this.mc.world.getOtherEntities((Entity) null, new Box(b.getX(), b.getY(), b.getZ(), b.getX() + 1L, b.getY() + 2L, b.getZ() + 1)).isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v38, types: [boolean, int] */
    private boolean jT() {
        if (this.mc.world == null) {
            return 0;
        }
        for (PlayerEntity a : this.mc.world.getPlayers()) {
            if (a != this.mc.player && (a.isDead() || a.getHealth() <= 0.0f)) {
                if (!this.kx.contains(a)) {
                    this.kx.add(a);
                    return 1;
                }
            }
        }
        this.kx.removeIf(p -> {
            return (p.isDead() || p.getHealth() <= 0.0f) ? 0: 1;
        });
        return 0;
    }

    private int jU() {
        for (int b = 0; b < 9L; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.isOf(Items.OBSIDIAN)) {
                return b;
            }
        }
        return -1;
    }

    private int jV() {
        for (int b = 0; b < 9L; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.isOf(Items.END_CRYSTAL)) {
                return b;
            }
        }
        return -1;
    }
}
