package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

/* JADX INFO: compiled from: FreezePlayer.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:FreezePlayer.class */
public class FreezePlayer extends Module {
    private double zO;
    private double mR;
    private double FT;
    

    

    

    public FreezePlayer() {
        super(StudentAddon_o.xS, "Freeze", "Đóng băng nhân vật tại chỗ.");
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
        } else {
            if (this.mc.player == null) {
                return;
            }
            this.zO = this.mc.player.getX();
            this.mR = this.mc.player.getY();
            this.FT = this.mc.player.getZ();
        }
    }

    public void onDeactivate() {
        if (this.mc.player == null) {
            return;
        }
        this.mc.player.setVelocity(0.0d, 0.0d, 0.0d);
    }

    @EventHandler
    private void mr(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        } else {
            if (this.mc.player == null) {
                return;
            }
            this.mc.player.setVelocity(0.0d, 0.0d, 0.0d);
            this.mc.player.setPosition(this.zO, this.mR, this.FT);
        }
    }
}
