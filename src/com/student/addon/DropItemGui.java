package com.student.addon;

import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;

/* JADX INFO: compiled from: DropItemGui.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:DropItemGui.class */
public class DropItemGui extends Module {
    private final SettingGroup bM;
    private final Setting<List<Item>> dA;
    private final Setting<Boolean> Fy;
    private final Setting<List<String>> mX;
    private final Setting<Integer> bJ;
    private int wO;
    

    

    

    /* JADX WARN: Type inference failed for: r3v20, types: [boolean, int] */
    public DropItemGui() {
        super(StudentAddon_o.ql, "Drop-Item-Gui", "Auto drop item in GUI");
        this.bM = this.settings.getDefaultGroup();
        this.dA = this.StealItems.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("items")).description("Items to drop in spawner GUI")).defaultValue(List.of(Items.ARROW, Items.BONE))).build());
        this.Fy = this.StealItems.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("all-gui")).description("Work on all GUIs")).defaultValue(Boolean.valueOf(0L))).build());
        SettingGroup settingGroup = this.bM;
        StringListSetting.Builder builder = (StringListSetting.Builder) ((StringListSetting.Builder) new StringListSetting.Builder().name("gui-titles")).description("GUI titles to match (case-insensitive)");
        String[] strArr = new String[1];
        strArr[0] = "spawner";
        this.mX = settingGroup.add(builder.defaultValue(strArr).build());
        this.bJ = this.StealItems.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay-ticks")).description("Delay between each drop (ticks)")).defaultValue(Integer.valueOf(2))).min(1).sliderMax(500).build());
        this.wO = 0;
    }

    @EventHandler
    private void kQ(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.currentScreen == null || !(this.mc.currentScreen instanceof GenericContainerScreen)) {
            return;
        }
        GenericContainerScreen e = this.mc.currentScreen;
        String f = e.getTitle().getString();
        if (!((Boolean) this.Fy.get()).booleanValue()) {
            boolean a = ((List) this.mX.get()).stream().anyMatch(t -> {
                return f.toLowerCase().contains(t.toLowerCase());
            });
            if (!a) {
                return;
            }
        }
        if (this.wO > 0) {
            this.wO -= 1;
            return;
        }
        GenericContainerScreenHandler g = e.getScreenHandler();
        int i = 0;
        for (Slot c : g.slots) {
            if (c.inventory != this.mc.player.getInventory() && !c.getStack().isEmpty() && c.id != (45) && c.id != 53L) {
                Item b = c.getStack().getItem();
                if (((List) this.dA.get()).contains(b)) {
                    this.mc.interactionManager.clickSlot(g.syncId, c.id, 1, SlotActionType.THROW, this.mc.player);
                    i = 1;
                }
            }
        }
        if (i != 0) {
            this.wO = ((Integer) this.SpawnerProtect.get()).intValue();
        }
    }
}
