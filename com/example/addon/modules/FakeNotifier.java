package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class FakeNotifier extends Module {
   private final SettingGroup sg = this.settings.getDefaultGroup();
   private final Setting<String> text = this.sg.add(((Builder)((Builder)new Builder().name("TEXT")).defaultValue("Student addon on top")).build());
   private final Setting<Boolean> useOnlinePlayers = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("use-online-players"))
               .defaultValue(true))
            .build()
      );
   private final Setting<String> customNames = this.sg
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("custom-names (,)")).defaultValue("Player1,Player2"))
               .visible(() -> !(Boolean)this.useOnlinePlayers.get()))
            .build()
      );
   private final Setting<Boolean> loop = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("loop"))
               .defaultValue(false))
            .build()
      );
   private final Setting<Integer> repeatTimes = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("repeat-times (-1 = infinite)"))
                  .defaultValue(1))
               .min(-1)
               .sliderMax(50)
               .visible(this.loop::get))
            .build()
      );
   private final Setting<Double> delaySeconds = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("delay-seconds"))
               .defaultValue(1.0)
               .min(0.1)
               .sliderMin(0.1)
               .sliderMax(10.0)
               .visible(this.loop::get))
            .build()
      );
   private final Random random = new Random();
   private int sent = 0;
   private double tickCounter = 0.0;

   public FakeNotifier() {
      super(AddonTemplate.Student, "Fake Notifier", "Custom colored fake notifier.");
   }

   public void onActivate() {
      this.sent = 0;
      this.tickCounter = 0.0;
      if (!(Boolean)this.loop.get()) {
         this.send();
         this.toggle();
      }
   }

   @EventHandler
   private void onTick(Pre event) {
      if ((Boolean)this.loop.get()) {
         if (this.mc.player != null) {
            this.tickCounter++;
            if (this.tickCounter >= (Double)this.delaySeconds.get() * 20.0) {
               this.tickCounter = 0.0;
               if ((Integer)this.repeatTimes.get() != -1) {
                  if (this.sent >= (Integer)this.repeatTimes.get()) {
                     this.toggle();
                     return;
                  }

                  this.sent++;
               }

               this.send();
            }
         }
      }
   }

   private void send() {
      String player = this.getRandomName();
      String raw = ((String)this.text.get()).replace("{player}", player);
      this.mc.player.method_7353(this.parseColors(raw), false);
   }

   private String getRandomName() {
      if ((Boolean)this.useOnlinePlayers.get() && this.mc.getNetworkHandler() != null) {
         List<PlayerListEntry> list = new ArrayList<>(this.mc.getNetworkHandler().getPlayerList());
         if (!list.isEmpty()) {
            return list.get(this.random.nextInt(list.size())).getProfile().name();
         }
      }

      String[] names = ((String)this.customNames.get()).split(",");
      return names[this.random.nextInt(names.length)].trim();
   }

   private MutableText parseColors(String input) {
      MutableText result = Text.empty();
      int currentColor = 16777215;
      StringBuilder buffer = new StringBuilder();

      for (int i = 0; i < input.length(); i++) {
         char c = input.charAt(i);
         if (c == '&' && i + 1 < input.length()) {
            if (buffer.length() > 0) {
               int color = currentColor;
               result.append(Text.literal(buffer.toString()).styled(style -> style.withColor(color)));
               buffer.setLength(0);
            }

            currentColor = this.getColor(input.charAt(i + 1));
            i++;
         } else {
            buffer.append(c);
         }
      }

      if (buffer.length() > 0) {
         int color = currentColor;
         result.append(Text.literal(buffer.toString()).styled(style -> style.withColor(color)));
      }

      return result;
   }

   private int getColor(char code) {
      return switch (Character.toLowerCase(code)) {
         case '0' -> 0;
         case '1' -> 170;
         case '2' -> 43520;
         case '3' -> 43690;
         case '4' -> 11141120;
         case '5' -> 11141290;
         case '6' -> 16755200;
         case '7' -> 11184810;
         case '8' -> 5592405;
         case '9' -> 5592575;
         default -> 16777215;
         case 'a' -> 5635925;
         case 'b' -> 5636095;
         case 'c' -> 16733525;
         case 'd' -> 16733695;
         case 'e' -> 16777045;
         case 'f' -> 16777215;
      };
   }
}
