package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.hit.BlockHitResult;

/* JADX INFO: compiled from: AutoMine.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoMine.class */
public class AutoMine extends Module {
    private final SettingGroup yi;
    private final SettingGroup fL;
    private final Setting<Integer> zz;
    private final Setting<AutoMine_L> bD;
    private final Setting<Boolean> qS;
    private final Setting<Boolean> Aa;
    private final Setting<List<String>> iO;
    private final Setting<Keybind> BK;
    private BlockPos tn;
    private Direction wB;
    private int zt;
    private int us;
    private static CallSite dt(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Added position: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite du(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = ",";
        objArr[1] = ",";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v49, types: [boolean, int] */
    public AutoMine() {
        super(StudentAddon_o.ql, "Auto-Mine", "Simulates holding left click to mine blocks.");
        this.yi = this.settings.getDefaultGroup();
        this.fL = this.settings.createGroup("Target Positions");
        this.zz = this.fL.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("switch-delay")).description("Ticks to wait before switching to next block.")).defaultValue(Integer.valueOf(5))).min(0).sliderMax(20).build());
        this.bD = this.yi.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode")).description("Normal: mines block you look at. Pos: mines fixed coordinates.")).defaultValue(AutoMine_L.hi)).build());
        this.qS = this.yi.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate server-side toward the target block before mining.")).defaultValue(Boolean.valueOf(1))).build());
        this.Aa = this.yi.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("client-look")).description("Also rotate client camera visually.")).defaultValue(Boolean.valueOf(0L))).build());
        this.iO = this.fL.add(((StringListSetting.Builder) ((StringListSetting.Builder) ((StringListSetting.Builder) new StringListSetting.Builder().name("positions")).description("List of block positions to mine. Format: x,y,z")).defaultValue(new ArrayList())).build());
        this.BK = this.fL.add(((KeybindSetting.Builder) ((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("add-pos-key")).description("Press this key to add the block you're looking at to the positions list.")).defaultValue(Keybind.none())).action(this::dr).build());
        this.tn = null;
        this.wB = null;
        this.zt = 0;
        this.us = 0;
    }

    public void onActivate() {
        if (StudentAddon_o.Z()) {
            this.zt = 0;
        } else {
            toggle();
        }
    }

    @EventHandler
    private void dj(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.SpawnerESP_bD.get() != AutoMine_L.hi) {
            dl();
        } else {
            dk();
        }
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    private void dk() {
        if (this.mc.crosshairTarget == null || this.mc.crosshairTarget.getType() != HitResult.class_240.BLOCK) {
            dq();
            return;
        }
        BlockHitResult a = this.mc.crosshairTarget;
        BlockPos b = a.getBlockPos();
        Direction c = a.getSide();
        if (this.mc.world.getBlockState(b).isAir()) {
            this.mc.options.attackKey.setPressed(0);
            this.tn = null;
            this.wB = null;
        } else {
            if ((!b.equals(this.tn) ? 1: 0) != 0) {
                dq();
                this.tn = b;
                this.wB = c;
                this.mc.interactionManager.attackBlock(b, c);
            }
            dm(b, c);
        }
    }

    private void dl() {
        List<String> a = (List) this.iO.get();
        if (a.isEmpty()) {
            return;
        }
        if (this.zt >= a.size()) {
            this.zt = 0;
        }
        if (this.us > 0) {
            this.us -= 1;
            return;
        }
        BlockPos b = dp(a.get(this.zt));
        if (b == null) {
            this.zt += 1;
            return;
        }
        if (this.mc.world.getBlockState(b).isAir()) {
            dq();
            this.tn = null;
            this.wB = null;
            this.us = ((Integer) this.zz.get()).intValue();
            this.zt += 1;
            return;
        }
        Direction c = m12do(b);
        if ((!b.equals(this.tn) ? 1: 0) != 0) {
            dq();
            this.tn = b;
            this.wB = c;
            this.mc.interactionManager.attackBlock(b, c);
        }
        dm(b, c);
    }

    private void dm(BlockPos pos, Direction side) {
        if (((Boolean) this.qS.get()).booleanValue()) {
            Vec3d a = Vec3d.ofCenter(pos);
            double b = Rotations.getYaw(a);
            double c = Rotations.getPitch(a);
            Rotations.rotate(b, c, 50, () -> {
                dn(pos, side);
            });
            if (((Boolean) this.Aa.get()).booleanValue()) {
                this.mc.player.setYaw((float) b);
                this.mc.player.setPitch((float) c);
                return;
            }
            return;
        }
        dn(pos, side);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    private void dn(BlockPos pos, Direction side) {
        this.mc.options.attackKey.setPressed(1);
        this.mc.interactionManager.updateBlockBreakingProgress(pos, side);
        this.mc.player.swingHand(Hand.MAIN_HAND);
    }

    /* JADX INFO: renamed from: do, reason: not valid java name */
    private Direction m12do(BlockPos pos) {
        Vec3d b = this.mc.player.getEyePos();
        Vec3d c = Vec3d.ofCenter(pos);
        double d = b.x - c.x;
        double e = b.y - c.y;
        double f = b.z - c.z;
        double g = Math.abs(d);
        double h = Math.abs(e);
        double i = Math.abs(f);
        return (h < g || h < i) ? g >= i ? d > 0.0d ? Direction.EAST : Direction.WEST : f > 0.0d ? Direction.SOUTH : Direction.NORTH : e > 0.0d ? Direction.UP : Direction.DOWN;
    }

    private BlockPos dp(String s) {
        try {
            String[] a = s.trim().split(",");
            return new BlockPos(Integer.parseInt(a[0].trim()), Integer.parseInt(a[1].trim()), Integer.parseInt(a[2].trim()));
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    private void dq() {
        if (this.tn != null) {
            this.mc.interactionManager.cancelBlockBreaking();
            this.mc.options.attackKey.setPressed(0);
        }
        this.tn = null;
        this.wB = null;
    }

    public void onDeactivate() {
        dq();
        this.zt = 0;
    }

    private void dr() {
        if (this.mc.crosshairTarget == null || this.mc.crosshairTarget.getType() != HitResult.class_240.BLOCK) {
            return;
        }
        BlockPos a = this.mc.crosshairTarget.getBlockPos();
        String b = (String) du(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE), "\u0001\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(a.getX(), a.getY(), a.getZ()) /* invoke-custom */;
        List<String> c = new ArrayList<>((Collection<? extends String>) this.iO.get());
        c.add(b);
        this.iO.set(c);
        info((String) dt(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(b) /* invoke-custom */, new Object[0]);
    }
}
