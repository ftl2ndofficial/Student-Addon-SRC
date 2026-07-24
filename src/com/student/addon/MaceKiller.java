package com.student.addon;

import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

/* JADX INFO: renamed from: ba, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaceKiller.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ba.class */
public class MaceKiller extends Module {
    private final SettingGroup mq;
    private final Setting<Integer> kL;
    

    

    

    public MaceKiller() {
        super(StudentAddon_o.xS, "Mace Killer", "Spoof fall distance for mace one-shot.");
        this.mq = this.settings.getDefaultGroup();
        this.kL = this.mq.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("fake-fall-blocks")).description("Số block rơi giả gửi lên server.")).defaultValue(Integer.valueOf(50))).min(1).sliderMax(20000).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    @EventHandler
    private void nZ(AttackEntityEvent event) {
        if (this.mc.player == null) {
            return;
        }
        double b = this.mc.player.getX();
        double c = this.mc.player.getY();
        double d = this.mc.player.getZ();
        float e = this.mc.player.getYaw();
        float f = this.mc.player.getPitch();
        this.mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.class_2830(b, c + ((double) ((Integer) this.kL.get()).intValue()), d, e, f, 0, 0));
        this.mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.class_2830(b, c, d, e, f, 0, 0));
    }
}
