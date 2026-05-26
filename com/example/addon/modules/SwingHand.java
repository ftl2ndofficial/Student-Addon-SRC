package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;

public class SwingHand extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   public final Setting<Double> scale = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("scale")).description("Kích cỡ tay.")).defaultValue(0.75).min(0.1).sliderMax(2.0).build());
   public final Setting<Double> speed = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("speed")).description("Tốc độ swing.")).defaultValue(100.0).min(1.0).sliderMax(2000.0).build());
   public final Setting<Double> xPos = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("x-pos")).description("Vị trí X.")).defaultValue(0.7).sliderMin(-2.0).sliderMax(2.0).build());
   public final Setting<Double> yPos = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("y-pos")).description("Vị trí Y.")).defaultValue(-0.4).sliderMin(-2.0).sliderMax(2.0).build());
   public final Setting<Double> zPos = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("z-pos")).description("Vị trí Z.")).defaultValue(-0.85).sliderMin(-2.0).sliderMax(2.0).build());
   public final Setting<Double> rotX = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("rot-x")).description("Xoay X.")).defaultValue(0.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> rotY = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("rot-y")).description("Xoay Y.")).defaultValue(-13.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> rotZ = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("rot-z")).description("Xoay Z.")).defaultValue(8.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> xSwingRot = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("x-swing-rot")).description("Xoay swing X.")).defaultValue(-55.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> ySwingRot = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("y-swing-rot")).description("Xoay swing Y.")).defaultValue(0.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> zSwingRot = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("z-swing-rot")).description("Xoay swing Z.")).defaultValue(90.0).sliderMin(-180.0).sliderMax(180.0).build());

   public SwingHand() {
      super(AddonTemplate.Student, "swing-hand", "Tuỳ chỉnh swing tay.");
   }
}
