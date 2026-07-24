package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Iterator;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BlockListSetting;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.text.Text;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;

/* JADX INFO: compiled from: TunnelFinderBase.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TunnelFinderBase.class */
public class TunnelFinderBase extends Module {
    private final SettingGroup eC;
    private final SettingGroup oM;
    private final SettingGroup wQ;
    private final Setting<Integer> zd;
    private final Setting<Integer> jH;
    private final Setting<List<Block>> cB;
    private final Setting<List<Block>> vE;
    private final Setting<Integer> qw;
    private final Setting<Boolean> DO;
    private final Setting<String> qd;
    private final Setting<Boolean> Ey;
    private final Setting<Double> gs;
    private TunnelFinderBase_cf Az;
    private boolean sw;
    private int tv;
    private static CallSite xf(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "#goto ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite xg(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "#goto ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v88, types: [boolean, int] */
    public TunnelFinderBase() {
        super(StudentAddon_o.fQ, "TunnelFinderBase", "Goto Y level, tunnel, and find base.");
        this.eC = this.settings.getDefaultGroup();
        this.oM = this.settings.createGroup("Webhook");
        this.wQ = this.settings.createGroup("Sound");
        this.zd = this.eC.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("target-y")).description("Y level gửi #goto")).defaultValue(Integer.valueOf(-60))).min(-64).sliderMin(-64).sliderMax(320).build());
        this.jH = this.eC.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("container-limit")).description("Số container tối thiểu để coi là base")).defaultValue(Integer.valueOf(10))).min(1).sliderMax(100).build());
        SettingGroup settingGroup = this.eC;
        BlockListSetting.Builder builder = (BlockListSetting.Builder) new BlockListSetting.Builder().name("target-blocks");
        Block[] class_2248VarArr = new Block[3];
        class_2248VarArr[0] = Blocks.CHEST;
        class_2248VarArr[1] = Blocks.BARREL;
        class_2248VarArr[2] = Blocks.SHULKER_BOX;
        this.cB = settingGroup.add(builder.defaultValue(class_2248VarArr).build());
        SettingGroup settingGroup2 = this.eC;
        BlockListSetting.Builder builder2 = (BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("ignore-blocks")).description("Bỏ qua chunk nếu chứa các block này (VD: Trial Chamber).");
        Block[] class_2248VarArr2 = new Block[2];
        class_2248VarArr2[0] = Blocks.TRIAL_SPAWNER;
        class_2248VarArr2[1] = Blocks.VAULT;
        this.vE = settingGroup2.add(builder2.defaultValue(class_2248VarArr2).build());
        this.qw = this.eC.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("scan-radius")).description("Bán kính chunk scan tìm base")).defaultValue(Integer.valueOf(6))).min(1).sliderMax(20).build());
        this.DO = this.oM.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-webhook")).defaultValue(Boolean.valueOf(1L))).build());
        this.qd = this.oM.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("webhook-url")).description("Discord Webhook URL")).defaultValue(kr[21])).build());
        this.Ey = this.oM.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("disconnect-on-found")).description("Tự out game khi phát hiện base")).defaultValue(Boolean.valueOf(1))).build());
        this.gs = this.wQ.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("volume")).defaultValue(1.0d).min(0.0d).max(5.0d).build());
        this.Az = TunnelFinderBase_cf.BZ;
        this.sw = 0;
        this.tv = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        this.sw = 0;
        this.tv = 0;
        this.Az = TunnelFinderBase_cf.BZ;
        this.mc.getNetworkHandler().sendChatMessage((String) xf(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(String.valueOf(this.zd.get())) /* invoke-custom */);
        this.Az = TunnelFinderBase_cf.ye;
    }

    public void onDeactivate() {
        this.mc.getNetworkHandler().sendChatMessage("#stop");
    }

    @EventHandler
    private void wZ(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        if (this.mc.player == null || this.mc.world == null || this.sw) {
            return;
        }
        switch (this.Az.ordinal()) {
            case 1:
                int a = this.mc.player.getBlockPos().getY();
                if (a <= ((Integer) this.zd.get()).intValue() + 2L) {
                    this.mc.getNetworkHandler().sendChatMessage("#tunnel");
                    this.tv = 0;
                    this.Az = TunnelFinderBase_cf.lH;
                }
                this.tv += 1;
                if (this.tv >= 600) {
                    this.tv = 0;
                    this.mc.getNetworkHandler().sendChatMessage((String) xg(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(String.valueOf(this.zd.get())) /* invoke-custom */);
                }
                break;
            case 2:
                this.tv += 1;
                if (this.tv >= 20) {
                    this.tv = 0;
                    this.Az = TunnelFinderBase_cf.qe;
                }
                break;
            case 3:
                xa();
                break;
        }
    }

    private void xa() {
        int i = this.mc.player.getBlockPos().getX() >> 4L;
        int j = this.mc.player.getBlockPos().getZ() >> 4L;
        int k = 6;
        for (int h = i - k; h <= i + k; h++) {
            for (int g = j - k; g <= j + k; g++) {
                if (this.mc.world.isChunkLoaded(h, g)) {
                    WorldChunk d = this.mc.world.getChunk(h, g);
                    int e = 0;
                    int i2 = 0;
                    Iterator it = d.getBlockEntities().values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        BlockEntity c = (BlockEntity) it.next();
                        BlockPos a = c.getPos();
                        Block b = this.mc.world.getBlockState(a).getBlock();
                        if (((List) this.vE.get()).contains(b)) {
                            i2 = 1;
                            break;
                        } else if (((List) this.cB.get()).contains(b)) {
                            e++;
                        }
                    }
                    if (i2 == 0 && e >= ((Integer) this.jH.get()).intValue()) {
                        xb();
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void xb() {
        if (this.sw) {
            return;
        }
        this.sw = 1;
        int a = this.mc.player.getBlockPos().getX();
        int b = this.mc.player.getBlockPos().getY();
        int c = this.mc.player.getBlockPos().getZ();
        String d = this.mc.getCurrentServerEntry() != null ? this.mc.getCurrentServerEntry().address : "Unknown";
        String e = this.mc.player.getName().getString();
        String str = "§a§lBase Found! X: %d Y: %d Z: %d";
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(a);
        objArr[1] = Integer.valueOf(b);
        objArr[2] = Integer.valueOf(c);
        info(str, objArr);
        this.mc.getNetworkHandler().sendChatMessage("#stop");
        this.mc.world.playSound(this.mc.player, this.mc.player.getBlockPos(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.MASTER, ((Double) this.gs.get()).floatValue(), 1.0f);
        if (((Boolean) this.DO.get()).booleanValue() && !((String) this.qd.get()).isEmpty()) {
            xc(e, d, a, b, c);
        }
        if (((Boolean) this.Ey.get()).booleanValue()) {
            this.mc.execute(() -> {
                if (this.mc.getNetworkHandler() != null) {
                    this.mc.getNetworkHandler().getConnection().disconnect(Text.literal("Base found - auto disconnect"));
                }
            });
        }
        toggle();
    }

    private void xc(String player, String server, int x, int y, int z) {
        String str = "{\n  \"embeds\": [{\n    \"title\": \"\ud83c\udfe0 Base Found!\",\n    \"color\": 65280,\n    \"fields\": [\n      {\"name\": \"Player\", \"value\": \"%s\", \"inline\": true},\n      {\"name\": \"Server\", \"value\": \"%s\", \"inline\": true},\n      {\"name\": \"Coordinates\", \"value\": \"X: %d Y: %d Z: %d\", \"inline\": false}\n    ]\n  }]\n}\n";
        Object[] objArr = new Object[5];
        objArr[0] = player;
        objArr[1] = server;
        objArr[2] = Integer.valueOf(x);
        objArr[3] = Integer.valueOf(y);
        objArr[4] = Integer.valueOf(z);
        String f = String.format(str, objArr);
        Thread.ofVirtual().start(() -> {
            try {
                HttpClient a = HttpClient.newHttpClient();
                HttpRequest b = HttpRequest.newBuilder().uri(URI.create((String) this.qd.get())).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(f)).build();
                a.send(b, HttpResponse.BodyHandlers.ofString());
            } catch (Exception c) {
                c.printStackTrace();
            }
        });
    }
}
