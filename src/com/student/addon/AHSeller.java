package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

/* JADX INFO: renamed from: q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AHSeller.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:q.class */
public class AHSeller extends Module {
    private final SettingGroup wF;
    private final Setting<Item> cJ;
    private final Setting<Integer> of;
    private final Setting<Integer> wE;
    private final Setting<Integer> eE;
    private int gV;
    private int aV;
    private static CallSite aE(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "ah sell ";
        objArr[1] = " ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    public AHSeller() {
        super(StudentAddon_o.ql, "AH Sell", "Auto sell item on ah");
        this.wF = this.settings.getDefaultGroup();
        this.cJ = this.wF.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item")).defaultValue(Items.DIAMOND)).build());
        this.of = this.wF.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("price")).defaultValue(Integer.valueOf(1000))).min(1).sliderMax(10000000).build());
        this.wE = this.wF.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("amount")).defaultValue(Integer.valueOf(64))).min(1).sliderMax(64).build());
        this.eE = this.wF.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay")).defaultValue(Integer.valueOf(40))).min(0).sliderMax(200).build());
        this.gV = 0;
        this.aV = 0;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
        } else {
            this.gV = 0;
            this.aV = 0;
        }
    }

    @EventHandler
    private void aD(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null) {
            return;
        }
        if (this.gV > 0) {
            this.gV -= 1;
            return;
        }
        if (this.aV == 0) {
            Item[] class_1792VarArr = new Item[1];
            class_1792VarArr[0] = (Item) this.cJ.get();
            FindItemResult a = InvUtils.find(class_1792VarArr);
            if (!a.found()) {
                toggle();
                return;
            }
            InvUtils.move().from(a.slot()).toHotbar(0);
            this.mc.player.getInventory().setSelectedSlot(0);
            this.aV = 1;
            this.gV = 5;
            return;
        }
        if (this.aV == 1) {
            this.mc.player.networkHandler.sendChatCommand((String) aE(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(String.valueOf(this.of.get()), String.valueOf(this.wE.get())) /* invoke-custom */);
            this.aV = 2;
            this.gV = 10;
        } else {
            if (this.aV != (2) || this.mc.player.currentScreenHandler == null) {
                return;
            }
            ScreenHandler d = this.mc.player.currentScreenHandler;
            for (int c = 0; c < d.slots.size(); c++) {
                ItemStack b = d.getSlot(c).getStack();
                if (!b.isEmpty() && b.getItem() == Items.LIME_STAINED_GLASS_PANE) {
                    this.mc.interactionManager.clickSlot(d.syncId, c, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                    this.aV = 0;
                    this.gV = ((Integer) this.eE.get()).intValue();
                    return;
                }
            }
        }
    }
}
