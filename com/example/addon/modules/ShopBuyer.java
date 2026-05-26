package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class ShopBuyer extends Module {
   private final SettingGroup sg = this.settings.getDefaultGroup();
   private final Setting<Integer> delay = this.sg.add(((Builder)((Builder)new Builder().name("delay")).defaultValue(10)).min(1).max(100).build());
   private final Setting<Boolean> infinite = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("infinite"))
               .defaultValue(false))
            .build()
      );
   private final Setting<Integer> buyAmount = this.sg
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("buy-amount")).defaultValue(5)).min(1).sliderMax(100).visible(() -> !(Boolean)this.infinite.get()))
            .build()
      );
   private final Setting<ShopBuyer.CategoryType> category = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("category"))
               .defaultValue(ShopBuyer.CategoryType.END))
            .build()
      );
   private final Setting<ShopBuyer.EndItems> endItems = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("end-items"))
                  .visible(() -> this.category.get() == ShopBuyer.CategoryType.END))
               .defaultValue(ShopBuyer.EndItems.ENDER_CHEST))
            .build()
      );
   private final Setting<ShopBuyer.NetherItems> netherItems = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("nether-items"))
                  .visible(() -> this.category.get() == ShopBuyer.CategoryType.NETHER))
               .defaultValue(ShopBuyer.NetherItems.BLAZE_ROD))
            .build()
      );
   private final Setting<ShopBuyer.GearItems> gearItems = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("gear-items"))
                  .visible(() -> this.category.get() == ShopBuyer.CategoryType.GEAR))
               .defaultValue(ShopBuyer.GearItems.OBSIDIAN))
            .build()
      );
   private final Setting<ShopBuyer.FoodItems> foodItems = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("food-items"))
                  .visible(() -> this.category.get() == ShopBuyer.CategoryType.END_FOOD))
               .defaultValue(ShopBuyer.FoodItems.POTATO))
            .build()
      );
   private int delayTick = 0;
   private int stage = 0;
   private int bought = 0;
   private boolean checkedOnce = false;
   private boolean clicked17 = false;

   public ShopBuyer() {
      super(AddonTemplate.Student, "Shop Buyer", "Auto buy shop.");
   }

   public void onActivate() {
      this.delayTick = 0;
      this.stage = 0;
      this.bought = 0;
      this.checkedOnce = false;
      this.clicked17 = false;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null) {
         this.ensureSafeHotbar();
         if (this.isInventoryFull()) {
            ChatUtils.info("Inventory full! Module stopped.", new Object[0]);
            this.toggle();
         } else if (!(Boolean)this.infinite.get() && this.bought >= (Integer)this.buyAmount.get()) {
            this.toggle();
         } else if (this.delayTick > 0) {
            this.delayTick--;
         } else {
            ScreenHandler handler = this.mc.player.field_7512;
            if (this.stage != 0 && !(handler instanceof GenericContainerScreenHandler)) {
               ChatUtils.info("Shop GUI closed. Module stopped.", new Object[0]);
               this.toggle();
            } else if (!(handler instanceof GenericContainerScreenHandler container)) {
               ChatUtils.sendPlayerMsg("/shop");
               this.delayTick = (Integer)this.delay.get();
            } else if (this.stage == 0) {
               this.clickCategory(container);
               this.stage = 1;
               this.delayTick = (Integer)this.delay.get();
            } else if (this.stage == 1) {
               this.clickItem(container);
               this.stage = 2;
               this.delayTick = (Integer)this.delay.get();
            } else {
               if (this.stage == 2) {
                  Item expected = this.getSelectedItem();
                  if (!this.checkedOnce) {
                     this.checkedOnce = true;
                     if (!container.method_7611(13).getStack().isOf(expected)) {
                        ChatUtils.info("Wrong item detected.", new Object[0]);
                        this.toggle();
                        return;
                     }

                     this.delayTick = (Integer)this.delay.get();
                     return;
                  }

                  if (!this.clicked17) {
                     this.mc.interactionManager.clickSlot(container.field_7763, 17, 0, SlotActionType.PICKUP, this.mc.player);
                     this.clicked17 = true;
                     this.delayTick = (Integer)this.delay.get();
                     return;
                  }

                  this.stage = 3;
               }

               if (this.stage == 3) {
                  this.mc.interactionManager.clickSlot(container.field_7763, 23, 0, SlotActionType.PICKUP, this.mc.player);
                  this.mc.player.networkHandler.method_52787(new PlayerActionC2SPacket(Action.DROP_ALL_ITEMS, BlockPos.ORIGIN, Direction.DOWN));
                  this.bought++;
                  this.stage = 0;
                  this.checkedOnce = false;
                  this.clicked17 = false;
                  this.delayTick = (Integer)this.delay.get();
               }
            }
         }
      }
   }

   private Item getSelectedItem() {
      return switch ((ShopBuyer.CategoryType)this.category.get()) {
         case END -> this.mapEnd();
         case NETHER -> this.mapNether();
         case GEAR -> this.mapGear();
         case END_FOOD -> this.mapFood();
      };
   }

   private void clickCategory(GenericContainerScreenHandler handler) {
      Item icon = switch ((ShopBuyer.CategoryType)this.category.get()) {
         case END -> Items.END_STONE;
         case NETHER -> Items.NETHERRACK;
         case GEAR -> Items.TOTEM_OF_UNDYING;
         case END_FOOD -> Items.COOKED_BEEF;
      };

      for (int i = 0; i < handler.getRows() * 9; i++) {
         if (handler.method_7611(i).getStack().isOf(icon)) {
            this.mc.interactionManager.clickSlot(handler.field_7763, i, 0, SlotActionType.PICKUP, this.mc.player);
            return;
         }
      }
   }

   private void clickItem(GenericContainerScreenHandler handler) {
      Item target = this.getSelectedItem();

      for (int i = 0; i < handler.getRows() * 9; i++) {
         if (handler.method_7611(i).getStack().isOf(target)) {
            this.mc.interactionManager.clickSlot(handler.field_7763, i, 0, SlotActionType.PICKUP, this.mc.player);
            return;
         }
      }
   }

   private Item mapEnd() {
      return switch ((ShopBuyer.EndItems)this.endItems.get()) {
         case ENDER_CHEST -> Items.ENDER_CHEST;
         case ENDER_PEARL -> Items.ENDER_PEARL;
         case END_STONE -> Items.END_STONE;
         case DRAGON_BREATH -> Items.DRAGON_BREATH;
         case END_ROD -> Items.END_ROD;
         case CHORUS_FRUIT -> Items.CHORUS_FRUIT;
         case POPPED_CHORUS_FRUIT -> Items.POPPED_CHORUS_FRUIT;
         case SHULKER_SHELL -> Items.SHULKER_SHELL;
         case SHULKER_BOX -> Items.SHULKER_BOX;
      };
   }

   private Item mapNether() {
      return switch ((ShopBuyer.NetherItems)this.netherItems.get()) {
         case BLAZE_ROD -> Items.BLAZE_ROD;
         case NETHER_WART -> Items.NETHER_WART;
         case GLOWSTONE_DUST -> Items.GLOWSTONE_DUST;
         case MAGMA_CREAM -> Items.MAGMA_CREAM;
         case GHAST_TEAR -> Items.GHAST_TEAR;
         case QUARTZ -> Items.QUARTZ;
         case SOUL_SAND -> Items.SOUL_SAND;
         case MAGMA_BLOCK -> Items.MAGMA_BLOCK;
         case CRYING_OBSIDIAN -> Items.CRYING_OBSIDIAN;
      };
   }

   private Item mapGear() {
      return switch ((ShopBuyer.GearItems)this.gearItems.get()) {
         case OBSIDIAN -> Items.OBSIDIAN;
         case END_CRYSTAL -> Items.END_CRYSTAL;
         case RESPAWN_ANCHOR -> Items.RESPAWN_ANCHOR;
         case GLOWSTONE -> Items.GLOWSTONE;
         case TOTEM_OF_UNDYING -> Items.TOTEM_OF_UNDYING;
         case ENDER_PEARL -> Items.ENDER_PEARL;
         case GOLDEN_APPLE -> Items.GOLDEN_APPLE;
         case EXPERIENCE_BOTTLE -> Items.EXPERIENCE_BOTTLE;
         case TIPPED_ARROW -> Items.TIPPED_ARROW;
      };
   }

   private Item mapFood() {
      return switch ((ShopBuyer.FoodItems)this.foodItems.get()) {
         case POTATO -> Items.POTATO;
         case SWEET_BERRIES -> Items.SWEET_BERRIES;
         case MELON_SLICE -> Items.MELON_SLICE;
         case CARROT -> Items.CARROT;
         case APPLE -> Items.APPLE;
         case COOKED_CHICKEN -> Items.COOKED_CHICKEN;
         case COOKED_BEEF -> Items.COOKED_BEEF;
         case GOLDEN_CARROT -> Items.GOLDEN_CARROT;
         case GOLDEN_APPLE -> Items.GOLDEN_APPLE;
      };
   }

   private void ensureSafeHotbar() {
      int current = this.mc.player.method_31548().getSelectedSlot();
      if (!this.mc.player.method_31548().method_5438(current).isEmpty()) {
         for (int i = 0; i < 9; i++) {
            if (this.mc.player.method_31548().method_5438(i).isEmpty()) {
               this.mc.player.method_31548().setSelectedSlot(i);
               return;
            }
         }
      }
   }

   private boolean isInventoryFull() {
      for (int i = 0; i < this.mc.player.method_31548().method_5439(); i++) {
         if (this.mc.player.method_31548().method_5438(i).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public enum CategoryType {
      END,
      NETHER,
      GEAR,
      END_FOOD;
   }

   public enum EndItems {
      ENDER_CHEST,
      ENDER_PEARL,
      END_STONE,
      DRAGON_BREATH,
      END_ROD,
      CHORUS_FRUIT,
      POPPED_CHORUS_FRUIT,
      SHULKER_SHELL,
      SHULKER_BOX;
   }

   public enum FoodItems {
      POTATO,
      SWEET_BERRIES,
      MELON_SLICE,
      CARROT,
      APPLE,
      COOKED_CHICKEN,
      COOKED_BEEF,
      GOLDEN_CARROT,
      GOLDEN_APPLE;
   }

   public enum GearItems {
      OBSIDIAN,
      END_CRYSTAL,
      RESPAWN_ANCHOR,
      GLOWSTONE,
      TOTEM_OF_UNDYING,
      ENDER_PEARL,
      GOLDEN_APPLE,
      EXPERIENCE_BOTTLE,
      TIPPED_ARROW;
   }

   public enum NetherItems {
      BLAZE_ROD,
      NETHER_WART,
      GLOWSTONE_DUST,
      MAGMA_CREAM,
      GHAST_TEAR,
      QUARTZ,
      SOUL_SAND,
      MAGMA_BLOCK,
      CRYING_OBSIDIAN;
   }
}
