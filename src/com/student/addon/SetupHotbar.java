package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.ItemSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

/* JADX INFO: renamed from: bq, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SetupHotbar.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bq.class */
public class SetupHotbar extends Module {
    private final SettingGroup jl;
    private final Setting<SetupHotbar_bp> Ej;
    private final List<List<Setting<Item>>> Ay;
    private static CallSite qP(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "slot-";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite qQ(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Item cho slot ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite qR(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Profile ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    public SetupHotbar() {
        super(StudentAddon_o.xS, "setup-hotbar", "Fill hotbar with selected profile.");
        this.jl = this.settings.getDefaultGroup();
        this.Ej = this.jl.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("profile")).description("Chọn hotbar profile muốn áp dụng.")).defaultValue(SetupHotbar_bp.oe)).build());
        this.Ay = new ArrayList();
        for (int e = 0; e < 5L; e++) {
            int b = e;
            SettingGroup c = this.settings.createGroup((String) qR(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001").dynamicInvoker().invoke(e + 1) /* invoke-custom */);
            List<Setting<Item>> d = new ArrayList<>();
            for (int a = 1; a <= 9; a++) {
                d.add(c.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name((String) qP(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001").dynamicInvoker().invoke(a) /* invoke-custom */)).description((String) qQ(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001").dynamicInvoker().invoke(a) /* invoke-custom */)).defaultValue(Items.AIR)).visible(() -> {
                    return ((SetupHotbar_bp) this.Ej.get()).ordinal() == b ? 1: 0;
                })).build()));
            }
            this.Ay.add(d);
        }
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null) {
            return;
        }
        int b = ((SetupHotbar_bp) this.Ej.get()).ordinal();
        List<Setting<Item>> c = this.Ay.get(b);
        for (int a = 0; a < 9L; a++) {
            qN(a, (Item) c.get(a).get());
        }
        toggle();
    }

    private void qN(int hotbarSlot, Item item) {
        if (item == null || item == Items.AIR) {
            return;
        }
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = item;
        int c = InvUtils.find(class_1792VarArr).slot();
        if (c == -1) {
            return;
        }
        InvUtils.move().from(c).toHotbar(hotbarSlot);
    }
}
