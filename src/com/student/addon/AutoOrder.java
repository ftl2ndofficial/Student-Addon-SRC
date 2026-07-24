package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;

/* JADX INFO: compiled from: AutoOrder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoOrder.class */
public class AutoOrder extends Module {
    private final SettingGroup iv;
    private final Setting<AutoOrder_P> ag;
    private final Setting<String> AW;
    private final Setting<Boolean> iK;
    private final Setting<Item> xI;
    private final Setting<Boolean> jB;
    private final Setting<Double> tq;
    private final Setting<Boolean> ED;
    private final Setting<Integer> bH;
    private int py;
    private int vz;
    private int Gl;
    private int hO;
    private int pS;
    private static final int ui = 200;
    private int Bj;
    private static CallSite ex(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "order ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean, int] */
    public AutoOrder() {
        super(StudentAddon_o.ql, "Auto-Order", "Automatically fulfills item orders.");
        this.iv = this.settings.getDefaultGroup();
        this.ag = this.iv.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode")).description("Search = duyệt trang, High Value = refresh và lấy item đắt nhất")).defaultValue(AutoOrder_P.tb)).build());
        this.AW = this.iv.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("order-name")).defaultValue(yA[6])).build());
        this.iK = this.iv.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("click-cauldron")).defaultValue(Boolean.valueOf(1L))).build());
        this.xI = this.iv.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item")).defaultValue(Items.AIR)).build());
        this.jB = this.iv.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("check-price")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup = this.iv;
        DoubleSetting.Builder builderSliderMax = ((DoubleSetting.Builder) new DoubleSetting.Builder().name("min-price")).defaultValue(500.0d).min(0.0d).sliderMax(100000.0d);
        Setting<Boolean> setting = this.jB;
        Objects.requireNonNull(setting);
        this.tq = settingGroup.add(((DoubleSetting.Builder) builderSliderMax.visible(setting::get)).build());
        this.ED = this.iv.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("loop")).defaultValue(Boolean.valueOf(0))).build());
        SettingGroup settingGroup2 = this.iv;
        IntSetting.Builder builderSliderMax2 = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("loop-count")).defaultValue(Integer.valueOf(0))).min(0).sliderMax(100);
        Setting<Boolean> setting2 = this.ED;
        Objects.requireNonNull(setting2);
        this.bH = settingGroup2.add(((IntSetting.Builder) builderSliderMax2.visible(setting2::get)).build());
        this.py = 0;
        this.vz = 0;
        this.Gl = 0;
        this.hO = 0;
        this.pS = -99;
        this.Bj = 0;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.py = -2;
        this.vz = 10;
        this.Gl = 0;
        this.hO = 0;
        this.pS = -99;
        this.Bj = 0;
    }

    public void onDeactivate() {
        this.py = 0;
        this.vz = 0;
        this.Gl = 0;
        this.hO = 0;
        this.Bj = 0;
    }

    private int en() {
        int iMethod_2959;
        if (this.mc.getNetworkHandler() == null) {
            return 5;
        }
        if (this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid()) != null) {
            iMethod_2959 = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid()).getLatency();
        } else {
            iMethod_2959 = 100;
        }
        int a = iMethod_2959;
        return a < 50L? 2: a < 100L? 3: a < 200? 5: a < 300L? 8: 12;
    }

    private void eo() {
        if (this.mc.player == null) {
            return;
        }
        this.mc.player.networkHandler.sendChatCommand((String) ex(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke((String) this.AW.get()) /* invoke-custom */);
    }

    private double ep(String text) {
        try {
            String d = text.trim();
            Matcher a = Pattern.compile("([0-9]+\\.?[0-9]*)([KkMmBb]?)").matcher(d);
            if (!a.find()) {
                return 0.0d;
            }
            double b = Double.parseDouble(a.group(1));
            String upperCase = a.group(2).toUpperCase();
            int i = -1;
            switch (upperCase.hashCode()) {
                case 66:
                    if (upperCase.equals("B")) {
                        i = 2;
                    }
                    break;
                case 75:
                    if (upperCase.equals("K")) {
                        i = 0;
                    }
                    break;
                case 77:
                    if (upperCase.equals("M")) {
                        i = 1;
                    }
                    break;
            }
            switch (i) {
                case 0:
                    return b * 1000.0d;
                case 1:
                    return b * 1000000.0d;
                case 2:
                    return b * 1.0E9d;
                default:
                    return b;
            }
        } catch (Exception e) {
            return 0.0d;
        }
    }

    private double eq(GenericContainerScreen screen, int slotIndex) {
        GenericContainerScreenHandler g = screen.getScreenHandler();
        if (slotIndex < 0 || slotIndex >= g.slots.size()) {
            return 0.0d;
        }
        ItemStack h = ((Slot) g.slots.get(slotIndex)).getStack();
        if (h.isEmpty()) {
            return 0.0d;
        }
        LoreComponent i = (LoreComponent) h.get(DataComponentTypes.LORE);
        if (i != null) {
            for (Text c : i.comp_2400()) {
                String b = c.getString();
                if (b.contains("$")) {
                    double a = ep(b.replace("$", yA[6]).trim());
                    if (a > 0.0d) {
                        return a;
                    }
                }
            }
        }
        String j = h.getName().getString();
        if (j.contains("$")) {
            double d = ep(j.replace("$", yA[6]).trim());
            if (d > 0.0d) {
                return d;
            }
            return 0.0d;
        }
        return 0.0d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v28, types: [boolean, int] */
    private boolean er(double price) {
        if (!((Boolean) this.jB.get()).booleanValue()) {
            return 1;
        }
        double b = ((Double) this.tq.get()).doubleValue();
        return b <= 0.0d ? 1: price >= b ? 1: 0;
    }

    private int es(GenericContainerScreen screen) {
        GenericContainerScreenHandler e = screen.getScreenHandler();
        for (int c = 0; c <= (44) && c < e.slots.size(); c++) {
            ItemStack a = ((Slot) e.slots.get(c)).getStack();
            if (!a.isEmpty() && (this.xI.get() == Items.AIR || a.getItem() == this.xI.get())) {
                double b = eq(screen, c);
                if (er(b)) {
                    return c;
                }
            }
        }
        return -1;
    }

    private int et(GenericContainerScreen screen) {
        GenericContainerScreenHandler e = screen.getScreenHandler();
        int f = -1;
        double g = -1.0d;
        for (int c = 0; c <= (44) && c < e.slots.size(); c++) {
            ItemStack a = ((Slot) e.slots.get(c)).getStack();
            if (!a.isEmpty() && (this.xI.get() == Items.AIR || a.getItem() == this.xI.get())) {
                double b = eq(screen, c);
                if (er(b) && b > g) {
                    g = b;
                    f = c;
                }
            }
        }
        return f;
    }

    private void eu() {
        this.Gl += 1;
        if (!((Boolean) this.ED.get()).booleanValue()) {
            toggle();
        } else if (((Integer) this.SpawnerOrder.get()).intValue() > 0 && this.Gl >= ((Integer) this.SpawnerOrder.get()).intValue()) {
            toggle();
        } else {
            this.py = -2;
            this.vz = en() * 3;
        }
    }

    private void ev(GenericContainerScreen screen) {
        GenericContainerScreenHandler c = screen.getScreenHandler();
        if (this.ag.get() == AutoOrder_P.t) {
            int a = et(screen);
            if (a != -1) {
                this.mc.interactionManager.clickSlot(c.syncId, a, 0, SlotActionType.PICKUP, this.mc.player);
                this.py = 2;
                this.vz = en();
                return;
            } else {
                if (49L< c.slots.size()) {
                    this.mc.interactionManager.clickSlot(c.syncId, 49, 0, SlotActionType.PICKUP, this.mc.player);
                }
                this.vz = en() * 4;
                return;
            }
        }
        int d = es(screen);
        if (d != -1L) {
            this.Bj = 0;
            this.mc.interactionManager.clickSlot(c.syncId, d, 0, SlotActionType.PICKUP, this.mc.player);
            this.py = 2;
            this.vz = en();
            return;
        }
        if (c.slots.size() > (53) && !((Slot) c.slots.get(53)).getStack().isEmpty()) {
            this.Bj += 1;
            if (this.Bj > 10) {
                this.Bj = 0;
                toggle();
                return;
            } else {
                this.mc.interactionManager.clickSlot(c.syncId, 53, 0, SlotActionType.PICKUP, this.mc.player);
                this.vz = en() * 6;
                return;
            }
        }
        toggle();
    }

    @EventHandler
    private void ew(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.py != this.pS) {
            this.pS = this.py;
            this.hO = 0;
        } else {
            this.hO += 1;
            if (this.hO >= 200) {
                this.hO = 0;
                this.py = -2;
                this.vz = en() * 3;
                if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.mc.player.closeHandledScreen();
                    return;
                }
                return;
            }
        }
        if (this.vz > 0) {
            this.vz -= 1;
            return;
        }
        if (this.py == -2) {
            eo();
            this.py = -1;
            this.vz = en() * 3;
            return;
        }
        if (this.py == -1L) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
                this.py = 0;
                this.vz = en();
                return;
            }
            return;
        }
        if (this.py == 10L) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
                this.Bj = 0;
                this.py = 1;
                this.vz = en();
                return;
            }
            return;
        }
        if (this.py == 4L) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
                this.py = 5;
                this.vz = en();
                return;
            }
            return;
        }
        if (this.py == 6) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
                this.py = 3;
                this.vz = en();
                return;
            } else {
                this.vz = en();
                return;
            }
        }
        if (this.py == 7) {
            GenericContainerScreen class_476Var = this.mc.currentScreen;
            if (class_476Var instanceof GenericContainerScreen) {
                GenericContainerScreen d = class_476Var;
                GenericContainerScreenHandler c = d.getScreenHandler();
                for (int b = 0; b < c.slots.size(); b++) {
                    Slot a = (Slot) c.slots.get(b);
                    if (a.inventory == this.mc.player.getInventory() && !a.getStack().isEmpty() && (this.xI.get() == Items.AIR || a.getStack().getItem() == this.xI.get())) {
                        this.mc.interactionManager.clickSlot(c.syncId, b, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                    }
                }
                this.mc.player.closeHandledScreen();
                this.py = 4;
                this.vz = en() * 3L;
                return;
            }
            this.vz = en();
            return;
        }
        Screen class_437Var = this.mc.currentScreen;
        if (class_437Var instanceof GenericContainerScreen) {
            GenericContainerScreen m = (GenericContainerScreen) class_437Var;
            GenericContainerScreenHandler n = m.getScreenHandler();
            if (this.py == 0) {
                if (!((Boolean) this.iK.get()).booleanValue()) {
                    this.py = 1;
                    this.vz = en();
                    return;
                }
                for (int f = 0; f < n.slots.size(); f++) {
                    if (((Slot) n.slots.get(f)).getStack().getItem() == Items.CAULDRON) {
                        this.mc.interactionManager.clickSlot(n.syncId, f, 0, SlotActionType.PICKUP, this.mc.player);
                        this.mc.player.closeHandledScreen();
                        this.py = 10;
                        this.vz = en() * 3;
                        return;
                    }
                }
                return;
            }
            if (this.py == 1L) {
                ev(m);
                return;
            }
            if (this.py == 2) {
                this.mc.interactionManager.clickSlot(n.syncId, 1, 0, SlotActionType.PICKUP, this.mc.player);
                this.py = 3;
                this.vz = en();
                return;
            }
            if (this.py == 3) {
                int i = 0;
                for (int h = 0; h < n.slots.size(); h++) {
                    Slot g = (Slot) n.slots.get(h);
                    if (g.inventory == this.mc.player.getInventory() && !g.getStack().isEmpty() && (this.xI.get() == Items.AIR || g.getStack().getItem() == this.xI.get())) {
                        this.mc.interactionManager.clickSlot(n.syncId, h, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                        i = 1;
                    }
                }
                if (i != 0) {
                    this.py = 7;
                    this.vz = en() * 4;
                    return;
                } else {
                    this.mc.player.closeHandledScreen();
                    this.py = 4;
                    this.vz = en() * 3;
                    return;
                }
            }
            if (this.py == 5) {
                int i2 = 0;
                int j = 0;
                while (true) {
                    if (j >= n.slots.size()) {
                        break;
                    }
                    if (((Slot) n.slots.get(j)).getStack().getItem() != Items.LIME_STAINED_GLASS_PANE) {
                        j++;
                    } else {
                        this.mc.interactionManager.clickSlot(n.syncId, j, 0, SlotActionType.PICKUP, this.mc.player);
                        i2 = 1;
                        break;
                    }
                }
                if (i2 != 0) {
                    this.py = 6;
                    this.vz = en() * 4;
                } else {
                    this.vz = en();
                }
            }
        }
    }
}
