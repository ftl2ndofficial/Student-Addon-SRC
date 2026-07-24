package com.student.addon;

import com.student.addon.mixin.IHandledScreen;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BlockListSetting;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.block.ChestBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.block.enums.ChestType;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.HandledScreen;

/* JADX INFO: compiled from: StealItems.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:StealItems.class */
public class StealItems extends Module {
    private final SettingGroup jp;
    private final SettingGroup ni;
    private final Setting<Boolean> FR;
    private final Setting<Boolean> iR;
    private final Setting<Keybind> iB;
    private final Setting<Boolean> yw;
    private final Setting<Boolean> Gf;
    private final Setting<Boolean> eF;
    private final Setting<StealItems_bL> cg;
    private final Setting<Boolean> zm;
    private final Setting<List<Item>> pw;
    private final Setting<Boolean> oz;
    private final Setting<Double> sT;
    private final Setting<List<Block>> dC;
    private final Setting<Integer> at;
    private boolean sz;
    private int yn;
    private int sS;
    private final Set<BlockPos> lY;
    private BlockPos an;
    private int Do;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v49, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v103, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v44, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v54, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v64, types: [boolean, int] */
    public StealItems() {
        super(StudentAddon_o.ql, "steal-items", "Steals items from open GUI.");
        this.jp = this.settings.getDefaultGroup();
        this.ni = this.settings.createGroup("Rotation");
        this.FR = this.ni.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate toward chest before opening.")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup = this.ni;
        BoolSetting.Builder builder = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotate")).description("Send rotation packet only, no visual change.")).defaultValue(Boolean.valueOf(0));
        Setting<Boolean> setting = this.FR;
        Objects.requireNonNull(setting);
        this.iR = settingGroup.add(((BoolSetting.Builder) builder.visible(setting::get)).build());
        this.iB = this.jp.add(((KeybindSetting.Builder) ((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("steal-key")).description("Nhan phim nay de steal.")).defaultValue(Keybind.none())).build());
        this.yw = this.jp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto")).description("Tu dong steal lien tuc.")).defaultValue(Boolean.valueOf(0L))).build());
        this.Gf = this.jp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("move-hotbar")).description("Also move items from hotbar slots.")).defaultValue(Boolean.valueOf(0L))).build());
        this.eF = this.jp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("filter-mode")).description("Auto take/drop specific items from opened container.")).defaultValue(Boolean.valueOf(0L))).build());
        SettingGroup settingGroup2 = this.jp;
        EnumSetting.Builder builder2 = (EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("action")).description("Take or drop matched items.")).defaultValue(StealItems_bL.vV);
        Setting<Boolean> setting2 = this.eF;
        Objects.requireNonNull(setting2);
        this.cg = settingGroup2.add(((EnumSetting.Builder) builder2.visible(setting2::get)).build());
        SettingGroup settingGroup3 = this.jp;
        BoolSetting.Builder builder3 = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("all")).description("Apply to all items in container, ignore item list.")).defaultValue(Boolean.valueOf(0));
        Setting<Boolean> setting3 = this.eF;
        Objects.requireNonNull(setting3);
        this.zm = settingGroup3.add(((BoolSetting.Builder) builder3.visible(setting3::get)).build());
        this.pw = this.jp.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) ((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("items")).description("Items to take/drop.")).defaultValue(new ArrayList())).visible(() -> {
            return (!((Boolean) this.eF.get()).booleanValue() || ((Boolean) this.zm.get()).booleanValue()) ? 0: 1;
        })).build());
        this.oz = this.jp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-open")).description("Automatically open nearby chests/barrels/shulkers.")).defaultValue(Boolean.valueOf(0L))).build());
        this.sT = this.jp.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("open-range")).description("Search range for containers.")).defaultValue(4.0d).min(1.0d).max(8.0d).sliderMax(8.0d).build());
        SettingGroup settingGroup4 = this.jp;
        BlockListSetting.Builder builder4 = (BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("container-blocks")).description("Block types to auto-open.");
        Block[] class_2248VarArr = new Block[4];
        class_2248VarArr[0] = Blocks.CHEST;
        class_2248VarArr[1] = Blocks.TRAPPED_CHEST;
        class_2248VarArr[2] = Blocks.BARREL;
        class_2248VarArr[3] = Blocks.SHULKER_BOX;
        this.dC = settingGroup4.add(((BlockListSetting.Builder) builder4.defaultValue(Arrays.asList(class_2248VarArr))).build());
        this.at = this.jp.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("open-delay")).description("Ticks delay between opening each container.")).defaultValue(Integer.valueOf(2))).min(0).max(20).sliderMax(20).build());
        this.sz = 0;
        this.yn = 0;
        this.sS = 0;
        this.lY = new HashSet();
        this.an = null;
        this.Do = 0;
    }

    public void onDeactivate() {
        this.lY.clear();
        this.an = null;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.lY.clear();
        this.yn = 0;
        this.an = null;
        this.sS = 0;
        this.Do = 0;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    @EventHandler
    private void tB(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        HandledScreen<?> class_465Var = this.mc.currentScreen;
        if (!(class_465Var instanceof HandledScreen)) {
            if (((Boolean) this.oz.get()).booleanValue()) {
                if (this.an != null) {
                    if (this.Do > 0) {
                        this.Do -= 1;
                        return;
                    }
                    this.an = null;
                }
                if (this.yn <= 0) {
                    tD();
                    return;
                } else {
                    this.yn -= 1;
                    return;
                }
            }
            return;
        }
        HandledScreen<?> h = class_465Var;
        if (((Boolean) this.oz.get()).booleanValue() && this.an != null) {
            this.lY.add(this.an);
            BlockState d = this.mc.world.getBlockState(this.an);
            Block e = d.getBlock();
            if (e == Blocks.CHEST || e == Blocks.TRAPPED_CHEST) {
                ChestType b = d.get(ChestBlock.CHEST_TYPE);
                Direction c = d.get(ChestBlock.FACING);
                if (b == ChestType.LEFT) {
                    this.lY.add(this.an.offset(c.rotateYClockwise()).toImmutable());
                } else if (b == ChestType.RIGHT) {
                    this.lY.add(this.an.offset(c.rotateYCounterclockwise()).toImmutable());
                }
            }
            this.an = null;
        }
        ScreenHandler i = h.getScreenHandler();
        if (i instanceof PlayerScreenHandler) {
            return;
        }
        IHandledScreen j = (IHandledScreen) h;
        if (((Boolean) this.eF.get()).booleanValue()) {
            if (this.sS > 0) {
                this.sS -= 1;
                if (this.sS != 0 || !((Boolean) this.oz.get()).booleanValue()) {
                    return;
                }
                this.mc.player.closeHandledScreen();
                return;
            }
            boolean f = tC(i);
            if (!((Boolean) this.oz.get()).booleanValue() || f) {
                return;
            }
            this.sS = 3;
            return;
        }
        if (((Boolean) this.yw.get()).booleanValue()) {
            tE(i, j);
            return;
        }
        boolean k = ((Keybind) this.iB.get()).isPressed();
        if (!k) {
            this.sz = 0;
        } else {
            if (this.sz) {
                return;
            }
            this.sz = 1;
            tE(i, j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean tC(ScreenHandler handler) {
        int f = handler.slots.size();
        int g = f - 36L;
        int i = 0;
        for (int d = 0; d < g; d++) {
            Slot a = (Slot) handler.slots.get(d);
            ItemStack b = a.getStack();
            if (!b.isEmpty()) {
                if (((((Boolean) this.zm.get()).booleanValue() || ((List) this.pw.get()).contains(b.getItem())) ? 1: 0) != 0) {
                    i = 1;
                    if (this.TunnelFinderBase.get() == StealItems_bL.vV) {
                        this.mc.interactionManager.clickSlot(handler.syncId, d, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                    } else {
                        this.mc.interactionManager.clickSlot(handler.syncId, d, 1, SlotActionType.THROW, this.mc.player);
                    }
                }
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void tD() {
        BlockPos m = this.mc.player.getBlockPos();
        int n = (int) Math.ceil(((Double) this.sT.get()).doubleValue());
        BlockPos o = null;
        double p = Double.MAX_VALUE;
        for (BlockPos j : BlockPos.iterate(m.add(-n, -n, -n), m.add(n, n, n))) {
            BlockState f = this.mc.world.getBlockState(j);
            Block g = f.getBlock();
            if (((List) this.dC.get()).contains(g)) {
                double h = this.mc.player.getEntityPos().squaredDistanceTo(((double) j.getX()) + 0.5d, ((double) j.getY()) + 0.5d, ((double) j.getZ()) + 0.5d);
                if (h <= ((Double) this.sT.get()).doubleValue() * ((Double) this.sT.get()).doubleValue()) {
                    BlockPos i = j.toImmutable();
                    if (g == Blocks.CHEST || g == Blocks.TRAPPED_CHEST) {
                        ChestType e = f.get(ChestBlock.CHEST_TYPE);
                        if (e == ChestType.LEFT) {
                            Direction a = f.get(ChestBlock.FACING);
                            BlockPos b = i.offset(a.rotateYClockwise());
                            if (b.compareTo(i) < 0) {
                                i = b.toImmutable();
                            }
                        } else if (e == ChestType.RIGHT) {
                            Direction c = f.get(ChestBlock.FACING);
                            BlockPos d = i.offset(c.rotateYCounterclockwise());
                            if (d.compareTo(i) < 0) {
                                i = d.toImmutable();
                            }
                        }
                    }
                    if (!this.lY.contains(i) && h < p) {
                        p = h;
                        o = i;
                    }
                }
            }
        }
        if (o == null) {
            return;
        }
        Vec3d q = new Vec3d(((double) o.getX()) + 0.5d, ((double) o.getY()) + 0.5d, ((double) o.getZ()) + 0.5d);
        if (((Boolean) this.FR.get()).booleanValue()) {
            float k = (float) Rotations.getYaw(q);
            float l = (float) Rotations.getPitch(q);
            if (((Boolean) this.iR.get()).booleanValue()) {
                Rotations.rotate(k, l, 0, (Runnable) null);
            } else {
                this.mc.player.setYaw(k);
                this.mc.player.setPitch(l);
                Rotations.rotate(k, l, 0, (Runnable) null);
            }
        }
        BlockHitResult r = new BlockHitResult(q, Direction.UP, o, 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, r);
        this.an = o;
        this.Do = 5;
        this.yn = ((Integer) this.at.get()).intValue();
    }

    private void tE(ScreenHandler handler, IHandledScreen hs) {
        int i;
        double h = (this.mc.mouse.getX() * ((double) this.mc.getWindow().getScaledWidth())) / ((double) this.mc.getWindow().getWidth());
        double i2 = (this.mc.mouse.getY() * ((double) this.mc.getWindow().getScaledHeight())) / ((double) this.mc.getWindow().getHeight());
        Slot j = hs.invokeGetSlotAt(h, i2);
        int k = handler.slots.size();
        int l = k - 36;
        if (j != null) {
            i = j.id < l ? 1: 0;
        } else {
            i = 1;
        }
        int e = 0;
        while (e < k) {
            Slot b = (Slot) handler.slots.get(e);
            ItemStack c = b.getStack();
            if (!c.isEmpty()) {
                if ((e < l ? 1: 0) == i && (i != 0 || ((Boolean) this.Gf.get()).booleanValue() || e < l + 27L)) {
                    this.mc.interactionManager.clickSlot(handler.syncId, e, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                }
            }
            e++;
        }
    }
}
