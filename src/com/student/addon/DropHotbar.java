package com.student.addon;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.ItemSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

/* JADX INFO: compiled from: DropHotbar.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:DropHotbar.class */
public class DropHotbar extends Module {
    private final SettingGroup rG;
    private final Setting<Item> uH;
    private final Setting<DropHotbar_aC> iW;
    private final Setting<Boolean> gQ;
    

    

    

    /* JADX WARN: Type inference failed for: r3v26, types: [boolean, int] */
    public DropHotbar() {
        super(StudentAddon_o.ql, "drop-hotbar", "Auto switch & drop selected item.");
        this.rG = this.settings.getDefaultGroup();
        this.uH = this.rG.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item")).description("Item to drop.")).defaultValue(Items.DIRT)).build());
        this.iW = this.rG.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode")).description("Hotbar: switch & drop 1 stack/tick. Inventory: drop all matching stacks in 1 tick.")).defaultValue(DropHotbar_aC.qh)).build());
        this.gQ = this.rG.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-refill")).description("Automatically refill hotbar from inventory (Hotbar mode only).")).defaultValue(Boolean.valueOf(1L))).build());
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    @EventHandler
    private void kH(TickEvent.Pre event) {
        Item e;
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.interactionManager == null || (e = (Item) this.uH.get()) == null || e == Items.AIR) {
            return;
        }
        if (this.iW.get() == DropHotbar_aC.cT) {
            for (int a = 0; a < this.mc.player.getInventory().size(); a++) {
                if (this.mc.player.getInventory().getStack(a).isOf(e)) {
                    this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, kI(a), 1, SlotActionType.THROW, this.mc.player);
                }
            }
            return;
        }
        int c = kJ(e);
        if (c == (-1) && ((Boolean) this.gQ.get()).booleanValue()) {
            int b = kK(e);
            if (b != -1L) {
                this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, b, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                return;
            }
            return;
        }
        if (c != -1L) {
            this.mc.player.getInventory().setSelectedSlot(c);
            if (!this.mc.player.getMainHandStack().isEmpty()) {
                this.mc.player.dropSelectedItem(1);
            }
        }
    }

    private int kI(int inventorySlot) {
        return inventorySlot < 9? (36) + inventorySlot : inventorySlot;
    }

    private int kJ(Item item) {
        for (int a = 0; a < 9; a++) {
            if (this.mc.player.getInventory().getStack(a).isOf(item)) {
                return a;
            }
        }
        return -1;
    }

    private int kK(Item item) {
        for (int a = 9; a < this.mc.player.getInventory().size(); a++) {
            if (this.mc.player.getInventory().getStack(a).isOf(item)) {
                return a;
            }
        }
        return -1;
    }
}
