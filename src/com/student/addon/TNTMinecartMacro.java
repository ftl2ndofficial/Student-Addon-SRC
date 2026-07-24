package com.student.addon;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;

/* JADX INFO: compiled from: TNTMinecartMacro.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TNTMinecartMacro.class */
public class TNTMinecartMacro extends Module {
    private final SettingGroup An;
    private final SettingGroup zc;
    private final Setting<Double> ix;
    private final Setting<Boolean> dI;
    private final Setting<Boolean> eo;
    private final Setting<Boolean> xA;
    private final Setting<List<Item>> ax;
    private boolean tH;
    private int EC;
    private BlockPos gn;
    private boolean fr;
    private BlockPos ea;
    private int wx;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v39, types: [boolean, int] */
    public TNTMinecartMacro() {
        super(StudentAddon_o.xS, "tnt-minecart-macro", "Auto places rail and TNT minecart where arrow will land");
        this.An = this.settings.getDefaultGroup();
        this.zc = this.settings.createGroup("Shield Block");
        this.ix = this.An.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("range")).defaultValue(10.0d).min(1.0d).sliderMax(30.0d).build());
        this.dI = this.An.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup = this.An;
        BoolSetting.Builder builder = (BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotate")).defaultValue(Boolean.valueOf(0));
        Setting<Boolean> setting = this.dI;
        Objects.requireNonNull(setting);
        this.eo = settingGroup.add(((BoolSetting.Builder) builder.visible(setting::get)).build());
        this.xA = this.zc.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("place-shield")).description("Place shield block between player and target before placing rail/TNT.")).defaultValue(Boolean.valueOf(0L))).build());
        SettingGroup settingGroup2 = this.zc;
        ItemListSetting.Builder builder2 = (ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("shield-blocks")).description("Blocks to use as shield. Picks first available in hotbar.");
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.OBSIDIAN;
        ItemListSetting.Builder builderDefaultValue = builder2.defaultValue(class_1792VarArr);
        Setting<Boolean> setting2 = this.xA;
        Objects.requireNonNull(setting2);
        this.ax = settingGroup2.add(((ItemListSetting.Builder) builderDefaultValue.visible(setting2::get)).build());
        this.tH = 0;
        this.EC = 0;
        this.gn = null;
        this.fr = 0;
        this.ea = null;
    }

    private void up(Vec3d target) {
        if (((Boolean) this.dI.get()).booleanValue()) {
            float b = (float) Rotations.getYaw(target);
            float c = (float) Rotations.getPitch(target);
            if (((Boolean) this.eo.get()).booleanValue()) {
                Rotations.rotate(b, c, 0, (Runnable) null);
                return;
            }
            this.mc.player.setYaw(b);
            this.mc.player.setPitch(c);
            Rotations.rotate(b, c, 0, (Runnable) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.fr = 0;
        this.ea = null;
        this.tH = 0;
        this.EC = 0;
        this.gn = null;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public void onDeactivate() {
        this.fr = 0;
        this.tH = 0;
        this.EC = 0;
        this.gn = null;
    }

    @EventHandler
    private void uq(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        ur();
        if (this.fr) {
            us();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v42, types: [boolean, int] */
    private void ur() {
        if (!uy()) {
            this.tH = 0;
            this.EC = 0;
            return;
        }
        boolean a = this.mc.options.useKey.isPressed();
        if (a) {
            this.tH = 1;
            this.EC += 1;
        }
        if (this.tH && !a && !this.fr) {
            this.gn = uw(this.EC);
            if (this.gn != null && uz(Items.TNT_MINECART) != (-1) && (uz(Items.RAIL) != (-1) || uz(Items.POWERED_RAIL) != -1)) {
                this.ea = this.gn;
                this.wx = this.mc.player.getInventory().getSelectedSlot();
                this.fr = 1;
            }
            this.tH = 0;
            this.EC = 0;
            this.gn = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean, int] */
    private void us() {
        int iUz;
        if (this.ea == null) {
            ux();
            return;
        }
        if (uz(Items.POWERED_RAIL) != -1L) {
            iUz = uz(Items.POWERED_RAIL);
        } else {
            iUz = uz(Items.RAIL);
        }
        int a = iUz;
        int b = uz(Items.TNT_MINECART);
        if (a == (-1) || b == -1L) {
            ux();
            return;
        }
        BlockPos c = this.ea.down();
        if (this.mc.world.getBlockState(c).isAir()) {
            ux();
            return;
        }
        if (((Boolean) this.xA.get()).booleanValue()) {
            ut(this.ea);
        }
        up(Vec3d.ofCenter(c).add(0.0d, 0.5d, 0.0d));
        this.mc.player.getInventory().setSelectedSlot(a);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(a));
        BlockHitResult d = new BlockHitResult(Vec3d.ofCenter(c).add(0.0d, 0.5d, 0.0d), Direction.UP, c, 0);
        this.mc.player.networkHandler.sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, d, 0));
        this.mc.player.getInventory().setSelectedSlot(b);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(b));
        BlockHitResult e = new BlockHitResult(Vec3d.ofCenter(this.ea).add(0.0d, 0.5d, 0.0d), Direction.UP, this.ea, 0);
        this.mc.player.networkHandler.sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, e, 0));
        ux();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ut(BlockPos anchorPos) {
        List<BlockPos> k = uu(anchorPos);
        int l = uv();
        if (l == -1) {
            return;
        }
        int m = this.mc.player.getInventory().getSelectedSlot();
        this.mc.player.getInventory().setSelectedSlot(l);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(l));
        Direction[] n = new Direction[6];
        n[0] = Direction.DOWN;
        n[1] = Direction.NORTH;
        n[2] = Direction.SOUTH;
        n[3] = Direction.EAST;
        n[4] = Direction.WEST;
        n[5] = Direction.UP;
        for (BlockPos i : k) {
            if (this.mc.world.getBlockState(i).isReplaceable()) {
                Box c = new Box(i);
                if (!this.mc.player.getBoundingBox().intersects(c)) {
                    Direction d = null;
                    BlockPos e = null;
                    int length = n.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Direction b = n[i2];
                        BlockPos a = i.offset(b);
                        if (this.mc.world.getBlockState(a).isReplaceable()) {
                            i2++;
                        } else {
                            d = b;
                            e = a;
                            break;
                        }
                    }
                    if (d != null) {
                        Direction f = d.getOpposite();
                        Vec3d g = Vec3d.ofCenter(e).add(Vec3d.of(f.getVector()).multiply(0.5d));
                        BlockHitResult h = new BlockHitResult(g, f, e, 0);
                        this.mc.player.networkHandler.sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, h, 0));
                        this.mc.player.swingHand(Hand.MAIN_HAND);
                    }
                }
            }
        }
        this.mc.player.getInventory().setSelectedSlot(m);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(m));
    }

    private List<BlockPos> uu(BlockPos anchorPos) {
        List<BlockPos> b = new ArrayList<>();
        float c = this.mc.player.getYaw();
        double d = Math.toRadians(c);
        int e = (int) Math.round(-Math.sin(d));
        int f = (int) Math.round(Math.cos(d));
        BlockPos g = this.mc.player.getBlockPos();
        b.add(g.add(e, 0, f));
        return b;
    }

    private int uv() {
        List<Item> c = (List) this.ax.get();
        for (int b = 0; b < 9; b++) {
            Item a = this.mc.player.getInventory().getStack(b).getItem();
            if (c.contains(a) && (a instanceof BlockItem)) {
                return b;
            }
        }
        return -1;
    }

    private BlockPos uw(int chargeTime) {
        if (this.mc.player == null || this.mc.world == null) {
            return null;
        }
        float k = chargeTime / 20.0f;
        if (k > 1.0f) {
            k = 1.0f;
        }
        double l = (((k * k) + (k * 2.0f)) / 3.0f) * 3.0f;
        float m = this.mc.player.getYaw();
        float n = this.mc.player.getPitch();
        double o = Math.toRadians(m);
        double p = Math.toRadians(n);
        double q = (-Math.sin(o)) * Math.cos(p) * l;
        double r = (-Math.sin(p)) * l;
        double s = Math.cos(o) * Math.cos(p) * l;
        double t = this.mc.player.getX();
        double u = this.mc.player.getEyeY() - 0.1d;
        double v = this.mc.player.getZ();
        for (int i = 0; i < 500L; i++) {
            for (int h = 0; h < 4; h++) {
                double b = t + (q / 4.0d);
                double c = u + (r / 4.0d);
                double d = v + (s / 4.0d);
                Vec3d e = new Vec3d(t, u, v);
                Vec3d f = new Vec3d(b, c, d);
                BlockHitResult g = this.mc.world.raycast(new RaycastContext(e, f, RaycastContext.class_3960.COLLIDER, RaycastContext.class_242.NONE, this.mc.player));
                if (g.getType() == HitResult.class_240.BLOCK) {
                    BlockPos a = g.getBlockPos();
                    if (a.getY() <= this.mc.world.getBottomY()) {
                        return null;
                    }
                    return a.up();
                }
                t = b;
                u = c;
                v = d;
                if (u < this.mc.world.getBottomY()) {
                    return null;
                }
            }
            q *= 0.99d;
            r = (r - 0.05d) * 0.99d;
            s *= 0.99d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ux() {
        if (this.mc.player != null) {
            this.mc.player.getInventory().setSelectedSlot(this.wx);
            this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(this.wx));
        }
        this.fr = 0;
        this.ea = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean uy() {
        return this.mc.player.getMainHandStack().getItem() == Items.BOW ? 1: 0;
    }

    private int uz(Item item) {
        for (int a = 0; a < 9L; a++) {
            if (this.mc.player.getInventory().getStack(a).getItem() == item) {
                return a;
            }
        }
        return -1;
    }
}
