package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;

public class ChatColorPicker extends Module {
   private final SettingGroup sg = this.settings.getDefaultGroup();
   private final Setting<Boolean> copyToClipboard = this.sg.add(((Builder)((Builder)new Builder().name("copy-to-clipboard")).defaultValue(true)).build());
   private final Setting<Boolean> autoDisable = this.sg.add(((Builder)((Builder)new Builder().name("auto-disable")).defaultValue(true)).build());
   private volatile Style lastHoveredStyle = null;
   private boolean waitingForClick = false;
   private boolean wasPressed = false;

   public ChatColorPicker() {
      super(AddonTemplate.Student, "Chat-Color-Picker", "Click vào text trong chat để lấy màu HEX.");
   }

   public void onActivate() {
      this.lastHoveredStyle = null;
      this.waitingForClick = false;
      this.wasPressed = false;
   }

   public void captureStyle(Style style) {
      this.lastHoveredStyle = style;
   }

   public boolean isWaitingForClick() {
      return true;
   }

   public void onMouseClick() {
      if (this.lastHoveredStyle != null) {
         TextColor textColor = this.lastHoveredStyle.getColor();
         if (textColor != null) {
            int rgb = textColor.getRgb() & 16777215;
            String mcCode = "&#" + String.format("%06X", rgb);
            if ((Boolean)this.copyToClipboard.get()) {
               this.mc.keyboard.setClipboard(mcCode);
            }

            if ((Boolean)this.autoDisable.get()) {
               this.toggle();
            }

            this.lastHoveredStyle = null;
         }
      }
   }
}
