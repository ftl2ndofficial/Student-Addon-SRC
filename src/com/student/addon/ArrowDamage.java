package com.student.addon;

import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;

/* JADX INFO: renamed from: z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrowDamage.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:z.class */
public class ArrowDamage extends Module {
    private final SettingGroup Cl;
    private final Setting<Double> fa;
    

    

    

    public ArrowDamage() {
        super(StudentAddon_o.xS, "arrow-damage", "Boosts arrow damage using position packet spoofing.");
        this.Cl = this.settings.getDefaultGroup();
        this.fa = this.Cl.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("strength")).description("Strength of arrow damage boost.")).defaultValue(10.0d).min(0.1d).sliderMax(100.0d).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    @EventHandler
    private void bQ(PacketEvent.Send event) {
        if (this.mc.player == null) {
            return;
        }
        PlayerActionC2SPacket class_2846Var = event.packet;
        if (class_2846Var instanceof PlayerActionC2SPacket) {
            PlayerActionC2SPacket d = class_2846Var;
            if (d.getAction() == PlayerActionC2SPacket.class_2847.RELEASE_USE_ITEM && this.mc.player.getMainHandStack().getItem() == Items.BOW) {
                this.mc.player.networkHandler.sendPacket(new ClientCommandC2SPacket(this.mc.player, ClientCommandC2SPacket.class_2849.START_SPRINTING));
                double e = this.mc.player.getX();
                double f = this.mc.player.getY();
                double g = this.mc.player.getZ();
                double h = (((Double) this.fa.get()).doubleValue() / 10.0d) * Math.sqrt(500.0d);
                Vec3d i = this.mc.player.getRotationVec(1.0f).multiply(h);
                for (int b = 0; b < 4; b++) {
                    bR(e, f, g, 1);
                }
                bR(e - i.x, f, g - i.z, 1);
                bR(e, f, g, 0);
            }
        }
    }

    private void bR(double x, double y, double z, boolean onGround) {
        this.mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.class_2829(x, y, z, onGround, this.mc.player.horizontalCollision));
    }
}
