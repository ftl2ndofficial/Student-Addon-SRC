package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.PlayerListEntry;

public class CommandPlayerList extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<CommandPlayerList.Mode> mode = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("mode")).defaultValue(CommandPlayerList.Mode.Command)).build());
   private final Setting<String> baseCommand = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("base-command"))
               .defaultValue("tpa "))
            .build()
      );
   private final Setting<String> suffix = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                     .name("suffix"))
                  .description("Text added after player name"))
               .defaultValue(""))
            .build()
      );
   private final Setting<Integer> delay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("delay-ms"))
               .defaultValue(1500))
            .min(500)
            .sliderMax(5000)
            .build()
      );
   private List<String> players;
   private int index;
   private long lastSend;

   public CommandPlayerList() {
      super(AddonTemplate.Student, "command-player-list", "Send command/chat to all players with suffix and random order");
   }

   public void onActivate() {
      this.players = new ArrayList<>();
      this.index = 0;
      this.lastSend = 0L;
      if (this.mc.player != null && this.mc.getNetworkHandler() != null) {
         for (PlayerListEntry entry : this.mc.getNetworkHandler().getPlayerList()) {
            String name = entry.getProfile().name();
            if (!name.equals(this.mc.player.method_7334().name())) {
               this.players.add(name);
            }
         }

         if (this.players.isEmpty()) {
            this.error("No players found.", new Object[0]);
            this.toggle();
         } else {
            Collections.shuffle(this.players);
         }
      } else {
         this.toggle();
      }
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && !this.players.isEmpty()) {
         long now = System.currentTimeMillis();
         if (now - this.lastSend >= ((Integer)this.delay.get()).intValue()) {
            if (this.index >= this.players.size()) {
               this.index = 0;
            }

            String player = this.players.get(this.index);
            String extra = ((String)this.suffix.get()).isEmpty() ? "" : " " + (String)this.suffix.get();
            String msg = (String)this.baseCommand.get() + player + extra;
            switch ((CommandPlayerList.Mode)this.mode.get()) {
               case Chat:
                  this.mc.player.networkHandler.sendChatMessage("/" + msg.trim());
                  break;
               case Command:
                  this.mc.getNetworkHandler().sendChatCommand(msg.trim());
            }

            this.lastSend = now;
            this.index++;
         }
      }
   }

   public enum Mode {
      Chat,
      Command;
   }
}
