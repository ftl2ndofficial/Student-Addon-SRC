package com.student.addon;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.network.ClientPlayerEntity;

/* JADX INFO: compiled from: SpawnerProtect.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerProtect.class */
public class SpawnerProtect extends Module {
    private final SettingGroup qA;
    private final Setting<Integer> vc;
    private final Setting<Boolean> tN;
    private final Setting<List<String>> mT;
    private final Setting<Boolean> jJ;
    private final Setting<Double> yU;
    private final Setting<Double> fc;
    private final Setting<List<Item>> po;
    private final Setting<List<Item>> fn;
    private final Setting<Boolean> yP;
    private final Setting<Boolean> fx;
    private final Setting<Integer> Ew;
    private SpawnerProtect_bI Ai;
    private final List<BlockPos> xp;
    private int gm;
    private int wR;
    private int lG;
    private static final int wj = 5;
    private BlockPos ox;
    private int rP;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v44, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v89, types: [boolean, int] */
    public SpawnerProtect() {
        super(StudentAddon_o.fQ, "spawner-protect", "Protects spawners from unknown players.");
        this.qA = this.settings.getDefaultGroup();
        this.vc = this.qA.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("spawner-range")).description("Range to scan for spawners around player.")).defaultValue(Integer.valueOf(16))).range(1, 50).sliderRange(1, 50).build());
        this.tN = this.qA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-disconnect")).description("Disconnect when finished.")).defaultValue(Boolean.valueOf(1))).build());
        this.mT = this.qA.add(((StringListSetting.Builder) ((StringListSetting.Builder) new StringListSetting.Builder().name("whitelist")).description("Players allowed nearby.")).build());
        this.jJ = this.qA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("proximity-skip")).description("Skip mining if an unknown player is within proximity range.")).defaultValue(Boolean.valueOf(0L))).build());
        this.yU = this.qA.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("proximity-range")).description("If proximity-skip ON: skip mining if player is within this range.")).defaultValue(20.0d).range(1.0d, 100.0d).sliderRange(1.0d, 100.0d).build());
        this.fc = this.qA.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("loot-range")).description("Range to pick up items (blocks).")).defaultValue(6.0d).range(1.0d, 20.0d).sliderRange(1.0d, 20.0d).build());
        this.po = this.qA.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("store-items")).description("Only these items will be moved into Ender Chest.")).build());
        this.fn = this.qA.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("drop-items")).description("Items to drop while looting.")).build());
        this.yP = this.qA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-loot")).description("Enable item looting.")).defaultValue(Boolean.valueOf(1))).build());
        this.fx = this.qA.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-store")).description("Enable storing items into Ender Chest.")).defaultValue(Boolean.valueOf(1L))).build());
        this.Ew = this.qA.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("ender-chest-range")).description("Range to search for Ender Chest. 0 = skip store.")).defaultValue(Integer.valueOf(16))).range(0, 50).sliderRange(0, 50).build());
        this.Ai = SpawnerProtect_bI.yT;
        this.xp = new ArrayList();
        this.gm = 0;
        this.wR = 0;
        this.lG = 0;
        this.ox = null;
        this.rP = 0;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.Ai = SpawnerProtect_bI.yT;
        this.wR = 0;
        this.xp.clear();
        this.gm = 0;
        this.lG = 0;
        this.ox = null;
        this.rP = 0;
    }

    public void onDeactivate() {
        tn();
    }

    @EventHandler
    private void tb(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.Ai == SpawnerProtect_bI.oZ && this.mc.currentScreen != null && this.wR < 3) {
            this.mc.player.closeScreen();
            this.wR += 1;
        }
        if (this.Ai == SpawnerProtect_bI.oZ) {
            tf();
            return;
        }
        if (this.Ai == SpawnerProtect_bI.W) {
            th();
            return;
        }
        int i = this.rP;
        this.rP = i + 1;
        if (i < 20) {
            return;
        }
        this.rP = 0;
        if (this.Ai == SpawnerProtect_bI.yT) {
            if (tc()) {
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeScreen();
                }
                this.Ai = SpawnerProtect_bI.Ar;
            } else {
                return;
            }
        }
        switch (this.Ai.ordinal()) {
            case 1:
                te();
                break;
            case 4:
                ti();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    private boolean tc() {
        if (this.mc.player == null || this.mc.world == null) {
            return 0;
        }
        for (ClientPlayerEntity class_746Var : this.mc.world.getPlayers()) {
            if (class_746Var != this.mc.player && !((List) this.mT.get()).contains(class_746Var.getGameProfile().name())) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    private boolean td() {
        if (this.mc.player == null || this.mc.world == null) {
            return 0;
        }
        for (ClientPlayerEntity class_746Var : this.mc.world.getPlayers()) {
            if (class_746Var != this.mc.player && !((List) this.mT.get()).contains(class_746Var.getGameProfile().name()) && class_746Var.distanceTo(this.mc.player) <= ((Double) this.yU.get()).doubleValue()) {
                return 1;
            }
        }
        return 0;
    }

    private void te() {
        this.xp.clear();
        this.gm = 0;
        this.ox = null;
        BlockPos d = this.mc.player.getBlockPos();
        int e = ((Integer) this.vc.get()).intValue();
        double f = Double.MAX_VALUE;
        for (BlockPos c : BlockPos.iterate(d.add(-e, -e, -e), d.add(e, e, e))) {
            if (this.mc.world.getChunkManager().isChunkLoaded(c.getX() >> 4L, c.getZ() >> 4L)) {
                if (this.mc.world.getBlockState(c).getBlock() == Blocks.SPAWNER) {
                    this.xp.add(c.toImmutable());
                }
                if (this.mc.world.getBlockState(c).getBlock() == Blocks.ENDER_CHEST) {
                    double a = ((Integer) this.Ew.get()).intValue() * ((Integer) this.Ew.get()).intValue();
                    double b = c.getSquaredDistance(this.mc.player.getEntityPos());
                    if (b <= a && b < f) {
                        f = b;
                        this.ox = c.toImmutable();
                    }
                }
            }
        }
        this.xp.sort(Comparator.comparingDouble(pos -> {
            return pos.getSquaredDistance(this.mc.player.getEntityPos());
        }));
        if (!this.xp.isEmpty()) {
            this.lG = 0;
            if (((Boolean) this.jJ.get()).booleanValue() && td()) {
                this.Ai = ((Boolean) this.yP.get()).booleanValue() ? SpawnerProtect_bI.W : SpawnerProtect_bI.nm;
            } else {
                this.Ai = SpawnerProtect_bI.oZ;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v40, types: [boolean, int] */
    private void tf() {
        if (((Boolean) this.jJ.get()).booleanValue() && td()) {
            tn();
            this.Ai = ((Boolean) this.yP.get()).booleanValue() ? SpawnerProtect_bI.W : SpawnerProtect_bI.nm;
            return;
        }
        if (this.gm >= this.xp.size()) {
            te();
            if (this.xp.isEmpty()) {
                this.lG += 1;
                if (this.lG < 5) {
                    return;
                }
                tm();
                this.mc.options.sneakKey.setPressed(0);
                this.Ai = ((Boolean) this.yP.get()).booleanValue() ? SpawnerProtect_bI.W : SpawnerProtect_bI.nm;
                return;
            }
            this.lG = 0;
            this.gm = 0;
            return;
        }
        BlockPos a = this.xp.get(this.gm);
        if (!this.mc.world.isChunkLoaded(a)) {
            this.gm += 1;
            return;
        }
        if (this.mc.player.squaredDistanceTo(Vec3d.ofCenter(a)) > 20.0d) {
            tl(a);
            return;
        }
        this.mc.options.sneakKey.setPressed(1);
        tk();
        to(a);
        this.mc.interactionManager.updateBlockBreakingProgress(a, tg(a));
        this.mc.player.swingHand(Hand.MAIN_HAND);
        if (this.mc.world.getBlockState(a).isAir()) {
            this.gm += 1;
            tm();
        }
    }

    private Direction tg(BlockPos pos) {
        Vec3d b = this.mc.player.getEyePos();
        Vec3d c = Vec3d.ofCenter(pos);
        Vec3d d = b.subtract(c);
        double e = Math.abs(d.x);
        double f = Math.abs(d.y);
        double g = Math.abs(d.z);
        return (f < e || f < g) ? e >= g ? d.x > 0.0d ? Direction.EAST : Direction.WEST : d.z > 0.0d ? Direction.SOUTH : Direction.NORTH : d.y > 0.0d ? Direction.UP : Direction.DOWN;
    }

    /* JADX WARN: Type inference failed for: r1v42, types: [boolean, int] */
    private void th() {
        this.mc.player.closeScreen();
        double h = ((Double) this.fc.get()).doubleValue();
        ItemEntity i = null;
        double j = Double.MAX_VALUE;
        for (Entity c : this.mc.world.getEntities()) {
            if (c instanceof ItemEntity) {
                ItemEntity b = (ItemEntity) c;
                if (((List) this.po.get()).contains(b.getStack().getItem())) {
                    double a = b.getEntityPos().distanceTo(this.mc.player.getEntityPos());
                    if (a < h && a < j) {
                        j = a;
                        i = b;
                    }
                }
            }
        }
        if (i == null) {
            tm();
            this.Ai = SpawnerProtect_bI.nm;
            return;
        }
        if (j > 2.5d) {
            to(i.getBlockPos());
            this.mc.options.forwardKey.setPressed(1);
            return;
        }
        tm();
        for (int g = 0; g < this.mc.player.getInventory().size(); g++) {
            ItemStack e = this.mc.player.getInventory().getStack(g);
            if (!e.isEmpty() && ((List) this.fn.get()).contains(e.getItem())) {
                int f = -1;
                int d = 0;
                while (true) {
                    if (d >= this.mc.player.currentScreenHandler.slots.size()) {
                        break;
                    }
                    if (((Slot) this.mc.player.currentScreenHandler.slots.get(d)).inventory != this.mc.player.getInventory() || ((Slot) this.mc.player.currentScreenHandler.slots.get(d)).getIndex() != g) {
                        d++;
                    } else {
                        f = d;
                        break;
                    }
                }
                if (f != -1L) {
                    this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, f, 1, SlotActionType.THROW, this.mc.player);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    private void ti() {
        if (!((Boolean) this.fx.get()).booleanValue() || this.ox == null) {
            if (((Boolean) this.tN.get()).booleanValue()) {
                this.mc.player.networkHandler.getConnection().disconnect(Text.literal("SpawnerProtect: No Ender Chest found"));
                toggle();
                return;
            } else {
                tj();
                return;
            }
        }
        if (this.mc.player.squaredDistanceTo(Vec3d.ofCenter(this.ox)) > 16.0d) {
            tl(this.ox);
            return;
        }
        to(this.ox);
        tm();
        if (!(this.mc.player.currentScreenHandler instanceof GenericContainerScreenHandler)) {
            this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(this.ox), Direction.UP, this.ox, 0));
            return;
        }
        GenericContainerScreenHandler e = this.mc.player.currentScreenHandler;
        int f = e.getRows() * 9;
        for (int b = f; b < e.slots.size(); b++) {
            if (e.getSlot(b).hasStack()) {
                ItemStack a = e.getSlot(b).getStack();
                if (((List) this.po.get()).contains(a.getItem())) {
                    this.mc.interactionManager.clickSlot(e.syncId, b, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                }
            }
        }
        for (int d = 0; d < f; d++) {
            if (e.getSlot(d).hasStack() && e.getSlot(d).inventory == this.mc.player.getInventory()) {
                ItemStack c = e.getSlot(d).getStack();
                if (((List) this.po.get()).contains(c.getItem())) {
                    this.mc.interactionManager.clickSlot(e.syncId, d, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                }
            }
        }
        this.mc.player.closeScreen();
        tj();
    }

    private void tj() {
        if (((Boolean) this.tN.get()).booleanValue()) {
            this.mc.player.networkHandler.getConnection().disconnect(Text.literal("SpawnerProtect"));
        }
        toggle();
    }

    private void tk() {
        for (int b = 0; b < 9; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.isIn(ItemTags.PICKAXES)) {
                this.mc.player.getInventory().setSelectedSlot(b);
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    private void tl(BlockPos pos) {
        to(pos);
        this.mc.options.forwardKey.setPressed(1);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    private void tm() {
        this.mc.options.forwardKey.setPressed(0);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    private void tn() {
        tm();
        this.mc.options.sneakKey.setPressed(0);
        if (this.mc.interactionManager != null) {
            this.mc.interactionManager.cancelBlockBreaking();
        }
    }

    private void to(BlockPos pos) {
        Vec3d b = this.mc.player.getEyePos();
        Vec3d c = Vec3d.ofCenter(pos);
        Vec3d d = c.subtract(b);
        double e = Math.toDegrees(Math.atan2(-d.x, d.z));
        double f = Math.toDegrees(-Math.asin(d.y / d.length()));
        this.mc.player.setYaw((float) e);
        this.mc.player.setPitch((float) f);
    }
}
