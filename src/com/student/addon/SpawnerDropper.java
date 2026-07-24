package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.PlayerListEntry;

/* JADX INFO: renamed from: bz, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpawnerDropper.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bz.class */
public class SpawnerDropper extends Module {
    private final SettingGroup nb;
    private final Setting<List<Item>> BW;
    private final Setting<Boolean> Dl;
    private final Setting<List<String>> xu;
    private final Setting<Integer> vW;
    private final Setting<Integer> ps;
    private SpawnerDropper_by Ep;
    private int dg;
    private int qI;
    private int sJ;
    private BlockPos qG;
    private final List<BlockPos> hp;
    private int qo;
    private int uG;
    private int y;
    private static final int rn = 10;
    private static final int Cx = 500;
    private static final int kq = 100;
    private float cV;
    private float rb;
    private float xi;
    private float zk;
    private int vP;
    private static final int uN = 3;
    private static CallSite rR(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "WAITING | ";
        objArr[1] = "t";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite rS(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = " | ";
        objArr[1] = "ms | delay:";
        objArr[2] = "t";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public SpawnerDropper() {
        super(StudentAddon_o.ql, "Spawner-Dropper", "Auto drop spawner loot");
        this.nb = this.settings.getDefaultGroup();
        SettingGroup settingGroup = this.nb;
        ItemListSetting.Builder builder = (ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("items-to-drop")).description("Items to drop from spawner/chest GUI");
        Item[] class_1792VarArr = new Item[2];
        class_1792VarArr[0] = Items.BONE;
        class_1792VarArr[1] = Items.ARROW;
        this.BW = settingGroup.add(builder.defaultValue(class_1792VarArr).build());
        this.Dl = this.nb.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("all-gui")).description("Work on all GUIs, ignore title check.")).defaultValue(Boolean.valueOf(0))).build());
        SettingGroup settingGroup2 = this.nb;
        StringListSetting.Builder builder2 = (StringListSetting.Builder) ((StringListSetting.Builder) new StringListSetting.Builder().name("gui-titles")).description("GUI titles to match (case-insensitive).");
        String[] strArr = new String[1];
        strArr[0] = "spawner";
        this.xu = settingGroup2.add(builder2.defaultValue(strArr).build());
        this.vW = this.nb.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("action-delay-ticks")).description("Delay between each action.")).defaultValue(Integer.valueOf(1))).min(1).max(200).build());
        this.ps = this.nb.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("drop-delay-ticks")).description("Ticks between cycles.")).defaultValue(Integer.valueOf(6000))).min(1).max(72000).build());
        this.Ep = SpawnerDropper_by.iq;
        this.dg = 0;
        this.qI = 0;
        this.sJ = 1;
        this.qG = null;
        this.hp = new ArrayList();
        this.qo = 0;
        this.uG = 0;
        this.y = 0;
        this.cV = 0.0f;
        this.rb = 0.0f;
        this.xi = 0.0f;
        this.zk = 0.0f;
        this.vP = 0;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.Ep = SpawnerDropper_by.iq;
        this.dg = 0;
        this.qI = 0;
        this.sJ = ((Integer) this.vW.get()).intValue();
        this.hp.clear();
        this.qo = 0;
        this.qG = null;
        this.uG = 0;
        this.y = 0;
    }

    public void onDeactivate() {
        if (this.mc.currentScreen != null) {
            this.mc.player.closeHandledScreen();
        }
    }

    private long rH() {
        if (this.mc.getNetworkHandler() == null) {
            return 0L;
        }
        PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
        return a != null ? a.getLatency() : 0L;
    }

    private float rI(BlockPos pos) {
        double b = Vec3d.ofCenter(pos).x - this.mc.player.getX();
        double c = Vec3d.ofCenter(pos).z - this.mc.player.getZ();
        return ((float) Math.toDegrees(Math.atan2(c, b))) - 90.0f;
    }

    private float rJ(BlockPos pos) {
        double b = Vec3d.ofCenter(pos).x - this.mc.player.getX();
        double c = Vec3d.ofCenter(pos).y - this.mc.player.getEyeY();
        double d = Vec3d.ofCenter(pos).z - this.mc.player.getZ();
        double e = Math.sqrt((b * b) + (d * d));
        return (float) (-Math.toDegrees(Math.atan2(c, e)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void rK(float yaw, float pitch) {
        this.mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.class_2831(yaw, pitch, this.mc.player.isOnGround(), 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void rL(BlockPos pos) {
        Direction l;
        Vec3d d = this.mc.player.getEntityPos();
        Vec3d e = Vec3d.ofCenter(pos);
        double f = d.x - e.x;
        double g = d.y - e.y;
        double h = d.z - e.z;
        double i = Math.abs(f);
        double j = Math.abs(g);
        double k = Math.abs(h);
        if (j >= i && j >= k) {
            l = g > 0.0d ? Direction.UP : Direction.DOWN;
        } else if (i >= k) {
            l = f > 0.0d ? Direction.EAST : Direction.WEST;
        } else {
            l = h > 0.0d ? Direction.SOUTH : Direction.NORTH;
        }
        BlockHitResult m = new BlockHitResult(e, l, pos, 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, m);
    }

    private void rM() {
        this.uG = 0;
        this.vP = 0;
        this.dg = 0;
        this.qI = 0;
        this.hp.clear();
        this.qo = 0;
        this.qG = null;
        this.y = 0;
        this.Ep = SpawnerDropper_by.iq;
    }

    private void rN() {
        this.qo += 1;
        if (this.qo < this.hp.size()) {
            this.qG = this.hp.get(this.qo);
            this.Ep = SpawnerDropper_by.F;
            this.y = 0;
        } else {
            this.Ep = SpawnerDropper_by.kN;
            this.qI = 0;
        }
    }

    @EventHandler
    private void rO(TickEvent.Post event) {
        int iIntValue;
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        this.dg += 1;
        if (this.Ep == SpawnerDropper_by.kN) {
            this.qI += 1;
            if (this.qI >= ((Integer) this.ps.get()).intValue()) {
                rM();
                return;
            }
            return;
        }
        long b = rH();
        if (b > 500L) {
            iIntValue = ((Integer) this.vW.get()).intValue() + ((int) (b / 100L));
        } else {
            iIntValue = ((Integer) this.vW.get()).intValue();
        }
        this.sJ = iIntValue;
        if (this.dg >= this.sJ) {
            rP();
            this.dg = 0;
        }
    }

    private void rP() {
        switch (this.Ep.ordinal()) {
            case 0:
                this.hp.clear();
                BlockPos f = this.mc.player.getBlockPos();
                int g = 5;
                for (int e = -g; e <= g; e++) {
                    for (int d = -g; d <= g; d++) {
                        for (int c = -g; c <= g; c++) {
                            BlockPos a = f.add(e, d, c);
                            Block b = this.mc.world.getBlockState(a).getBlock();
                            if (b instanceof SpawnerBlock) {
                                this.hp.add(a);
                            }
                        }
                    }
                }
                if (this.hp.isEmpty()) {
                    this.Ep = SpawnerDropper_by.kN;
                    this.qI = 0;
                } else {
                    this.qo = 0;
                    this.qG = this.hp.get(0);
                    this.Ep = SpawnerDropper_by.F;
                    this.y = 0;
                }
                break;
            case 1:
                if (this.qG == null) {
                    this.Ep = SpawnerDropper_by.iq;
                } else {
                    double h = this.mc.player.getEntityPos().distanceTo(Vec3d.ofCenter(this.qG));
                    if (h <= 4.0d) {
                        this.cV = this.mc.player.getYaw();
                        this.rb = this.mc.player.getPitch();
                        this.y = 0;
                        this.Ep = SpawnerDropper_by.dr;
                    } else {
                        this.y += 1;
                        if (this.y >= 10L) {
                            this.y = 0;
                            rN();
                        }
                    }
                }
                break;
            case 2:
                if (this.qG == null) {
                    this.Ep = SpawnerDropper_by.iq;
                } else {
                    this.xi = this.cV;
                    this.zk = this.rb;
                    this.vP = 0;
                    this.Ep = SpawnerDropper_by.Fj;
                }
                break;
            case uN /* 3 */:
                if (this.qG == null) {
                    this.Ep = SpawnerDropper_by.iq;
                } else {
                    float j = rI(this.qG);
                    float k = rJ(this.qG);
                    this.vP += 1;
                    if (this.vP >= 3L) {
                        rK(j, k);
                        this.uG = 0;
                        this.Ep = SpawnerDropper_by.dD;
                    } else {
                        float i = this.vP / 3.0f;
                        this.xi += (j - this.xi) * i;
                        this.zk += (k - this.zk) * i;
                        rK(this.xi, this.zk);
                    }
                }
                break;
            case 4:
                if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.uG = 0;
                    this.xi = rI(this.qG);
                    this.zk = rJ(this.qG);
                    this.vP = 0;
                    this.Ep = SpawnerDropper_by.ei;
                } else {
                    if (this.uG == 0 && this.qG != null) {
                        rL(this.qG);
                    }
                    this.uG += 1;
                    if (this.uG >= 100L) {
                        rM();
                    }
                }
                break;
            case 5:
                this.vP += 1;
                if (this.vP >= 3) {
                    rK(this.cV, this.rb);
                    this.Ep = SpawnerDropper_by.xK;
                } else {
                    float l = this.vP / 3.0f;
                    this.xi += (this.cV - this.xi) * l;
                    this.zk += (this.rb - this.zk) * l;
                    rK(this.xi, this.zk);
                }
                break;
            case 6:
                GenericContainerScreen class_476Var = this.mc.currentScreen;
                if (!(class_476Var instanceof GenericContainerScreen)) {
                    this.Ep = SpawnerDropper_by.dD;
                } else {
                    GenericContainerScreen p = class_476Var;
                    ScreenHandler q = p.getScreenHandler();
                    String r = p.getTitle().getString().toLowerCase();
                    if (!((Boolean) this.Dl.get()).booleanValue()) {
                        boolean n = ((List) this.xu.get()).stream().anyMatch(t -> {
                            return r.contains(t.toLowerCase());
                        });
                        if (!n) {
                            this.Ep = SpawnerDropper_by.Cf;
                        }
                    }
                    List<Item> s = (List) this.BW.get();
                    for (Slot o : q.slots) {
                        if (o.inventory != this.mc.player.getInventory() && !o.getStack().isEmpty() && s.contains(o.getStack().getItem())) {
                            this.mc.interactionManager.clickSlot(q.syncId, o.id, 1, SlotActionType.THROW, this.mc.player);
                        }
                    }
                    this.Ep = SpawnerDropper_by.Cf;
                }
                break;
            case 7:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                rN();
                break;
        }
    }

    public String getInfoString() {
        if (!isActive()) {
            return null;
        }
        if (this.Ep == SpawnerDropper_by.kN) {
            int a = ((Integer) this.ps.get()).intValue() - this.qI;
            return (String) rR(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(a) /* invoke-custom */;
        }
        long b = rH();
        return (String) rS(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, Long.TYPE, Integer.TYPE), "\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(this.Ep.name().replace("_", " "), b, this.sJ) /* invoke-custom */;
    }
}
