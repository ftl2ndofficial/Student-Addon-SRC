package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoFillItem extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Integer> hotbarSlot = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("hotbar-slot")).description("Fill item into hotbar")).defaultValue(1)).min(1).max(9).build());
   private final Setting<List<Item>> items = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                     .name("items"))
                  .description("Fill item."))
               .defaultValue(List.of(Items.DIRT)))
            .build()
      );

   public AutoFillItem() {
      super(AddonTemplate.Student_pvp, "item-fill", "Fill");
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.interactionManager != null) {
         int hbSlot = (Integer)this.hotbarSlot.get() - 1;
         Item current = this.mc.player.method_31548().method_5438(hbSlot).getItem();
         if (!((List)this.items.get()).contains(current)) {
            for (int i = 9; i < this.mc.player.method_31548().method_5439(); i++) {
               Item item = this.mc.player.method_31548().method_5438(i).getItem();
               if (((List)this.items.get()).contains(item)) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, i, hbSlot, SlotActionType.SWAP, this.mc.player);
                  break;
               }
            }
         }
      }
   }
}
