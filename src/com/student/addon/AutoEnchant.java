package com.student.addon;

import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.EnchantmentScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

/* JADX INFO: compiled from: AutoEnchant.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoEnchant.class */
public class AutoEnchant extends Module {
    public final SettingGroup pb;
    private final Setting<Integer> Be;
    private final Setting<Integer> uO;
    private final Setting<Boolean> aM;
    private final Setting<List<Item>> DV;
    private AutoEnchant_E wr;
    private int rh;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public AutoEnchant() {
        super(StudentAddon_o.ql, "auto-enchant", "Automatically enchants items.");
        this.pb = this.settings.getDefaultGroup();
        this.Be = this.pb.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay")).description("The tick delay between enchanting items.")).defaultValue(Integer.valueOf(50))).sliderMax(500).min(0).build());
        this.uO = this.pb.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("level")).description("Choose enchantment level 1-3.")).defaultValue(Integer.valueOf(3))).max(3).min(1).build());
        this.aM = this.pb.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("drop")).description("Automatically drops enchanted items.")).defaultValue(Boolean.valueOf(0))).build());
        this.DV = this.pb.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("item-whitelist")).description("Items that require enchantment.")).defaultValue(new Item[0]).filter(item -> {
            return (item.equals(Items.BOOK) || new ItemStack(item).isEnchantable()) ? 1: 0;
        }).build());
        this.wr = AutoEnchant_E.vQ;
        this.rh = 0;
    }

    public void onDeactivate() {
        this.wr = AutoEnchant_E.vQ;
        this.rh = 0;
    }

    @EventHandler
    private void cv(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        EnchantmentScreenHandler class_1718Var = this.mc.player.currentScreenHandler;
        if (!(class_1718Var instanceof EnchantmentScreenHandler)) {
            this.wr = AutoEnchant_E.vQ;
            return;
        }
        EnchantmentScreenHandler e = class_1718Var;
        if (this.mc.player.experienceLevel < 30L) {
            info("Not enough experience levels.", new Object[0]);
            toggle();
            return;
        }
        if (this.rh > 0) {
            this.rh -= 1;
            return;
        }
        switch (this.wr.ordinal()) {
            case 0:
                if (cw(e) > (2) || ((Boolean) this.FastMoveItem.get()).booleanValue()) {
                    this.wr = AutoEnchant_E.ew;
                }
                break;
            case 1:
                if (e.getLapisCount() >= ((Integer) this.uO.get()).intValue()) {
                    this.wr = AutoEnchant_E.Dk;
                } else {
                    Item[] class_1792VarArr = new Item[1];
                    class_1792VarArr[0] = Items.LAPIS_LAZULI;
                    FindItemResult b = InvUtils.find(class_1792VarArr);
                    if (!b.found()) {
                        info("Lapis lazuli not found.", new Object[0]);
                        toggle();
                    } else {
                        InvUtils.shiftClick().slot(b.slot());
                        this.rh = ((Integer) this.Be.get()).intValue();
                        this.wr = AutoEnchant_E.Dk;
                    }
                }
                break;
            case 2:
                if (e.getSlot(0).hasStack()) {
                    this.wr = AutoEnchant_E.wX;
                } else {
                    FindItemResult c = InvUtils.find(stack -> {
                        return ((List) this.DV.get()).contains(stack.getItem());
                    });
                    if (!c.found()) {
                        info("No items found to enchant.", new Object[0]);
                        toggle();
                    } else {
                        InvUtils.shiftClick().slot(c.slot());
                        this.rh = ((Integer) this.Be.get()).intValue();
                        this.wr = AutoEnchant_E.wX;
                    }
                }
                break;
            case 3:
                if (!e.getSlot(0).hasStack()) {
                    this.wr = AutoEnchant_E.Dk;
                } else {
                    this.mc.interactionManager.clickButton(e.syncId, ((Integer) this.uO.get()).intValue() - 1L);
                    this.rh = ((Integer) this.Be.get()).intValue();
                    this.wr = AutoEnchant_E.mI;
                }
                break;
            case 4:
                if (!e.getSlot(0).hasStack()) {
                    this.wr = AutoEnchant_E.vQ;
                } else {
                    if (((Boolean) this.FastMoveItem.get()).booleanValue()) {
                        InvUtils.drop().slotId(0);
                    } else {
                        InvUtils.shiftClick().slotId(0);
                    }
                    this.rh = ((Integer) this.Be.get()).intValue();
                    this.wr = AutoEnchant_E.vQ;
                }
                break;
        }
    }

    private int cw(ScreenHandler handler) {
        int c = 0;
        for (int a = 0; a < handler.slots.size(); a++) {
            if (((Slot) handler.slots.get(a)).getStack().getItem().equals(Items.AIR)) {
                c++;
            }
        }
        return c;
    }
}
