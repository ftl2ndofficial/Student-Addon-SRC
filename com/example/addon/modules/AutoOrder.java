package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class AutoOrder extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<AutoOrder.Mode> mode = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("mode")).description("Search = duyệt trang, High Value = refresh và lấy item đắt nhất"))
               .defaultValue(AutoOrder.Mode.SEARCH))
            .build()
      );
   private final Setting<String> orderName = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("order-name"))
               .defaultValue(""))
            .build()
      );
   private final Setting<Boolean> clickCauldron = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("click-cauldron"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Item> item = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<Boolean> checkPrice = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("check-price"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Double> minPrice = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("min-price"))
               .defaultValue(500.0)
               .min(0.0)
               .sliderMax(100000.0)
               .visible(this.checkPrice::get))
            .build()
      );
   private final Setting<Boolean> loop = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("loop"))
               .defaultValue(false))
            .build()
      );
   private final Setting<Integer> loopCount = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("loop-count"))
                  .defaultValue(0))
               .min(0)
               .sliderMax(100)
               .visible(this.loop::get))
            .build()
      );
   private int stage = 0;
   private int timer = 0;
   private int currentLoop = 0;
   private int stageTimeout = 0;
   private int lastStage = -99;
   private static final int MAX_TIMEOUT = 200;
   private int nextPageClickCount = 0;

   public AutoOrder() {
      super(AddonTemplate.Student, "Auto-Order", "Automatically fulfills item orders.");
   }

   public void onActivate() {
      this.stage = -2;
      this.timer = 10;
      this.currentLoop = 0;
      this.stageTimeout = 0;
      this.lastStage = -99;
      this.nextPageClickCount = 0;
   }

   public void onDeactivate() {
      this.stage = 0;
      this.timer = 0;
      this.currentLoop = 0;
      this.stageTimeout = 0;
      this.nextPageClickCount = 0;
   }

   private int smartDelay() {
      if (this.mc.getNetworkHandler() == null) {
         return 5;
      } else {
         int ping = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667()) != null
            ? this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667()).getLatency()
            : 100;
         if (ping < 50) {
            return 2;
         } else if (ping < 100) {
            return 3;
         } else if (ping < 200) {
            return 5;
         } else {
            return ping < 300 ? 8 : 12;
         }
      }
   }

   private void startOrder() {
      if (this.mc.player != null) {
         this.mc.player.networkHandler.sendChatCommand("order " + (String)this.orderName.get());
      }
   }

   private double parsePrice(String text) {
      try {
         text = text.trim();
         Matcher matcher = Pattern.compile("([0-9]+\\.?[0-9]*)([KkMmBb]?)").matcher(text);
         if (!matcher.find()) {
            return 0.0;
         }

         double value = Double.parseDouble(matcher.group(1));

         return switch (matcher.group(2).toUpperCase()) {
            case "K" -> value * 1000.0;
            case "M" -> value * 1000000.0;
            case "B" -> value * 1.0E9;
            default -> value;
         };
      } catch (Exception e) {
         return 0.0;
      }
   }

   private double getPriceFromSlot(GenericContainerScreen screen, int slotIndex) {
      GenericContainerScreenHandler handler = (GenericContainerScreenHandler)screen.method_17577();
      if (slotIndex >= 0 && slotIndex < handler.field_7761.size()) {
         ItemStack stack = ((Slot)handler.field_7761.get(slotIndex)).getStack();
         if (stack.isEmpty()) {
            return 0.0;
         }

         LoreComponent lore = (LoreComponent)stack.method_58694(DataComponentTypes.LORE);
         if (lore != null) {
            for (Text line : lore.lines()) {
               String lineStr = line.getString();
               if (lineStr.contains("$")) {
                  double price = this.parsePrice(lineStr.replace("$", "").trim());
                  if (price > 0.0) {
                     return price;
                  }
               }
            }
         }

         String name = stack.getName().getString();
         if (name.contains("$")) {
            double price = this.parsePrice(name.replace("$", "").trim());
            if (price > 0.0) {
               return price;
            }
         }

         return 0.0;
      } else {
         return 0.0;
      }
   }

   private boolean isPriceOk(double price) {
      if (!(Boolean)this.checkPrice.get()) {
         return true;
      }

      double min = (Double)this.minPrice.get();
      return min <= 0.0 ? true : price >= min;
   }

   private int findValidSlot(GenericContainerScreen screen) {
      GenericContainerScreenHandler handler = (GenericContainerScreenHandler)screen.method_17577();

      for (int i = 0; i <= 44 && i < handler.field_7761.size(); i++) {
         ItemStack stack = ((Slot)handler.field_7761.get(i)).getStack();
         if (!stack.isEmpty() && (this.item.get() == Items.AIR || stack.getItem() == this.item.get())) {
            double price = this.getPriceFromSlot(screen, i);
            if (this.isPriceOk(price)) {
               return i;
            }
         }
      }

      return -1;
   }

   private int findHighestValueSlot(GenericContainerScreen screen) {
      GenericContainerScreenHandler handler = (GenericContainerScreenHandler)screen.method_17577();
      int bestSlot = -1;
      double bestPrice = -1.0;

      for (int i = 0; i <= 44 && i < handler.field_7761.size(); i++) {
         ItemStack stack = ((Slot)handler.field_7761.get(i)).getStack();
         if (!stack.isEmpty() && (this.item.get() == Items.AIR || stack.getItem() == this.item.get())) {
            double price = this.getPriceFromSlot(screen, i);
            if (this.isPriceOk(price) && price > bestPrice) {
               bestPrice = price;
               bestSlot = i;
            }
         }
      }

      return bestSlot;
   }

   private int getRefreshSlot(GenericContainerScreen screen) {
      GenericContainerScreenHandler handler = (GenericContainerScreenHandler)screen.method_17577();
      int rows = handler.field_7761.size() / 9;
      int lastRow = rows - 1;
      return lastRow * 9 + 4;
   }

   private void finishLoop() {
      this.currentLoop++;
      if (!(Boolean)this.loop.get()) {
         this.toggle();
      } else if ((Integer)this.loopCount.get() > 0 && this.currentLoop >= (Integer)this.loopCount.get()) {
         this.toggle();
      } else {
         this.stage = -2;
         this.timer = this.smartDelay() * 3;
      }
   }

   private void handleFindSlot(GenericContainerScreen screen) {
      GenericContainerScreenHandler handler = (GenericContainerScreenHandler)screen.method_17577();
      if (this.mode.get() == AutoOrder.Mode.HIGH_VALUE) {
         int slot = this.findHighestValueSlot(screen);
         if (slot != -1) {
            this.mc.interactionManager.clickSlot(handler.field_7763, slot, 0, SlotActionType.PICKUP, this.mc.player);
            this.stage = 2;
            this.timer = this.smartDelay();
         } else {
            if (49 < handler.field_7761.size()) {
               this.mc.interactionManager.clickSlot(handler.field_7763, 49, 0, SlotActionType.PICKUP, this.mc.player);
            }

            this.timer = this.smartDelay() * 4;
         }
      } else {
         int slot = this.findValidSlot(screen);
         if (slot != -1) {
            this.nextPageClickCount = 0;
            this.mc.interactionManager.clickSlot(handler.field_7763, slot, 0, SlotActionType.PICKUP, this.mc.player);
            this.stage = 2;
            this.timer = this.smartDelay();
         } else if (handler.field_7761.size() > 53 && !((Slot)handler.field_7761.get(53)).getStack().isEmpty()) {
            this.nextPageClickCount++;
            if (this.nextPageClickCount > 10) {
               this.nextPageClickCount = 0;
               this.toggle();
               return;
            }

            this.mc.interactionManager.clickSlot(handler.field_7763, 53, 0, SlotActionType.PICKUP, this.mc.player);
            this.timer = this.smartDelay() * 3 * 2;
         } else {
            this.toggle();
         }
      }
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.stage != this.lastStage) {
            this.lastStage = this.stage;
            this.stageTimeout = 0;
         } else {
            this.stageTimeout++;
            if (this.stageTimeout >= 200) {
               this.stageTimeout = 0;
               this.stage = -2;
               this.timer = this.smartDelay() * 3;
               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.mc.player.method_7346();
               }

               return;
            }
         }

         if (this.timer > 0) {
            this.timer--;
         } else if (this.stage == -2) {
            this.startOrder();
            this.stage = -1;
            this.timer = this.smartDelay() * 3;
         } else if (this.stage == -1) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.stage = 0;
               this.timer = this.smartDelay();
            }
         } else if (this.stage == 10) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.nextPageClickCount = 0;
               this.stage = 1;
               this.timer = this.smartDelay();
            }
         } else if (this.stage == 4) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.stage = 5;
               this.timer = this.smartDelay();
            }
         } else if (this.mc.currentScreen instanceof GenericContainerScreen screen) {
            GenericContainerScreenHandler var6 = (GenericContainerScreenHandler)screen.method_17577();
            if (this.stage == 0) {
               if (!(Boolean)this.clickCauldron.get()) {
                  this.stage = 1;
                  this.timer = this.smartDelay();
                  return;
               }

               for (int i = 0; i < var6.field_7761.size(); i++) {
                  if (((Slot)var6.field_7761.get(i)).getStack().getItem() == Items.CAULDRON) {
                     this.mc.interactionManager.clickSlot(var6.field_7763, i, 0, SlotActionType.PICKUP, this.mc.player);
                     this.mc.player.method_7346();
                     this.stage = 10;
                     this.timer = this.smartDelay() * 3;
                     return;
                  }
               }
            } else if (this.stage == 1) {
               this.handleFindSlot(screen);
            } else if (this.stage == 2) {
               this.mc.interactionManager.clickSlot(var6.field_7763, 1, 0, SlotActionType.PICKUP, this.mc.player);
               this.stage = 3;
               this.timer = this.smartDelay();
            } else if (this.stage == 3) {
               for (int i = 0; i < var6.field_7761.size(); i++) {
                  if (((Slot)var6.field_7761.get(i)).getStack().getItem() == this.item.get()) {
                     this.mc.interactionManager.clickSlot(var6.field_7763, i, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                  }
               }

               this.mc.player.method_7346();
               this.stage = 4;
               this.timer = this.smartDelay() * 3;
            } else if (this.stage == 5) {
               boolean found = false;

               for (int i = 0; i < var6.field_7761.size(); i++) {
                  if (((Slot)var6.field_7761.get(i)).getStack().getItem() == Items.LIME_STAINED_GLASS_PANE) {
                     this.mc.interactionManager.clickSlot(var6.field_7763, i, 0, SlotActionType.PICKUP, this.mc.player);
                     this.timer = this.smartDelay();
                     found = true;
                     this.finishLoop();
                     return;
                  }
               }

               if (!found) {
                  this.timer = this.smartDelay();
               }
            }
         }
      }
   }

   public enum Mode {
      SEARCH,
      HIGH_VALUE;
   }
}
