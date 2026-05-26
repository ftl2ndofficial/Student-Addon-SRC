package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class AutoLogin extends Module {
   private final SettingGroup sg = this.settings.getDefaultGroup();
   private final Setting<List<String>> accounts = this.sg
      .add(((Builder)((Builder)((Builder)new Builder().name("accounts")).description("name:password")).defaultValue(List.of("name:password"))).build());
   private boolean logged = false;

   public AutoLogin() {
      super(AddonTemplate.Student, "Auto Login", "Auto login when join server.");
   }

   public void onActivate() {
      this.logged = false;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (!this.logged) {
            this.logged = true;
            String playerName = this.mc.player.method_5477().getString();
            String password = this.findPassword(playerName);
            if (password != null) {
               this.mc.player.networkHandler.sendChatCommand("l " + password);
            }
         }
      }
   }

   private String findPassword(String name) {
      for (String entry : (List)this.accounts.get()) {
         String[] split = entry.trim().split(":", 2);
         if (split.length == 2 && split[0].trim().equalsIgnoreCase(name)) {
            return split[1].trim();
         }
      }

      return null;
   }
}
