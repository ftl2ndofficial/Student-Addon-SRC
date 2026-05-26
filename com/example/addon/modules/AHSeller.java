package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class AHSeller extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Item> item = this.sgGeneral.add(((Builder)((Builder)new Builder().name("item")).defaultValue(Items.DIAMOND)).build());
   private final Setting<Integer> price = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("price"))
               .defaultValue(1000))
            .min(1)
            .sliderMax(10000000)
            .build()
      );
   private final Setting<Integer> amount = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("amount"))
               .defaultValue(64))
            .min(1)
            .sliderMax(64)
            .build()
      );
   private final Setting<Integer> delay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("delay"))
               .defaultValue(40))
            .min(0)
            .sliderMax(200)
            .build()
      );
   private int tickDelay = 0;
   private int stage = 0;

   public AHSeller() {
      super(AddonTemplate.Student, "AH Sell", "Auto sell item on ah");
   }

   public void onActivate() {
      this.tickDelay = 0;
      this.stage = 0;
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null) {
         if (this.tickDelay > 0) {
            this.tickDelay--;
         } else if (this.stage == 0) {
            FindItemResult result = InvUtils.find(new Item[]{(Item)this.item.get()});
            if (!result.found()) {
               this.toggle();
            } else {
               InvUtils.move().from(result.slot()).toHotbar(0);
               this.mc.player.method_31548().setSelectedSlot(0);
               this.stage = 1;
               this.tickDelay = 5;
            }
         } else if (this.stage == 1) {
            this.mc.player.networkHandler.sendChatCommand("ah sell " + this.price.get() + " " + this.amount.get());
            this.stage = 2;
            this.tickDelay = 10;
         } else {
            if (this.stage == 2) {
               if (this.mc.player.field_7512 == null) {
                  return;
               }

               ScreenHandler handler = this.mc.player.field_7512;

               for (int i = 0; i < handler.slots.size(); i++) {
                  ItemStack stack = handler.getSlot(i).getStack();
                  if (!stack.isEmpty() && stack.getItem() == Items.LIME_STAINED_GLASS_PANE) {
                     this.mc.interactionManager.clickSlot(handler.syncId, i, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                     this.stage = 0;
                     this.tickDelay = (Integer)this.delay.get();
                     return;
                  }
               }
            }
         }
      }
   }
}
