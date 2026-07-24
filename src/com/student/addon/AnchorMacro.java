package com.student.addon;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.component.DataComponentTypes;
import org.lwjgl.glfw.GLFW;

/* JADX INFO: renamed from: x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchorMacro.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:x.class */
public class AnchorMacro extends Module {
    private final SettingGroup pF;
    private final SettingGroup ut;
    private final Setting<Double> DM;
    private final Setting<Double> ca;
    private final Setting<Boolean> bO;
    private final Setting<Double> BA;
    private final Setting<Boolean> DG;
    private final Setting<Double> qz;
    private final Setting<Integer> pr;
    private final Setting<Boolean> pC;
    private final Setting<Boolean> lJ;
    private final Setting<Boolean> hm;
    private final Setting<Boolean> CH;
    private final Setting<Boolean> np;
    private final Setting<Double> FC;
    private final Setting<List<Item>> cv;
    private AnchorMacro_w kv;
    private int vd;
    private int xT;
    private BlockPos lk;
    private boolean cD;
    private final Set<PlayerEntity> cb;
    private boolean cU;
    private long qm;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v57, types: [boolean, int] */
    public AnchorMacro() {
        super(StudentAddon_o.xS, "AnchorMacro", "Automatically scans, charges, explodes, and replaces the respawn anchor. Hold RMB to activate.");
        this.pF = this.settings.getDefaultGroup();
        this.ut = this.settings.createGroup("Shield Block");
        this.DM = this.pF.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("switch-delay")).description("Delay (ticks) before switching items.")).defaultValue(0.0d).min(0.0d).max(20.0d).sliderMax(20.0d).build());
        this.ca = this.pF.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("glowstone-delay")).description("Delay (ticks) before placing glowstone.")).defaultValue(0.0d).min(0.0d).max(20.0d).sliderMax(20.0d).build());
        this.bO = this.pF.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-explode")).description("Automatically explode the anchor after charging.")).defaultValue(Boolean.valueOf(0))).build());
        SettingGroup settingGroup = this.pF;
        DoubleSetting.Builder builderSliderMax = ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("explode-delay")).description("Delay (ticks) before exploding the anchor.")).defaultValue(0.0d).min(0.0d).max(20.0d).sliderMax(20.0d);
        Setting<Boolean> setting = this.bO;
        Objects.requireNonNull(setting);
        this.BA = settingGroup.add(((DoubleSetting.Builder) builderSliderMax.visible(setting::get)).build());
        SettingGroup settingGroup2 = this.pF;
        BoolSetting.Builder builder = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("place-anchor")).description("Automatically replace the anchor after exploding and continue the loop.")).defaultValue(Boolean.valueOf(0L));
        Setting<Boolean> setting2 = this.bO;
        Objects.requireNonNull(setting2);
        this.DG = settingGroup2.add(((BoolSetting.Builder) builder.visible(setting2::get)).build());
        this.qz = this.pF.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("place-anchor-delay")).description("Delay (ticks) to wait after exploding before replacing the anchor.")).defaultValue(2.0d).min(0.0d).max(20.0d).sliderMax(20.0d).visible(() -> {
            return (((Boolean) this.StudentAura_bO.get()).booleanValue() && ((Boolean) this.DG.get()).booleanValue()) ? 1: 0;
        })).build());
        this.pr = this.pF.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("totem-slot")).description("Hotbar slot containing totems (1-9).")).defaultValue(Integer.valueOf(1))).min(1).max(9).build());
        this.pC = this.pF.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-fill-totem")).description("Automatically move totems into the designated slot if empty.")).defaultValue(Boolean.valueOf(1))).build());
        this.lJ = this.pF.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("stop-on-kill")).description("Pauses the module when a nearby player dies, then resumes after 5 seconds.")).defaultValue(Boolean.valueOf(1))).build());
        this.hm = this.pF.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate to face the anchor when placing glowstone and exploding (within 180°).")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup3 = this.pF;
        BoolSetting.Builder builder2 = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotate")).description("Only send rotation packets, without changing the player's client-side camera angle.")).defaultValue(Boolean.valueOf(0));
        Setting<Boolean> setting3 = this.hm;
        Objects.requireNonNull(setting3);
        this.CH = settingGroup3.add(((BoolSetting.Builder) builder2.visible(setting3::get)).build());
        this.np = this.ut.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("place-shield")).description("Place a shield block between the player and the anchor before charging.")).defaultValue(Boolean.valueOf(0))).build());
        SettingGroup settingGroup4 = this.ut;
        DoubleSetting.Builder builderSliderMax2 = ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("shield-delay")).description("Delay (ticks) before placing the shield block.")).defaultValue(0.0d).min(0.0d).max(20.0d).sliderMax(20.0d);
        Setting<Boolean> setting4 = this.np;
        Objects.requireNonNull(setting4);
        this.FC = settingGroup4.add(((DoubleSetting.Builder) builderSliderMax2.visible(setting4::get)).build());
        SettingGroup settingGroup5 = this.ut;
        ItemListSetting.Builder builder3 = (ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("shield-blocks")).description("List of blocks to use as a shield. Automatically searches for available ones in the hotbar.");
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.OBSIDIAN;
        ItemListSetting.Builder builderDefaultValue = builder3.defaultValue(class_1792VarArr);
        Setting<Boolean> setting5 = this.np;
        Objects.requireNonNull(setting5);
        this.cv = settingGroup5.add(((ItemListSetting.Builder) builderDefaultValue.visible(setting5::get)).build());
        this.kv = AnchorMacro_w.ph;
        this.vd = 0;
        this.xT = 0;
        this.lk = null;
        this.cD = 0;
        this.cb = new HashSet();
        this.cU = 0;
        this.qm = 0L;
    }

    public void onActivate() {
        if (StudentAddon_o.Z()) {
            bm();
        } else {
            toggle();
        }
    }

    public void onDeactivate() {
        bm();
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    private void bm() {
        this.kv = AnchorMacro_w.ph;
        this.vd = 0;
        this.xT = 0;
        this.lk = null;
        this.cD = 0;
        this.TreeFarm.clear();
        this.cU = 0;
        this.qm = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [boolean, int] */
    @EventHandler
    private void bn(TickEvent.Post event) {
        BlockPos g;
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.currentScreen == null && !bv()) {
            if (this.cU && System.currentTimeMillis() >= this.qm) {
                this.cU = 0;
                this.mc.player.sendMessage(Text.literal("§7[§bAnchorMacro§7] §aResumed after stop-on-kill"), 0);
            }
            if (this.cU) {
                return;
            }
            if (((Boolean) this.lJ.get()).booleanValue() && by()) {
                bm();
                this.cU = 1;
                this.qm = System.currentTimeMillis() + 5000L;
                this.mc.player.sendMessage(Text.literal("§7[§bAnchorMacro§7] §cPaused due to player death (resuming in 5s)"), 0);
                return;
            }
            if ((GLFW.glfwGetMouseButton(this.mc.getWindow().getHandle(), 1) == 1? 1: 0) == 0) {
                bm();
                return;
            }
            if (this.kv == AnchorMacro_w.ph || this.lk == null) {
                BlockHitResult class_3965Var = this.mc.crosshairTarget;
                if (!(class_3965Var instanceof BlockHitResult)) {
                    if (this.lk == null) {
                        return;
                    } else {
                        g = this.lk;
                    }
                } else {
                    BlockHitResult b = class_3965Var;
                    if (this.mc.world.getBlockState(b.getBlockPos()).getBlock() != Blocks.RESPAWN_ANCHOR) {
                        return;
                    }
                    this.lk = b.getBlockPos();
                    g = this.lk;
                }
            } else if (this.kv == AnchorMacro_w.ej) {
                BlockHitResult class_3965Var2 = this.mc.crosshairTarget;
                if (!(class_3965Var2 instanceof BlockHitResult)) {
                    g = this.lk;
                } else {
                    BlockHitResult d = class_3965Var2;
                    this.lk = d.getBlockPos();
                    g = this.lk;
                }
            } else {
                g = this.lk;
            }
            if (g == null) {
                return;
            }
            this.mc.options.useKey.setPressed(0);
            bq(bw(g));
        }
    }

    private int bo() {
        for (int a = 0; a < 9L; a++) {
            if (this.mc.player.getInventory().getStack(a).isOf(Items.RESPAWN_ANCHOR)) {
                return a;
            }
        }
        return -1;
    }

    private int bp() {
        List<Item> c = (List) this.cv.get();
        for (int b = 0; b < 9; b++) {
            Item a = this.mc.player.getInventory().getStack(b).getItem();
            if (c.contains(a) && (a instanceof BlockItem)) {
                return b;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v213, types: [boolean, int] */
    private void bq(BlockHitResult hit) {
        AnchorMacro_w enumC0074w;
        switch (this.kv.ordinal()) {
            case 0:
                boolean a = BlockUtil.xq(hit.getBlockPos());
                boolean b = BlockUtil.xp(hit.getBlockPos());
                if (a || b) {
                    if (bt()) {
                        enumC0074w = AnchorMacro_w.tD;
                    } else {
                        enumC0074w = b ? AnchorMacro_w.gW : AnchorMacro_w.Dw;
                    }
                    this.kv = enumC0074w;
                    bq(hit);
                }
                break;
            case 1:
                if (!bt()) {
                    this.vd = 0;
                    this.cD = 0;
                    this.kv = BlockUtil.xp(hit.getBlockPos()) ? AnchorMacro_w.gW : AnchorMacro_w.Dw;
                    bq(hit);
                } else {
                    FindItemResult c = InvUtils.find(stack -> {
                        return stack.isOf(Items.TOTEM_OF_UNDYING);
                    }, 0, 39);
                    if (!c.found()) {
                        this.vd = 0;
                        this.cD = 0;
                        this.kv = BlockUtil.xp(hit.getBlockPos()) ? AnchorMacro_w.gW : AnchorMacro_w.Dw;
                    } else if (!this.cD) {
                        this.cD = 1;
                    } else {
                        this.cD = 0;
                        InvUtils.move().from(c.slot()).to(((Integer) this.pr.get()).intValue() - 1);
                    }
                }
                break;
            case 2:
                if (bt()) {
                    this.kv = AnchorMacro_w.tD;
                    bq(hit);
                    break;
                } else if (hit.getBlockPos().getY() != this.mc.player.getBlockPos().getY()) {
                    this.vd = 0;
                    this.kv = AnchorMacro_w.ob;
                    bq(hit);
                    break;
                } else if (!((Boolean) this.np.get()).booleanValue()) {
                    this.vd = 0;
                    this.kv = AnchorMacro_w.ob;
                    bq(hit);
                    break;
                } else {
                    int i = this.vd;
                    this.vd = i + 1L;
                    if (i >= Math.round(((Double) this.FC.get()).doubleValue())) {
                        this.vd = 0;
                        bx(hit.getBlockPos(), () -> {
                            br(hit);
                        });
                        this.kv = AnchorMacro_w.ob;
                        if (Math.round(((Double) this.FC.get()).doubleValue()) <= 0L) {
                            bq(hit);
                            break;
                        }
                    }
                }
                break;
            case 3:
                if (!this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
                    int i2 = this.vd;
                    this.vd = i3;
                    if (i2 >= Math.round(((Double) this.DM.get()).doubleValue())) {
                        this.vd = 0;
                        Item[] class_1792VarArr = new Item[1];
                        class_1792VarArr[0] = Items.GLOWSTONE;
                        FindItemResult d = InvUtils.findInHotbar(class_1792VarArr);
                        if (!d.found()) {
                            bm();
                        } else {
                            bu(d.slot());
                            if (Math.round(((Double) this.DM.get()).doubleValue()) > 0L) {
                                this.kv = AnchorMacro_w.ml;
                            }
                        }
                        break;
                    }
                }
                this.vd = 0;
                this.kv = AnchorMacro_w.ml;
                bq(hit);
                break;
            case 4:
                int i3 = this.vd;
                this.vd = i4L;
                if (i3 >= Math.round(((Double) this.TreeFarm_ca.get()).doubleValue())) {
                    this.vd = 0;
                    bx(hit.getBlockPos(), () -> {
                        BlockUtil.xr(hit, 1);
                        this.mc.player.swingHand(Hand.MAIN_HAND);
                    });
                    this.xT = 0;
                    this.kv = AnchorMacro_w.gW;
                    break;
                }
                break;
            case 5:
                if (!BlockUtil.xp(hit.getBlockPos())) {
                    int i4 = this.xT + 1L;
                    this.xT = i4;
                    if (i4 > 5L) {
                        this.xT = 0;
                        bm();
                    }
                } else {
                    this.xT = 0;
                    if (bt()) {
                        Item[] class_1792VarArr2 = new Item[1];
                        class_1792VarArr2[0] = Items.TOTEM_OF_UNDYING;
                        if (InvUtils.find(class_1792VarArr2).found()) {
                            this.kv = AnchorMacro_w.tD;
                            bq(hit);
                        }
                    }
                    int e = ((Integer) this.pr.get()).intValue() - 1L;
                    if (VersionUtil.ax(this.mc.player) != e) {
                        int i5 = this.vd;
                        this.vd = i6L;
                        if (i5 >= Math.round(((Double) this.DM.get()).doubleValue())) {
                            this.vd = 0;
                            bx(hit.getBlockPos(), () -> {
                                bu(e);
                            });
                            if (Math.round(((Double) this.DM.get()).doubleValue()) > 0L) {
                                this.kv = AnchorMacro_w.mK;
                            }
                            break;
                        }
                    }
                    this.vd = 0;
                    this.kv = AnchorMacro_w.mK;
                    bq(hit);
                }
                break;
            case 6:
                if (!BlockUtil.xp(hit.getBlockPos())) {
                    bm();
                    break;
                } else {
                    int i6 = this.vd;
                    this.vd = i7;
                    if (i6 >= Math.round(((Double) this.BA.get()).doubleValue())) {
                        this.vd = 0;
                        bx(hit.getBlockPos(), () -> {
                            BlockUtil.xr(hit, 1);
                            this.mc.player.swingHand(Hand.MAIN_HAND);
                        });
                        this.vd = 0;
                        this.xT = 0;
                        if (((Boolean) this.DG.get()).booleanValue()) {
                            this.kv = AnchorMacro_w.ej;
                        } else {
                            int f = bo();
                            if (f != -1L) {
                                bu(f);
                            }
                            this.lk = null;
                            this.kv = AnchorMacro_w.ph;
                        }
                        break;
                    }
                }
                break;
            case 7:
                if (this.mc.world.getBlockState(hit.getBlockPos()).getBlock() == Blocks.RESPAWN_ANCHOR) {
                    int i7 = this.xT + 1L;
                    this.xT = i7;
                    if (i7 > 10L) {
                        this.xT = 0;
                        bm();
                    }
                    break;
                } else {
                    this.xT = 0;
                    int i8 = this.vd;
                    this.vd = i9L;
                    if (i8 >= Math.round(((Double) this.qz.get()).doubleValue())) {
                        this.vd = 0;
                        int g = bo();
                        if (g == -1) {
                            bm();
                        } else {
                            int h = VersionUtil.ax(this.mc.player);
                            bx(hit.getBlockPos(), () -> {
                                bu(g);
                                BlockUtil.xr(hit, 1);
                                this.mc.player.swingHand(Hand.MAIN_HAND);
                                bu(h);
                            });
                            this.vd = 0;
                            this.xT = 0;
                            this.kv = AnchorMacro_w.ph;
                            if (Math.round(((Double) this.qz.get()).doubleValue()) == 0L) {
                                bq(hit);
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void br(BlockHitResult anchorHit) {
        List<BlockPos> j = bs(anchorHit.getBlockPos());
        int k = bp();
        if (k == -1L) {
            return;
        }
        int l = VersionUtil.ax(this.mc.player);
        bu(k);
        Direction[] m = new Direction[6];
        m[0] = Direction.DOWN;
        m[1] = Direction.NORTH;
        m[2] = Direction.SOUTH;
        m[3] = Direction.EAST;
        m[4] = Direction.WEST;
        m[5] = Direction.UP;
        for (BlockPos h : j) {
            if (this.mc.world.getBlockState(h).isReplaceable()) {
                Direction c = null;
                BlockPos d = null;
                int length = m.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Direction b = m[i];
                    BlockPos a = h.offset(b);
                    if (this.mc.world.getBlockState(a).isReplaceable()) {
                        i++;
                    } else {
                        c = b;
                        d = a;
                        break;
                    }
                }
                if (c != null) {
                    Direction e = c.getOpposite();
                    Vec3d f = Vec3d.ofCenter(d).add(Vec3d.of(e.getVector()).multiply(0.5d));
                    BlockHitResult g = new BlockHitResult(f, e, d, 0);
                    BlockUtil.xr(g, 1);
                }
            }
        }
        bu(l);
    }

    private List<BlockPos> bs(BlockPos anchorPos) {
        BlockPos b = this.mc.player.getBlockPos();
        int c = anchorPos.getX() - b.getX();
        int d = anchorPos.getZ() - b.getZ();
        int e = Integer.compare(c, 0);
        int f = Integer.compare(d, 0);
        List<BlockPos> g = new ArrayList<>();
        int i = e != 0 ? 1: 0;
        int i2 = f != 0 ? 1: 0;
        if (i != 0 && i2 != 0) {
            g.add(anchorPos.add(-e, 0, -f));
        } else if (i != 0) {
            g.add(anchorPos.add(-e, 0, 0));
        } else if (i2 != 0) {
            g.add(anchorPos.add(0, 0, -f));
        } else {
            g.add(anchorPos.add(0, 0, -1));
        }
        return g;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    private boolean bt() {
        return !((Boolean) this.pC.get()).booleanValue() ? 0: this.mc.player.getInventory().getStack(((Integer) this.pr.get()).intValue() - 1L).isOf(Items.TOTEM_OF_UNDYING) ? 0: InvUtils.find(stack -> {
            return stack.isOf(Items.TOTEM_OF_UNDYING);
        }, 0, 39).found();
    }

    private void bu(int slot) {
        this.mc.player.getInventory().setSelectedSlot(slot);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(slot));
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v41, types: [boolean, int] */
    private boolean bv() {
        return ((((this.mc.player.getMainHandStack().getItem().getComponents().contains(DataComponentTypes.FOOD) || this.mc.player.getOffHandStack().getItem().getComponents().contains(DataComponentTypes.FOOD)) ? 1: 0) == 0 && (((this.mc.player.getMainHandStack().getItem() instanceof ShieldItem) || (this.mc.player.getOffHandStack().getItem() instanceof ShieldItem)) ? 1: 0) == 0) || (GLFW.glfwGetMouseButton(this.mc.getWindow().getHandle(), 1) == 1L? 1: 0) == 0) ? 0: 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BlockHitResult bw(BlockPos pos) {
        BlockHitResult class_3965Var = this.mc.crosshairTarget;
        if (class_3965Var instanceof BlockHitResult) {
            BlockHitResult a = class_3965Var;
            if (a.getBlockPos().equals(pos)) {
                return a;
            }
        }
        Vec3d c = Vec3d.ofCenter(pos);
        return new BlockHitResult(c, Direction.UP, pos, 0);
    }

    private void bx(BlockPos pos, Runnable action) {
        if (!((Boolean) this.hm.get()).booleanValue()) {
            action.run();
            return;
        }
        Vec3d c = new Vec3d(((double) pos.getX()) + 0.5d, ((double) pos.getY()) + 1.0d, ((double) pos.getZ()) + 0.5d);
        float d = (float) Rotations.getYaw(c);
        float e = (float) Rotations.getPitch(c);
        if (((Boolean) this.CH.get()).booleanValue()) {
            Rotations.rotate(d, e, 0, action);
            return;
        }
        this.mc.player.setYaw(d);
        this.mc.player.setPitch(e);
        Rotations.rotate(d, e, 0, action);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v39, types: [boolean, int] */
    private boolean by() {
        if (this.mc.world == null) {
            return 0;
        }
        for (PlayerEntity a : this.mc.world.getPlayers()) {
            if (a != this.mc.player && (a.isDead() || a.getHealth() <= 0.0f)) {
                if (!this.TreeFarm.contains(a)) {
                    this.TreeFarm.add(a);
                    return 1;
                }
            }
        }
        this.TreeFarm.removeIf(p -> {
            return (p.isDead() || p.getHealth() <= 0.0f) ? 0: 1;
        });
        return 0;
    }
}
