package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class SetupHotbar extends Module {
   private final SettingGroup sg = this.settings.getDefaultGroup();
   private final Setting<SetupHotbar.Profile> selectedProfile = this.sg
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("profile")).description("Chọn hotbar profile muốn áp dụng."))
               .defaultValue(SetupHotbar.Profile.Profile_1))
            .build()
      );
   private final List<List<Setting<Item>>> profiles = new ArrayList<>();

   public SetupHotbar() {
      super(AddonTemplate.Student_pvp, "setup-hotbar", "Fill hotbar with selected profile.");

      for (int p = 0; p < 5; p++) {
         int profileIndex = p;
         SettingGroup group = this.settings.createGroup("Profile " + (p + 1));
         List<Setting<Item>> slots = new ArrayList<>();

         for (int s = 1; s <= 9; s++) {
            slots.add(
               group.add(
                  ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                                 .name("slot-" + s))
                              .description("Item cho slot " + s))
                           .defaultValue(Items.AIR))
                        .visible(() -> ((SetupHotbar.Profile)this.selectedProfile.get()).ordinal() == profileIndex))
                     .build()
               )
            );
         }

         this.profiles.add(slots);
      }
   }

   public void onActivate() {
      if (this.mc.player != null) {
         int idx = ((SetupHotbar.Profile)this.selectedProfile.get()).ordinal();
         List<Setting<Item>> chosen = this.profiles.get(idx);

         for (int i = 0; i < 9; i++) {
            this.fill(i, (Item)chosen.get(i).get());
         }

         this.toggle();
      }
   }

   private void fill(int hotbarSlot, Item item) {
      if (item != null && item != Items.AIR) {
         int invSlot = InvUtils.find(new Item[]{item}).slot();
         if (invSlot != -1) {
            InvUtils.move().from(invSlot).toHotbar(hotbarSlot);
         }
      }
   }

   public enum Profile {
      Profile_1,
      Profile_2,
      Profile_3,
      Profile_4,
      Profile_5;
   }
}
