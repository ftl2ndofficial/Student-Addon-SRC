package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.HashSet;
import java.util.Set;
import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.pressable.WButton;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ColorSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.text.Text;

public class CustomCrosshair extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   public final Setting<SettingColor> color = this.sgGeneral.add(((Builder)new Builder().name("color")).defaultValue(new SettingColor(255, 255, 255)).build());
   public final Setting<Integer> pixelScale = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("scale"))
               .defaultValue(2))
            .min(1)
            .sliderMax(10)
            .build()
      );
   public final Set<String> pixels = new HashSet<>();

   public CustomCrosshair() {
      super(AddonTemplate.Student, "custom-crosshair", "Draw your own crosshair.");
   }

   public WWidget getWidget(GuiTheme theme) {
      WButton button = theme.button("Open Editor");
      button.action = () -> this.mc.setScreen(new CustomCrosshair.CrosshairEditorScreen(this));
      return button;
   }

   public void renderMixin(DrawContext context) {
      if (!this.pixels.isEmpty() && !this.mc.getDebugHud().shouldShowDebugHud()) {
         float centerX = this.mc.getWindow().getScaledWidth() / 2.0F;
         float centerY = this.mc.getWindow().getScaledHeight() / 2.0F;
         int scale = (Integer)this.pixelScale.get();
         int packed = ((SettingColor)this.color.get()).getPacked();

         for (String pixel : this.pixels) {
            String[] coords = pixel.split(",");
            int x = Integer.parseInt(coords[0]);
            int y = Integer.parseInt(coords[1]);
            int rx = (int)(centerX + x * scale - scale / 2.0F);
            int ry = (int)(centerY + y * scale - scale / 2.0F);
            context.fill(rx, ry, rx + scale, ry + scale, packed);
         }
      }
   }

   public NbtCompound toTag() {
      NbtCompound tag = super.toTag();
      NbtList list = new NbtList();

      for (String pixel : this.pixels) {
         list.add(NbtString.of(pixel));
      }

      tag.put("pixels", list);
      return tag;
   }

   public Module fromTag(NbtCompound tag) {
      super.fromTag(tag);
      this.pixels.clear();
      tag.getList("pixels").ifPresent(list -> {
         for (int i = 0; i < list.size(); i++) {
            list.getString(i).ifPresent(this.pixels::add);
         }
      });
      return this;
   }

   private static class CrosshairEditorScreen extends Screen {
      private final CustomCrosshair module;
      private static final int HALF = 20;
      private static final int CELL = 15;
      private int heldButton = -1;

      public CrosshairEditorScreen(CustomCrosshair module) {
         super(Text.literal("Crosshair Editor"));
         this.module = module;
      }

      public void method_25394(DrawContext ctx, int mouseX, int mouseY, float delta) {
         super.method_25394(ctx, mouseX, mouseY, delta);
         if (this.heldButton != -1) {
            this.handleInput(mouseX, mouseY, this.heldButton);
         }

         int cx = this.field_22789 / 2;
         int cy = this.field_22790 / 2;
         ctx.fill(0, 0, this.field_22789, this.field_22790, -1879048192);

         for (int x = -20; x <= 20; x++) {
            for (int y = -20; y <= 20; y++) {
               int xPos = cx + x * 15 - 7;
               int yPos = cy + y * 15 - 7;
               int gridCol = x == 0 && y == 0 ? -2130754492 : 1090519039;
               ctx.fill(xPos, yPos, xPos + 15 - 1, yPos + 15 - 1, gridCol);
               if (this.module.pixels.contains(x + "," + y)) {
                  ctx.fill(xPos, yPos, xPos + 15 - 1, yPos + 15 - 1, ((SettingColor)this.module.color.get()).getPacked());
               }
            }
         }

         ctx.drawCenteredTextWithShadow(this.field_22793, "LMB: Draw  |  RMB: Erase  |  C: Clear", this.field_22789 / 2, 10, -1);
      }

      public boolean mouseClicked(double mouseX, double mouseY, int button) {
         this.heldButton = button;
         this.handleInput(mouseX, mouseY, button);
         return true;
      }

      public boolean mouseReleased(double mouseX, double mouseY, int button) {
         this.heldButton = -1;
         return true;
      }

      private void handleInput(double mouseX, double mouseY, int button) {
         int cx = this.field_22789 / 2;
         int cy = this.field_22790 / 2;
         int gridX = (int)Math.floor((mouseX - cx + 7.5) / 15.0);
         int gridY = (int)Math.floor((mouseY - cy + 7.5) / 15.0);
         if (Math.abs(gridX) <= 20 && Math.abs(gridY) <= 20) {
            String key = gridX + "," + gridY;
            if (button == 0) {
               this.module.pixels.add(key);
            } else if (button == 1) {
               this.module.pixels.remove(key);
            }
         }
      }

      public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
         if (keyCode == 67) {
            this.module.pixels.clear();
            return true;
         } else {
            return false;
         }
      }

      public boolean method_25421() {
         return false;
      }
   }
}
