package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.OpenScreenEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.screen.slot.SlotActionType;

public class AutoInvTotem extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Integer> delay = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("delay")).description("Delay in ticks before moving totem")).defaultValue(3))
            .min(1)
            .max(20)
            .sliderMin(1)
            .sliderMax(20)
            .build()
      );
   private final Setting<Boolean> moveFromHotbar = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("move-from-hotbar"))
                  .description("Also move totems from hotbar slots"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> openInv = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("open-inv"))
                  .description("Automatically open inventory when totem pops"))
               .defaultValue(false))
            .build()
      );
   private final Setting<Integer> invOpenDelay = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("inv-open-delay")).description("Ticks to wait before opening inventory after totem pop"))
                  .defaultValue(2))
               .min(1)
               .max(10)
               .sliderMin(1)
               .sliderMax(10)
               .visible(() -> (Boolean)this.openInv.get()))
            .build()
      );
   private final Setting<Integer> invCloseDelay = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("inv-close-delay")).description("Ticks to wait before closing inventory after opening"))
                  .defaultValue(8))
               .min(5)
               .max(20)
               .sliderMin(5)
               .sliderMax(20)
               .visible(() -> (Boolean)this.openInv.get()))
            .build()
      );
   private boolean needsTotem = false;
   private int delayTicks = 0;
   private boolean hadTotemInOffhand = false;
   private boolean shouldOpenInv = false;
   private int invOpenTicks = 0;
   private int invCloseTicks = 0;
   private boolean invAutoOpened = false;

   public AutoInvTotem() {
      super(AddonTemplate.Student_pvp, "Auto-Inv-Totem", "Auto fill totem to offhand when open inventory.");
   }

   public void onActivate() {
      this.resetState();
   }

   public void onDeactivate() {
      this.resetInvAutoState();
   }

   private void resetState() {
      if (this.mc.player != null) {
         this.hadTotemInOffhand = this.hasTotemInOffhand();
         this.needsTotem = false;
         this.delayTicks = 0;
         this.resetInvAutoState();
      }
   }

   private void resetInvAutoState() {
      this.shouldOpenInv = false;
      this.invOpenTicks = 0;
      this.invCloseTicks = 0;
      this.invAutoOpened = false;
   }

   @EventHandler
   private void onGameJoined(GameJoinedEvent event) {
      this.resetState();
   }

   @EventHandler
   private void onPacketReceive(Receive event) {
      if (event.packet instanceof EntityStatusS2CPacket packet
         && packet.getStatus() == 35
         && this.mc.player != null
         && packet.getEntity(this.mc.world) == this.mc.player
         && (Boolean)this.openInv.get()
         && this.mc.currentScreen == null) {
         this.shouldOpenInv = true;
         this.invOpenTicks = (Integer)this.invOpenDelay.get();
      }
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null) {
         this.handleAutoInventory();
         boolean currentlyHasTotem = this.hasTotemInOffhand();
         if (this.hadTotemInOffhand && !currentlyHasTotem) {
            this.needsTotem = true;
            if (this.mc.currentScreen instanceof InventoryScreen) {
               this.delayTicks = (Integer)this.delay.get();
            }
         }

         this.hadTotemInOffhand = currentlyHasTotem;
         if (currentlyHasTotem && this.needsTotem) {
            this.needsTotem = false;
            this.delayTicks = 0;
         }
      }
   }

   private void handleAutoInventory() {
      if (this.shouldOpenInv && this.invOpenTicks > 0) {
         this.invOpenTicks--;
         if (this.invOpenTicks == 0 && this.mc.currentScreen == null) {
            this.mc.setScreen(new InventoryScreen(this.mc.player));
            this.invAutoOpened = true;
            this.invCloseTicks = (Integer)this.invCloseDelay.get();
            this.shouldOpenInv = false;
         }
      }

      if (this.invAutoOpened && this.invCloseTicks > 0) {
         this.invCloseTicks--;
         if (this.invCloseTicks == 0 && this.mc.currentScreen instanceof InventoryScreen) {
            this.mc.setScreen(null);
            this.invAutoOpened = false;
         }
      }

      if (this.invAutoOpened && !(this.mc.currentScreen instanceof InventoryScreen)) {
         this.invAutoOpened = false;
         this.invCloseTicks = 0;
      }
   }

   @EventHandler
   private void onOpenScreen(OpenScreenEvent event) {
      if (event.screen instanceof InventoryScreen && this.needsTotem && this.mc.player != null) {
         this.delayTicks = (Integer)this.delay.get();
      }
   }

   @EventHandler
   private void onTickDelayed(Post event) {
      if (this.delayTicks > 0 && this.mc.player != null) {
         this.delayTicks--;
         if (this.delayTicks == 0) {
            this.moveTotemToOffhand();
         }
      }
   }

   private void moveTotemToOffhand() {
      int totemSlot = this.findTotemSlot();
      if (totemSlot != -1) {
         try {
            int containerSlot = totemSlot < 9 ? totemSlot + 36 : totemSlot;
            ItemStack offhandStack = this.mc.player.method_6079();
            if (offhandStack.isEmpty()) {
               this.mc.interactionManager.clickSlot(0, containerSlot, 40, SlotActionType.SWAP, this.mc.player);
            } else {
               this.mc.interactionManager.clickSlot(0, containerSlot, 0, SlotActionType.PICKUP, this.mc.player);
               this.mc.interactionManager.clickSlot(0, 45, 0, SlotActionType.PICKUP, this.mc.player);
               this.mc.interactionManager.clickSlot(0, containerSlot, 0, SlotActionType.PICKUP, this.mc.player);
            }

            this.needsTotem = false;
         } catch (Exception var4) {
         }
      }
   }

   private int findTotemSlot() {
      for (int i = 9; i < 36; i++) {
         if (this.mc.player.method_31548().method_5438(i).getItem() == Items.TOTEM_OF_UNDYING) {
            return i;
         }
      }

      if ((Boolean)this.moveFromHotbar.get()) {
         for (int i = 0; i < 9; i++) {
            if (this.mc.player.method_31548().method_5438(i).getItem() == Items.TOTEM_OF_UNDYING) {
               return i;
            }
         }
      }

      return -1;
   }

   private boolean hasTotemInOffhand() {
      if (this.mc.player == null) {
         return false;
      }

      ItemStack offhandStack = this.mc.player.method_6079();
      return !offhandStack.isEmpty() && offhandStack.getItem() == Items.TOTEM_OF_UNDYING;
   }
}
