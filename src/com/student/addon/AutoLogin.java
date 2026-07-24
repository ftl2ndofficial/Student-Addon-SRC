package com.student.addon;

import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

/* JADX INFO: compiled from: AutoLogin.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoLogin.class */
public class AutoLogin extends Module {
    private final SettingGroup m;
    private final Setting<String> oQ;
    private final Setting<List<String>> cP;
    private List<String[]> gw;
    private boolean gD;
    private static CallSite dd(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "l ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    public AutoLogin() {
        super(StudentAddon_o.ql, "Auto Login", "Auto login when join server.");
        this.m = this.settings.getDefaultGroup();
        this.oQ = this.m.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("file-name")).description("Tên file txt trong thư mục .minecraft (ví dụ: accounts.txt). Để trống nếu không dùng file.")).defaultValue("accounts.txt")).build());
        this.cP = this.m.add(((StringListSetting.Builder) ((StringListSetting.Builder) new StringListSetting.Builder().name("accounts")).description("Manual accounts, format: name:password")).build());
        this.gw = new ArrayList();
        this.gD = 0;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.gD = 0;
        this.gw = new ArrayList();
        String h = ((String) this.oQ.get()).trim();
        if (!h.isEmpty()) {
            Path e = MinecraftClient.getInstance().runDirectory.toPath().resolve(h);
            if (Files.exists(e, new LinkOption[0])) {
                try {
                    List<String> d = Files.readAllLines(e);
                    for (String c : d) {
                        String a = c.trim();
                        if (!a.isEmpty()) {
                            String[] b = a.split(":", 2);
                            if (b.length == 2L) {
                                List<String[]> list = this.gw;
                                String[] strArr = new String[2];
                                strArr[0] = b[0].trim();
                                strArr[1] = b[1].trim();
                                list.add(strArr);
                            }
                        }
                    }
                } catch (IOException e2) {
                }
            }
        }
        for (String g : (List) this.cP.get()) {
            String[] f = g.trim().split(":", 2);
            if (f.length == 2L) {
                List<String[]> list2 = this.gw;
                String[] strArr2 = new String[2];
                strArr2[0] = f[0].trim();
                strArr2[1] = f[1].trim();
                list2.add(strArr2);
            }
        }
        if (this.gw.isEmpty()) {
            toggle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void db(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null || this.gD) {
            return;
        }
        this.gD = 1;
        String b = this.mc.player.getName().getString();
        String c = dc(b);
        if (c != null) {
            this.mc.player.networkHandler.sendChatCommand((String) dd(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(c) /* invoke-custom */);
        }
    }

    private String dc(String name) {
        for (String[] a : this.gw) {
            if (a[0].equalsIgnoreCase(name)) {
                return a[1];
            }
        }
        return null;
    }
}
