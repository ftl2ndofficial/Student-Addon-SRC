package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.BlockPos;

/* JADX INFO: renamed from: bn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SafeWalk.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bn.class */
public class SafeWalk extends Module {
    

    

    

    public SafeWalk() {
        super(StudentAddon_o.ql, "Safe Walk", "Sneaks when near edge of block.");
    }

    @EventHandler
    private void qx(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        } else {
            if (this.mc.player == null || this.mc.world == null || !this.mc.player.isOnGround()) {
                return;
            }
            this.mc.player.setSneaking(qy());
            this.mc.options.sneakKey.setPressed(qy());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    public void onDeactivate() {
        if (this.mc.player == null) {
            return;
        }
        this.mc.player.setSneaking(0);
        this.mc.options.sneakKey.setPressed(0);
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v49, types: [boolean, int] */
    private boolean qy() {
        double d = this.mc.player.getX();
        double e = this.mc.player.getY();
        double f = this.mc.player.getZ();
        double[] g = new double[2];
        g[0] = 1.0E-7d;
        g[1] = -1.0E-7d;
        int length = g.length;
        for (int i = 0; i < length; i++) {
            double c = g[i];
            int length2 = g.length;
            for (int i2 = 0; i2 < length2; i2++) {
                double b = g[i2];
                BlockPos a = BlockPos.ofFloored(d + c, e - 0.5d, f + b);
                if (this.mc.world.getBlockState(a).isAir()) {
                    return 1;
                }
            }
        }
        return 0;
    }
}
