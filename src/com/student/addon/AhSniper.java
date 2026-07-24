package com.student.addon;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;

/* JADX INFO: renamed from: t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AhSniper.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:t.class */
public class AhSniper extends Module {
    private final SettingGroup gq;
    private final Setting<Double> xN;
    private final Setting<AhSniper_r> tE;
    private final Setting<List<Item>> nB;
    private final Setting<List<Item>> Q;
    private AhSniper_s dE;
    private int ym;
    private HandledScreen<?> wM;
    private static final Pattern dB;
    

    

    static {
        dB = Pattern.compile("([0-9]+(?:[.,][0-9]+)*)([KkMmBb]?)");
    }

    public AhSniper() {
        super(StudentAddon_o.ql, "ah-sniper", "Auto buy items from /ah.");
        this.gq = this.settings.getDefaultGroup();
        this.xN = this.gq.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("max-price")).description("Maximum price to buy item. Supports K/M/B suffix (e.g. 1K = 1000).")).defaultValue(1000000.0d).min(1.0d).sliderMax(1.0E10d).noSlider().build());
        this.tE = this.gq.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("list-mode")).description("Whitelist: only buy items in the list. Blacklist: buy all except items in the list.")).defaultValue(AhSniper_r.dN)).build());
        this.nB = this.gq.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("whitelist-items")).description("Only buy these items (Whitelist mode).")).defaultValue(new Item[0]).visible(() -> {
            return this.tE.get() == AhSniper_r.dN ? 1: 0;
        })).build());
        this.Q = this.gq.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("blacklist-items")).description("Never buy these items (Blacklist mode).")).defaultValue(new Item[0]).visible(() -> {
            return this.tE.get() == AhSniper_r.ex ? 1: 0;
        })).build());
        this.dE = AhSniper_s.CC;
        this.ym = 0;
        this.wM = null;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.dE = AhSniper_s.CC;
        this.ym = 0;
        this.wM = null;
        HandledScreen<?> class_465Var = this.mc.currentScreen;
        if (class_465Var instanceof HandledScreen) {
            HandledScreen<?> a = class_465Var;
            this.wM = a;
            this.dE = AhSniper_s.nu;
        } else {
            aR();
            this.dE = AhSniper_s.eh;
            this.ym = 40;
        }
    }

    public void onDeactivate() {
        this.dE = AhSniper_s.CC;
        this.wM = null;
    }

    @EventHandler
    private void aN(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        if (!isActive() || this.mc.player == null) {
            return;
        }
        if (this.ym > 0) {
            this.ym -= 1;
            return;
        }
        switch (this.dE.ordinal()) {
            case 1:
                HandledScreen<?> class_465Var = this.mc.currentScreen;
                if (class_465Var instanceof HandledScreen) {
                    HandledScreen<?> a = class_465Var;
                    this.wM = a;
                    this.dE = AhSniper_s.nu;
                } else {
                    aR();
                    this.ym = 40;
                }
                break;
            case 2:
                HandledScreen<?> class_465Var2 = this.mc.currentScreen;
                if (!(class_465Var2 instanceof HandledScreen)) {
                    aR();
                    this.dE = AhSniper_s.eh;
                    this.ym = 40;
                } else {
                    HandledScreen<?> f = class_465Var2;
                    ScreenHandler g = f.getScreenHandler();
                    int i = 0;
                    int e = 0;
                    while (true) {
                        if (e < Math.min(45, g.slots.size())) {
                            ItemStack c = ((Slot) g.slots.get(e)).getStack();
                            if (!c.isEmpty() && aO(c.getItem())) {
                                double d = aQ(c);
                                if (d >= 0.0d && d <= ((Double) this.xN.get()).doubleValue()) {
                                    this.mc.interactionManager.clickSlot(g.syncId, e, 0, SlotActionType.PICKUP, this.mc.player);
                                    this.wM = f;
                                    i = 1;
                                    this.dE = AhSniper_s.EQ;
                                    this.ym = 10;
                                }
                            }
                            e++;
                        }
                    }
                    if (i == 0) {
                        this.mc.interactionManager.clickSlot(g.syncId, 49, 0, SlotActionType.PICKUP, this.mc.player);
                        this.ym = 20;
                    }
                }
                break;
            case 3:
                HandledScreen<?> class_465Var3 = this.mc.currentScreen;
                if (!(class_465Var3 instanceof HandledScreen)) {
                    this.dE = AhSniper_s.nu;
                    this.ym = 10;
                } else {
                    HandledScreen<?> j = class_465Var3;
                    if (j != this.wM) {
                        this.dE = AhSniper_s.mZ;
                        this.ym = 2;
                    } else {
                        this.ym = 5;
                    }
                }
                break;
            case 4:
                HandledScreen<?> class_465Var4 = this.mc.currentScreen;
                if (!(class_465Var4 instanceof HandledScreen)) {
                    this.dE = AhSniper_s.nu;
                    this.ym = 15;
                } else {
                    HandledScreen<?> n = class_465Var4;
                    ScreenHandler o = n.getScreenHandler();
                    int m = 0;
                    while (true) {
                        if (m < o.slots.size()) {
                            ItemStack l = ((Slot) o.slots.get(m)).getStack();
                            if (!l.isOf(Items.LIME_STAINED_GLASS_PANE)) {
                                m++;
                            } else {
                                this.mc.interactionManager.clickSlot(o.syncId, m, 0, SlotActionType.PICKUP, this.mc.player);
                            }
                        }
                    }
                    this.dE = AhSniper_s.nu;
                    this.ym = 15;
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    private boolean aO(Item item) {
        if (this.tE.get() == AhSniper_r.dN) {
            return ((List) this.nB.get()).contains(item);
        }
        return !((List) this.AutoOrder.get()).contains(item) ? 1: 0;
    }

    private double aP(String text) {
        String g;
        String e = text.trim();
        Matcher f = dB.matcher(e);
        if (!f.find()) {
            return -1.0d;
        }
        String g2 = f.group(1);
        String h = f.group(2);
        long i = g2.chars().filter(c -> {
            return c == 46L? 1: 0;
        }).count();
        long j = g2.chars().filter(c2 -> {
            return c2 == 44? 1: 0;
        }).count();
        try {
            if (h.isEmpty()) {
                g = g2.replace(",", Ds[1]).replace(".", Ds[1]);
            } else if (i > 1L) {
                g = g2.replace(".", Ds[1]).replace(",", Ds[1]);
            } else if (j > 1L) {
                g = g2.replace(",", Ds[1]).replace(".", Ds[1]);
            } else if (i == (1L) && j == 1L) {
                int a = g2.lastIndexOf(46);
                int b = g2.lastIndexOf(44);
                g = a > b ? g2.replace(",", Ds[1]) : g2.replace(".", Ds[1]).replace(",", ".");
            } else {
                g = g2.replace(",", ".");
            }
            double c3 = Double.parseDouble(g);
            String upperCase = h.toUpperCase();
            int i2 = -1;
            switch (upperCase.hashCode()) {
                case 66:
                    if (upperCase.equals("B")) {
                        i2 = 2;
                    }
                    break;
                case 75:
                    if (upperCase.equals("K")) {
                        i2 = 0;
                    }
                    break;
                case 77:
                    if (upperCase.equals("M")) {
                        i2 = 1;
                    }
                    break;
            }
            switch (i2) {
                case 0:
                    return c3000.0d;
                case 1:
                    return c3000000.0d;
                case 2:
                    return c3.0E9d;
                default:
                    return c3;
            }
        } catch (NumberFormatException e2) {
            return -1.0d;
        }
    }

    private double aQ(ItemStack stack) {
        LoreComponent j = (LoreComponent) stack.get(DataComponentTypes.LORE);
        if (j == null) {
            return -1.0d;
        }
        for (Text h : j.comp_2400()) {
            String c = h.getString();
            String d = c.toLowerCase();
            if (((d.contains("giá:") || d.contains("ɢɪá:") || d.contains("ɢɪÁ:") || d.contains("price:") || c.contains("$")) ? 1: 0) != 0) {
                Matcher f = Pattern.compile("([0-9]+(?:[.,][0-9]+)*)([KkMmBb])").matcher(c);
                if (f.find()) {
                    double a = aP(f.group(1) + f.group(2));
                    if (a > 0.0d) {
                        return a;
                    }
                }
                Matcher g = Pattern.compile("([0-9]+(?:[.,][0-9]+)*)").matcher(c);
                if (g.find()) {
                    double b = aP(g.group(1));
                    if (b > 0.0d) {
                        return b;
                    }
                } else {
                    continue;
                }
            }
        }
        return -1.0d;
    }

    private void aR() {
        if (this.mc.player == null) {
            return;
        }
        this.mc.player.networkHandler.sendChatCommand("ah");
    }
}
