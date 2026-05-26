package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;

public class TotemSize extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   public final Setting<Double> scale = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("scale")).description("Size totem pop.")).defaultValue(1.0).min(0.1).sliderMax(2.0).build());

   public TotemSize() {
      super(AddonTemplate.Student_pvp, "totem-size", "Size totem pop.");
   }
}
