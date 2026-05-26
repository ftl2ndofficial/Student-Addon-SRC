package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class DropItem extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<List<Item>> items = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("items")).description("Danh sách item sẽ bị drop.")).defaultValue(new Item[0]).build());

   public DropItem() {
      super(AddonTemplate.Student, "Drop-Item", "Tự động drop toàn bộ item được chọn.");
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.interactionManager != null) {
         for (int i = 0; i < this.mc.player.method_31548().method_5439(); i++) {
            ItemStack stack = this.mc.player.method_31548().method_5438(i);
            if (!stack.isEmpty() && ((List)this.items.get()).contains(stack.getItem())) {
               int slotId = -1;

               for (int s = 0; s < this.mc.player.field_7512.slots.size(); s++) {
                  if (((Slot)this.mc.player.field_7512.slots.get(s)).inventory == this.mc.player.method_31548()
                     && ((Slot)this.mc.player.field_7512.slots.get(s)).getIndex() == i) {
                     slotId = s;
                     break;
                  }
               }

               if (slotId != -1) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, slotId, 1, SlotActionType.THROW, this.mc.player);
               }
            }
         }
      }
   }
}
