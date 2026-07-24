package com.student.addon;

import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;

/* JADX INFO: compiled from: AutoSell.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoSell.class */
public class AutoSell extends Module {
    private final SettingGroup Bm;
    private final Setting<List<Item>> El;
    private final Setting<Integer> rm;
    private int vx;
    private int hz;
    

    

    

    public AutoSell() {
        super(StudentAddon_o.ql, "Auto Sell", pK[0]);
        this.Bm = this.settings.getDefaultGroup();
        this.El = this.Bm.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("items")).description("Item list")).build());
        this.rm = this.Bm.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay")).description(pK[0])).defaultValue(Integer.valueOf(5))).min(1).sliderMax(40).build());
        this.vx = 0;
        this.hz = 0;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.vx = 0;
        this.hz = 0;
        if (this.mc.player == null) {
            return;
        }
        this.mc.player.networkHandler.sendChatCommand("sell");
    }

    public void onDeactivate() {
        this.vx = 0;
        this.hz = 0;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v29, types: [boolean, int] */
    private boolean eA() {
        if (this.mc.player == null) {
            return 0;
        }
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (((List) this.El.get()).contains(a.getItem())) {
                return 1;
            }
        }
        return 0;
    }

    @EventHandler
    private void eB(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.hz > 0) {
            this.hz -= 1;
            return;
        }
        GenericContainerScreen class_476Var = this.mc.currentScreen;
        if (class_476Var instanceof GenericContainerScreen) {
            GenericContainerScreen i = class_476Var;
            GenericContainerScreenHandler j = i.getScreenHandler();
            if (this.vx == 0) {
                if (!eA()) {
                    this.mc.player.closeHandledScreen();
                    toggle();
                    return;
                }
                int e = j.slots.size() - this.mc.player.getInventory().size();
                int f = 0;
                for (int b = 0; b < e; b++) {
                    if (((Slot) j.slots.get(b)).getStack().isEmpty()) {
                        f++;
                    }
                }
                if (f == 0) {
                    this.mc.player.closeHandledScreen();
                    toggle();
                    return;
                }
                int i2 = 0;
                for (int d = e; d < j.slots.size(); d++) {
                    Slot c = (Slot) j.slots.get(d);
                    if (((List) this.El.get()).contains(c.getStack().getItem())) {
                        this.mc.interactionManager.clickSlot(j.syncId, d, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                        i2 = 1;
                        this.hz = ((Integer) this.rm.get()).intValue();
                    }
                }
                if (i2 == 0) {
                    this.mc.player.closeHandledScreen();
                    toggle();
                }
            }
        }
    }
}
