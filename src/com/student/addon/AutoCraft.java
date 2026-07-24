package com.student.addon;

import java.util.Iterator;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.display.SlotDisplayContexts;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.screen.recipebook.RecipeResultCollection;
import net.minecraft.screen.AbstractCraftingScreenHandler;

/* JADX INFO: compiled from: AutoCraft.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoCraft.class */
public class AutoCraft extends Module {
    private final SettingGroup pV;
    private final Setting<List<Item>> cM;
    private final Setting<Boolean> qi;
    private final Setting<Boolean> Dr;
    private int dj;
    private boolean CF;
    private RecipeDisplayEntry qX;
    private final Setting<Boolean> sg;
    private final Setting<Integer> uS;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v38, types: [boolean, int] */
    public AutoCraft() {
        super(StudentAddon_o.ql, "auto-craft", "Automatically crafts items.");
        this.pV = this.settings.getDefaultGroup();
        this.cM = this.pV.add(((ItemListSetting.Builder) ((ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("items")).description("Items you want to get crafted.")).defaultValue(List.of())).build());
        this.qi = this.pV.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("anti-desync")).description("Try to prevent inventory desync.")).defaultValue(Boolean.valueOf(0))).build());
        this.Dr = this.pV.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("craft-all")).description("Crafts maximum possible amount per craft (shift-clicking)")).defaultValue(Boolean.valueOf(0L))).build());
        this.dj = 0;
        this.CF = 0;
        this.qX = null;
        this.sg = this.pV.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("drop")).description("Automatically drops crafted items (useful for when not enough inventory space)")).defaultValue(Boolean.valueOf(0L))).build());
        this.uS = this.pV.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("craft-delay")).description("Ticks to wait between crafts.")).defaultValue(Integer.valueOf(5))).min(0).max(20).sliderMax(20).build());
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void onDeactivate() {
        this.CF = 0;
        this.qX = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    @EventHandler
    private void co(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (!Utils.canUpdate() || this.mc.interactionManager == null || ((List) this.cM.get()).isEmpty()) {
            return;
        }
        if (this.dj > 0) {
            this.dj -= 1;
            return;
        }
        AbstractCraftingScreenHandler class_9884Var = this.mc.player.currentScreenHandler;
        if (class_9884Var instanceof AbstractCraftingScreenHandler) {
            AbstractCraftingScreenHandler g = class_9884Var;
            if (((Boolean) this.qi.get()).booleanValue()) {
                this.mc.player.getInventory().updateItems();
            }
            List<Item> h = (List) this.cM.get();
            if (this.qX == null) {
                for (RecipeResultCollection e : this.mc.player.getRecipeBook().getOrderedResults()) {
                    for (RecipeDisplayEntry d : e.filter(RecipeResultCollection.class_9937.CRAFTABLE)) {
                        List<ItemStack> c = d.comp_3263().comp_3258().getStacks(SlotDisplayContexts.createParameters(this.mc.world));
                        Iterator<ItemStack> it = c.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ItemStack b = it.next();
                            if (h.contains(b.getItem())) {
                                this.qX = d;
                                break;
                            }
                        }
                        if (this.qX != null) {
                            break;
                        }
                    }
                    if (this.qX != null) {
                        break;
                    }
                }
            }
            if (this.qX == null) {
                return;
            }
            List<ItemStack> i = this.qX.comp_3263().comp_3258().getStacks(SlotDisplayContexts.createParameters(this.mc.world));
            boolean j = i.stream().anyMatch(s -> {
                return h.contains(s.getItem());
            });
            if (!j) {
                this.qX = null;
                this.CF = 0;
                return;
            }
            if (!this.CF) {
                this.mc.interactionManager.clickRecipe(g.syncId, this.qX.comp_3262(), ((Boolean) this.Dr.get()).booleanValue());
                this.CF = 1;
                this.dj = 3;
            } else {
                Slot k = g.getOutputSlot();
                if (!k.getStack().isEmpty()) {
                    this.mc.interactionManager.clickSlot(g.syncId, k.id, 1, ((Boolean) this.sg.get()).booleanValue() ? SlotActionType.THROW : SlotActionType.QUICK_MOVE, this.mc.player);
                    this.CF = 0;
                    this.dj = ((Integer) this.uS.get()).intValue();
                }
            }
        }
    }
}
