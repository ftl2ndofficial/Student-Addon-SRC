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
import java.util.Objects;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

/* JADX INFO: renamed from: aq, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommandPlayerList.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:aq.class */
public class CommandPlayerList extends Module {
    private final SettingGroup dt;
    private final Setting<CommandPlayerList_ap> ds;
    private final Setting<Boolean> hc;
    private final Setting<String> xg;
    private final Setting<String> xX;
    private final Setting<String> bd;
    private final Setting<Integer> Ev;
    private List<String> pW;
    private int pJ;
    private long wA;
    private static CallSite iY(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = " ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite iZ(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = " ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite ja(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "/";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public CommandPlayerList() {
        super(StudentAddon_o.ql, "command-player-list", "Send command to a list of players loaded from file or server");
        this.dt = this.settings.getDefaultGroup();
        this.ds = this.dt.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode")).defaultValue(CommandPlayerList_ap.jv)).build());
        this.hc = this.dt.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("file-list")).description("Bật: lấy danh sách từ file txt | Tắt: lấy danh sách người chơi trên server")).defaultValue(Boolean.valueOf(0))).build());
        this.xg = this.dt.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("base-command")).description("Lệnh trước tên, ví dụ: bal")).defaultValue("bal")).build());
        this.xX = this.dt.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("suffix")).description("Text thêm sau tên player")).defaultValue(Cc[0])).build());
        SettingGroup settingGroup = this.dt;
        StringSetting.Builder builder = (StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("file-name")).description("Tên file txt trong thư mục .minecraft (ví dụ: names.txt)")).defaultValue("names.txt");
        Setting<Boolean> setting = this.hc;
        Objects.requireNonNull(setting);
        this.bd = settingGroup.add(((StringSetting.Builder) builder.visible(setting::get)).build());
        this.Ev = this.dt.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay-ms")).defaultValue(Integer.valueOf(1500))).min(500).sliderMax(5000).build());
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.pW = new ArrayList();
        this.pJ = 0;
        this.wA = 0L;
        if (((Boolean) this.hc.get()).booleanValue()) {
            Path e = MinecraftClient.getInstance().runDirectory.toPath().resolve((String) this.bd.get());
            if (!Files.exists(e, new LinkOption[0])) {
                toggle();
                return;
            }
            try {
                List<String> c = Files.readAllLines(e);
                for (String b : c) {
                    String a = b.trim();
                    if (!a.isEmpty()) {
                        this.pW.add(a);
                    }
                }
                if (this.pW.isEmpty()) {
                    toggle();
                    return;
                }
                return;
            } catch (IOException e2) {
                toggle();
                return;
            }
        }
        if (this.mc.getNetworkHandler() == null) {
            toggle();
            return;
        }
        for (PlayerListEntry g : this.mc.getNetworkHandler().getPlayerList()) {
            String f = g.getProfile().name();
            if (f != null && !f.isEmpty()) {
                this.pW.add(f);
            }
        }
        if (this.pW.isEmpty()) {
            toggle();
        }
    }

    @EventHandler
    private void iX(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.pW.isEmpty()) {
            return;
        }
        long b = System.currentTimeMillis();
        if (b - this.wA < ((Integer) this.Ev.get()).intValue()) {
            return;
        }
        if (this.pJ >= this.pW.size()) {
            toggle();
            return;
        }
        String c = this.pW.get(this.pJ);
        String d = ((String) this.xX.get()).isEmpty() ? Cc[0] : (String) iZ(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke((String) this.xX.get()) /* invoke-custom */;
        String e = (String) iY(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class, String.class), "\u0001\u0002\u0001\u0001").dynamicInvoker().invoke(((String) this.xg.get()).trim(), c, d) /* invoke-custom */;
        switch (((CommandPlayerList_ap) this.ds.get()).ordinal()) {
            case 0:
                this.mc.player.networkHandler.sendChatMessage((String) ja(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(e.trim()) /* invoke-custom */);
                break;
            case 1:
                this.mc.player.networkHandler.sendChatCommand(e.trim());
                break;
        }
        this.wA = b;
        this.pJ += 1;
    }
}
