package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

/* JADX INFO: compiled from: AutoWalk.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoWalk.class */
public class AutoWalk extends Module {
    

    

    

    public AutoWalk() {
        super(StudentAddon_o.ql, "Auto Walk", "Automatically walks forward.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void eW(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        } else {
            if (this.mc.player == null) {
                return;
            }
            this.mc.options.forwardKey.setPressed(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        this.mc.options.forwardKey.setPressed(0);
    }
}
