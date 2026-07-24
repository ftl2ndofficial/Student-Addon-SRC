package com.student.addon;

import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

/* JADX INFO: compiled from: AutoFillItem.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoFillItem.class */
public class AutoFillItem extends Module {
    private final SettingGroup wu;
    private final Setting<Integer> jx;
    private final Setting<List<Item>> xn;
    

    

    

    public AutoFillItem() {
        super(StudentAddon_o.xS, "item-fill", "Fill");
        this.wu = this.settings.getDefaultGroup();
        this.jx = this.wu.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("hotbar-slot")).description("Fill item into hotbar")).defaultValue(Integer.valueOf(1))).min(1).max(9).build());
        this.xn = this.wu.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("items")).description("Fill item.")).defaultValue(List.of(Items.DIRT))).build());
    }

    @EventHandler
    private void cB(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.interactionManager == null) {
            return;
        }
        int d = ((Integer) this.jx.get()).intValue() - 1L;
        Item e = this.mc.player.getInventory().getStack(d).getItem();
        if (((List) this.xn.get()).contains(e)) {
            return;
        }
        for (int b = 9; b < this.mc.player.getInventory().size(); b++) {
            Item a = this.mc.player.getInventory().getStack(b).getItem();
            if (((List) this.xn.get()).contains(a)) {
                this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, b, d, SlotActionType.SWAP, this.mc.player);
                return;
            }
        }
    }
}
