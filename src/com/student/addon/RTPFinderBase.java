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
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.text.Text;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;

/* JADX INFO: renamed from: bj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RTPFinderBase.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bj.class */
public class RTPFinderBase extends Module {
    private final SettingGroup Fb;
    private final SettingGroup yV;
    private final SettingGroup ay;
    private final Setting<RTPFinderBase_bi> gL;
    private final Setting<Boolean> ff;
    private final Setting<Integer> jO;
    private final Setting<Integer> ai;
    private final Setting<Integer> as;
    private final Setting<List<Block>> tt;
    private final Setting<List<Block>> ae;
    private final Setting<String> pc;
    private final Setting<Boolean> Af;
    private final Setting<Boolean> nq;
    private final Setting<Double> hI;
    private RTPFinderBase_bh kf;
    private boolean iu;
    private int AF;
    private int px;
    private int jo;
    private int eb;
    private static CallSite qc(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "#goto ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean, int] */
    public RTPFinderBase() {
        super(StudentAddon_o.fQ, "RTP Finder Base", "RTP and mine down to find base.");
        this.Fb = this.settings.getDefaultGroup();
        this.yV = this.settings.createGroup("Webhook");
        this.ay = this.settings.createGroup("Sound");
        this.gL = this.Fb.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("world")).defaultValue(RTPFinderBase_bi.aT)).build());
        this.ff = this.Fb.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("base-finder")).defaultValue(Boolean.valueOf(0L))).visible(() -> {
            return this.gL.get() == RTPFinderBase_bi.aT ? 1: 0;
        })).build());
        this.jO = this.Fb.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("depth")).description("Y level đào xuống khi dùng #goto")).defaultValue(Integer.valueOf(30))).min(-64).sliderMin(-64).sliderMax(320).visible(() -> {
            return (this.gL.get() == RTPFinderBase_bi.aT && ((Boolean) this.ff.get()).booleanValue()) ? 1: 0;
        })).build());
        this.ai = this.Fb.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("spam-delay")).defaultValue(Integer.valueOf(40))).min(10).build());
        this.as = this.Fb.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("container-limit")).defaultValue(Integer.valueOf(10))).min(1).sliderMax(100).build());
        SettingGroup settingGroup = this.Fb;
        BlockListSetting.Builder builder = (BlockListSetting.Builder) new BlockListSetting.Builder().name("target-blocks");
        Block[] class_2248VarArr = new Block[3];
        class_2248VarArr[0] = Blocks.CHEST;
        class_2248VarArr[1] = Blocks.BARREL;
        class_2248VarArr[2] = Blocks.SHULKER_BOX;
        this.tt = settingGroup.add(builder.defaultValue(class_2248VarArr).build());
        SettingGroup settingGroup2 = this.Fb;
        BlockListSetting.Builder builder2 = (BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("ignore-blocks")).description("Bỏ qua chunk nếu chứa các block này (VD: Trial Chamber).");
        Block[] class_2248VarArr2 = new Block[2];
        class_2248VarArr2[0] = Blocks.TRIAL_SPAWNER;
        class_2248VarArr2[1] = Blocks.VAULT;
        this.ae = settingGroup2.add(builder2.defaultValue(class_2248VarArr2).build());
        this.pc = this.yV.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("webhook-url")).description("Discord Webhook URL")).defaultValue(pQ[10])).build());
        this.Af = this.yV.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-webhook")).defaultValue(Boolean.valueOf(1))).build());
        this.nq = this.yV.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("disconnect-on-found")).description("Tự out game khi phát hiện base")).defaultValue(Boolean.valueOf(1))).build());
        this.hI = this.ay.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("volume")).defaultValue(1.0d).min(0.0d).max(5.0d).build());
        this.kf = RTPFinderBase_bh.go;
        this.iu = 0;
        this.AF = 0;
        this.px = 0;
        this.jo = 0;
        this.eb = 0;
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
        this.iu = 0;
        this.AF = 0;
        this.px = 0;
        this.jo = 0;
        this.eb = 0;
        pV();
        if (this.iu) {
            return;
        }
        pR();
    }

    public void onDeactivate() {
    }

    @EventHandler
    private void pP(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        if (this.mc.player == null || this.mc.world == null || this.iu) {
            return;
        }
        switch (this.kf.ordinal()) {
            case 0:
                if (this.AF > 0) {
                    this.AF -= 1;
                } else {
                    pR();
                }
                break;
            case 1:
                this.px += 1;
                if (this.mc.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
                    this.kf = RTPFinderBase_bh.rQ;
                    this.px = 0;
                } else if (this.px >= 100) {
                    this.px = 0;
                    pR();
                }
                break;
            case 2:
                ScreenHandler class_1703Var = this.mc.player.currentScreenHandler;
                if (class_1703Var instanceof GenericContainerScreenHandler) {
                    GenericContainerScreenHandler a = (GenericContainerScreenHandler) class_1703Var;
                    pT(a);
                } else {
                    pR();
                }
                break;
            case 3:
                this.jo += 1;
                this.eb += 1;
                pV();
                if (!this.iu) {
                    if (this.jo >= 200L) {
                        pU();
                        this.kf = RTPFinderBase_bh.fE;
                    }
                    if (this.eb >= 1300L) {
                        pS();
                    }
                    break;
                }
                break;
            case 4:
                this.eb += 1;
                pV();
                if (!this.iu && this.eb >= 1300L) {
                    pS();
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006b, code lost:
    
        r0 = java.lang.Integer.parseInt(r0[r12L]);
        r7.AF = (r0) + 20L;
        r7.kf = defpackage.RTPFinderBase_bh.pq;
     */
    @meteordevelopment.orbit.EventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void pQ(meteordevelopment.meteorclient.events.game.ReceiveMessageEvent r8) {
        /*
            r7 = this;
            r0 = r8
            net.minecraft.text.Text r0 = r0.getMessage()
            java.lang.String r0 = r0.getString()
            r9 = r0
            r0 = r9
            java.lang.String[] r1 = defpackage.RTPFinderBase.pQ
            r2 = -1798519611(0xffffffff94ccc4c5, float:-2.0676348E-26)
            long r2 = (long) r2
            r3 = -1798519592(0xffffffff94ccc4d8, float:-2.0676377E-26)
            long r3 = (long) r3
            long r2 = r2 ^ r3
            int r2 = (int) r2
            r1 = r1[r2]
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto Lad
            r0 = r9
            java.lang.String[] r1 = defpackage.RTPFinderBase.pQ     // Catch: java.lang.Exception -> Lac
            r2 = -1264644245(0xffffffffb49f0f6b, double:NaN)
            int r2 = (int) r2     // Catch: java.lang.Exception -> Lac
            r3 = -1264644233(0xffffffffb49f0f77, float:-2.962731E-7)
            r2 = r2 ^ r3
            r1 = r1[r2]     // Catch: java.lang.Exception -> Lac
            java.lang.String[] r0 = r0.split(r1)     // Catch: java.lang.Exception -> Lac
            r10 = r0
            r0 = 1127391735(0x4332a1f7, float:178.63268)
            long r0 = (long) r0     // Catch: java.lang.Exception -> Lac
            r1 = 1127391735(0x4332a1f7, float:178.63268)
            long r1 = (long) r1     // Catch: java.lang.Exception -> Lac
            long r0 = r0 ^ r1
            int r0 = (int) r0     // Catch: java.lang.Exception -> Lac
            r11 = r0
        L3c:
            r0 = r11
            r1 = r10
            int r1 = r1.length     // Catch: java.lang.Exception -> Lac
            if (r0 >= r1) goto La9
            r0 = r10
            r1 = r11
            r0 = r0[r1]     // Catch: java.lang.Exception -> Lac
            java.lang.String[] r1 = defpackage.RTPFinderBase.pQ     // Catch: java.lang.Exception -> Lac
            r2 = -1006386207(0xffffffffc403c3e1, float:-527.0606)
            long r2 = (long) r2     // Catch: java.lang.Exception -> Lac
            r3 = -1006386182(0xffffffffc403c3fa, float:-527.06213)
            long r3 = (long) r3     // Catch: java.lang.Exception -> Lac
            long r2 = r2 ^ r3
            int r2 = (int) r2     // Catch: java.lang.Exception -> Lac
            r1 = r1[r2]     // Catch: java.lang.Exception -> Lac
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto La3
            r0 = r11
            r1 = -204913303(0xfffffffff3c94569, double:NaN)
            int r1 = (int) r1     // Catch: java.lang.Exception -> Lac
            r2 = -204913304(0xfffffffff3c94568, float:-3.1892682E31)
            r1 = r1 ^ r2
            int r0 = r0 + r1
            r1 = r10
            int r1 = r1.length     // Catch: java.lang.Exception -> Lac
            if (r0 >= r1) goto La3
            r0 = r10
            r1 = r11
            r2 = -1216102939(0xffffffffb783bde5, float:-1.5704843E-5)
            long r2 = (long) r2     // Catch: java.lang.Exception -> Lac
            r3 = -1216102940(0xffffffffb783bde4, float:-1.5704842E-5)
            long r3 = (long) r3     // Catch: java.lang.Exception -> Lac
            long r2 = r2 ^ r3
            int r2 = (int) r2     // Catch: java.lang.Exception -> Lac
            int r1 = r1 + r2
            r0 = r0[r1]     // Catch: java.lang.Exception -> Lac
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> Lac
            r12 = r0
            r0 = r7
            r1 = r12
            r2 = 1814401431(0x6c259197, double:8.96433415E-315)
            int r2 = (int) r2     // Catch: java.lang.Exception -> Lac
            r3 = 1814401411(0x6c259183, float:8.006397E26)
            r2 = r2 ^ r3
            int r1 = r1 * r2
            r2 = 469799135(0x1c0090df, float:4.253889E-22)
            long r2 = (long) r2     // Catch: java.lang.Exception -> Lac
            r3 = 469799115(0x1c0090cb, float:4.253879E-22)
            long r3 = (long) r3     // Catch: java.lang.Exception -> Lac
            long r2 = r2 ^ r3
            int r2 = (int) r2     // Catch: java.lang.Exception -> Lac
            int r1 = r1 + r2
            r0.AF = r1     // Catch: java.lang.Exception -> Lac
            r0 = r7
            bh r1 = defpackage.RTPFinderBase_bh.pq     // Catch: java.lang.Exception -> Lac
            r0.kf = r1     // Catch: java.lang.Exception -> Lac
            goto La9
        La3:
            int r11 = r11 + 1
            goto L3c
        La9:
            goto Lad
        Lac:
            r10 = move-exception
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.RTPFinderBase.pQ(meteordevelopment.meteorclient.events.game.ReceiveMessageEvent):void");
    }

    private void pR() {
        this.kf = RTPFinderBase_bh.go;
        this.px = 0;
        this.mc.player.networkHandler.sendChatCommand("rtp");
    }

    private void pS() {
        if (this.iu) {
            return;
        }
        this.jo = 0;
        this.eb = 0;
        this.mc.getNetworkHandler().sendChatMessage("#stop");
        pR();
    }

    private void pT(GenericContainerScreenHandler handler) {
        for (int c = 0; c < handler.getInventory().size(); c++) {
            ItemStack a = handler.getInventory().getStack(c);
            if (!a.isEmpty()) {
                if ((((this.gL.get() == RTPFinderBase_bi.aT && a.isOf(Items.GRASS_BLOCK)) || (this.gL.get() == RTPFinderBase_bi.uL && a.isOf(Items.NETHERRACK)) || (this.gL.get() == RTPFinderBase_bi.yH && a.isOf(Items.END_STONE))) ? 1: 0) != 0) {
                    this.mc.interactionManager.clickSlot(handler.syncId, c, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                    this.jo = 0;
                    this.eb = 0;
                    this.kf = RTPFinderBase_bh.so;
                    return;
                }
            }
        }
    }

    private void pU() {
        if (this.gL.get() == RTPFinderBase_bi.aT && ((Boolean) this.ff.get()).booleanValue()) {
            this.mc.getNetworkHandler().sendChatMessage((String) qc(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(String.valueOf(this.jO.get())) /* invoke-custom */);
        }
    }

    private void pV() {
        int i = this.mc.player.getBlockPos().getX() >> 4;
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
                        if (((List) this.ae.get()).contains(b)) {
                            i2 = 1;
                            break;
                        } else if (((List) this.tt.get()).contains(b)) {
                            e++;
                        }
                    }
                    if (i2 == 0 && e >= ((Integer) this.as.get()).intValue()) {
                        pW();
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void pW() {
        if (this.iu) {
            return;
        }
        this.iu = 1;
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
        this.mc.world.playSound(this.mc.player, this.mc.player.getBlockPos(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.MASTER, ((Double) this.hI.get()).floatValue(), 1.0f);
        if (((Boolean) this.Af.get()).booleanValue() && !((String) this.pc.get()).isEmpty()) {
            pX(e, d, a, b, c);
        }
        if (((Boolean) this.nq.get()).booleanValue()) {
            this.mc.execute(() -> {
                if (this.mc.getNetworkHandler() != null) {
                    this.mc.getNetworkHandler().getConnection().disconnect(Text.literal("Base found - auto disconnect"));
                }
            });
        }
        toggle();
    }

    private void pX(String player, String server, int x, int y, int z) {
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
                HttpRequest b = HttpRequest.newBuilder().uri(URI.create((String) this.pc.get())).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(f)).build();
                a.send(b, HttpResponse.BodyHandlers.ofString());
            } catch (Exception c) {
                c.printStackTrace();
            }
        });
    }
}
