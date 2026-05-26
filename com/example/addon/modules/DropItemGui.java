package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class DropItemGui extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<List<Item>> items = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("items")).description("Danh sach item se duoc drop")).defaultValue(List.of(Items.ARROW, Items.BONE)))
            .build()
      );
   private final Setting<Integer> delay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("delay-ticks"))
                  .description("Do tre giua moi lan drop (ticks)"))
               .defaultValue(2))
            .min(1)
            .sliderMax(500)
            .build()
      );
   private int tickTimer = 0;

   public DropItemGui() {
      super(AddonTemplate.Student, "Drop-Item-Gui", "Auto drop item in GUI");
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.currentScreen != null) {
         if (this.mc.currentScreen instanceof GenericContainerScreen) {
            if (this.tickTimer > 0) {
               this.tickTimer--;
            } else {
               GenericContainerScreen screen = (GenericContainerScreen)this.mc.currentScreen;
               GenericContainerScreenHandler handler = (GenericContainerScreenHandler)screen.method_17577();
               boolean dropped = false;

               for (Slot slot : handler.field_7761) {
                  if (slot.inventory != this.mc.player.method_31548() && !slot.getStack().isEmpty()) {
                     Item slotItem = slot.getStack().getItem();
                     if (((List)this.items.get()).contains(slotItem)) {
                        this.mc.interactionManager.clickSlot(handler.field_7763, slot.id, 1, SlotActionType.THROW, this.mc.player);
                        dropped = true;
                     }
                  }
               }

               if (dropped) {
                  this.tickTimer = (Integer)this.delay.get();
               }
            }
         }
      }
   }
}
