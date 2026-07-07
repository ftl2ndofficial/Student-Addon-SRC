package com.student.addon.mixin;

import java.net.NetworkInterface;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class MixinTitleScreen {
   private static boolean keyChecked = false;

   @Inject(method = "method_25426", at = @At("HEAD"))
   private void onInit(CallbackInfo ci) {
      if (!keyChecked) {
         keyChecked = true;
         if (!StudentAddon3.Z()) {
            String hwid = getHwidDirect();
            MinecraftClient.getInstance().setScreen(new KeyScreen(hwid, (TitleScreen)this));
         }
      }
   }

   private static String getHwidDirect() {
      try {
         Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
         String raw = null;

         while (interfaces.hasMoreElements()) {
            NetworkInterface ni = interfaces.nextElement();
            byte[] mac = ni.getHardwareAddress();
            if (mac != null && mac.length > 0 && !ni.isLoopback() && !ni.isVirtual()) {
               StringBuilder sb = new StringBuilder();

               for (byte b : mac) {
                  sb.append(String.format("%02X", b));
               }

               raw = sb.toString();
               break;
            }
         }

         if (raw == null) {
            raw = System.getProperty("os.name") + "-" + System.getProperty("user.name") + "-" + System.getProperty("user.home");
         }

         MessageDigest digest = MessageDigest.getInstance("SHA-256");
         byte[] hash = digest.digest(raw.getBytes(StandardCharsets.UTF_8));
         StringBuilder sb = new StringBuilder();

         for (byte b : hash) {
            sb.append(String.format("%02x", b));
         }

         return sb.toString();
      } catch (Exception e) {
         return UUID.randomUUID().toString();
      }
   }
}
