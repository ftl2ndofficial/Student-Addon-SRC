package com.student.addon;

import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.commands.Commands;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.text.Style;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import org.slf4j.Logger;

/* JADX INFO: renamed from: o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StudentAddon.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:o.class */
public class StudentAddon_o extends MeteorAddon {
    public static final Logger nC;
    public static final File nN;
    public static final Category ql;
    public static final Category xS;
    public static final Category fQ;
    public static final HudGroup vg;
    private static boolean er;
    private static String wb;
    private static String kS;
    private static String bw;
    private static final File aH;
    private static final ScheduledExecutorService aN;
    private static CallSite ap(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Invalid key: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite aq(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "-";
        objArr[1] = "-";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite ar(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "http://93.115.101.149:15869/api/verify?key=";
        objArr[1] = "&hwid=";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite as(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "License invalid: ";
        objArr[1] = ". Please re-enter key with .key <key>.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    static {
        nC = LogUtils.getLogger();
        nN = FabricLoader.getInstance().getGameDir().resolve("student-addon").toFile();
        ql = new Category("Student");
        xS = new Category("Student pvp");
        fQ = new Category("Student esp");
        vg = new HudGroup("Student");
        er = 0;
        wb = "unknown";
        kS = null;
        bw = null;
        aH = new File(nN, "key.dat");
        aN = Executors.newSingleThreadScheduledExecutor();
    }

    public static boolean Z() {
        return er;
    }

    public void onInitialize() {
        MeteorClient.EVENT_BUS.registerLambdaFactory(wP[13], (lookupInMethod, klass) -> {
            return MethodHandles.privateLookupIn(klass, MethodHandles.lookup());
        });
        nC.info("Student Addon initializing...");
        ad();
        new Thread(() -> {
            if (!nN.exists()) {
                nN.mkdirs();
            }
            String a = ah();
            if (a != null && !a.isEmpty() && al(a)) {
                er = 1;
                bw = a;
            }
        }, "student-license-check").start();
        ae();
        Commands.add(new StudentAddon_m(this, "key", "Enter license key", new String[0]));
        Commands.add(new StudentAddon_n(this, "getkey", "Get your license key link", new String[0]));
    }

    public static String aa() {
        return wb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ab(String key) {
        er = 1;
        bw = key;
        ai(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    static void ac() {
        String a = "http://93.115.101.149:15869/";
        MutableText class_5250VarMethod_10862 = Text.literal("[Click here to copy key link]").setStyle(Style.EMPTY.withClickEvent(new ClickEvent.class_10606(a)));
        if (MinecraftClient.getInstance().player != null) {
            MinecraftClient.getInstance().player.sendMessage(class_5250VarMethod_10862, 0);
        }
    }

    private static void ad() {
        Hud.get().register(StatsHud.Bw);
        Modules.get().add(new EntityNotifier());
        Modules.get().add(new ItemSwap());
        Modules.get().add(new AutoFillItem());
        Modules.get().add(new CommandPlayerList());
        Modules.get().add(new RTPFinderBase());
        Modules.get().add(new BlockAttackEntity());
        Modules.get().add(new ShopBuyer());
        Modules.get().add(new AHSeller());
        Modules.get().add(new AntiTrap());
        Modules.get().add(new CrystalLegit());
        Modules.get().add(new AutoOrder());
        Modules.get().add(new HighPing());
        Modules.get().add(new FakeNotifier());
        Modules.get().add(new SetupHotbar());
        Modules.get().add(new DropHotbar());
        Modules.get().add(new AutoLogin());
        Modules.get().add(new SpawnerProtect());
        Modules.get().add(new KeyPearl());
        Modules.get().add(new AutoSell());
        Modules.get().add(new AnchorMacro());
        Modules.get().add(new StudentFreeCam());
        Modules.get().add(new AutoInvTotem());
        Modules.get().add(new FakeScoreboard());
        Modules.get().add(new AutoWalk());
        Modules.get().add(new AutoMine());
        Modules.get().add(new SafeWalk());
        Modules.get().add(new AutoFirework());
        Modules.get().add(new TNTMinecartMacro());
        Modules.get().add(new ClusterFinder());
        Modules.get().add(new DropItemGui());
        Modules.get().add(new TunnelFinderBase());
        Modules.get().add(new ChunkFinder());
        Modules.get().add(new CustomCrosshair());
        Modules.get().add(new AutoJoin());
        Modules.get().add(new DropItem());
        Modules.get().add(new FreezePlayer());
        Modules.get().add(new TotemSize());
        Modules.get().add(new SwingHand());
        Modules.get().add(new TrapBuild());
        Modules.get().add(new CrafterSetup());
        Modules.get().add(new MaceElytraMacro());
        Modules.get().add(new WindPearlMacro());
        Modules.get().add(new ChatColorPicker());
        Modules.get().add(new SpawnerDropper());
        Modules.get().add(new MaceKiller());
        Modules.get().add(new AhSniper());
        Modules.get().add(new StudentAura());
        Modules.get().add(new AutoBuff());
        Modules.get().add(new GrownFarmEsp());
        Modules.get().add(new BedrockVoidESP());
        Modules.get().add(new TreeFarm());
        Modules.get().add(new ArrowDamage());
        Modules.get().add(new AimAssist());
        Modules.get().add(new MushroomFarm());
        Modules.get().add(new AutoTotemStudent());
        Modules.get().add(new SpawnerOrder());
        Modules.get().add(new TunnelESP());
        Modules.get().add(new EntityHider());
        Modules.get().add(new StealItems());
        Modules.get().add(new KelpESP());
        Modules.get().add(new AutoSex());
        Modules.get().add(new RegionMap());
        Modules.get().add(new FastMoveItem());
        Modules.get().add(new SortInventory());
        Modules.get().add(new BedrockPocketESP());
        Modules.get().add(new BerryFarm());
        Modules.get().add(new Dupe());
        Modules.get().add(new CocoaFarm());
        Modules.get().add(new CropFarm());
        Modules.get().add(new GrassBoneMealFarm());
        Modules.get().add(new HopperSetup());
        Modules.get().add(new AutoCraft());
        Modules.get().add(new AutoEnchant());
        Modules.get().add(new FakePay());
        Modules.get().add(new PhantomHand());
        Modules.get().add(new SpawnerESP());
        Modules.get().add(new AutoMinePlus());
    }

    private static void ae() {
        FreezePlayer.scheduleAtFixedRate(() -> {
            if (!er || bw == null) {
                return;
            }
            boolean a = al(bw);
            if (!a) {
                er = 0;
                if (MinecraftClient.getInstance().player != null) {
                    MinecraftClient.getInstance().player.sendMessage(Text.literal((String) as(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001\u0002").dynamicInvoker().invoke(wb) /* invoke-custom */), 0);
                }
            }
        }, 30L, 30L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    public static void af(String key) {
        if (er) {
            MinecraftClient.getInstance().player.sendMessage(Text.literal("You already have a valid key!"), 0);
            return;
        }
        String a = key.trim();
        if (a.isEmpty()) {
            MinecraftClient.getInstance().player.sendMessage(Text.literal("Please enter a key!"), 0);
            return;
        }
        if (al(a)) {
            er = 1;
            bw = a;
            ai(a);
            MinecraftClient.getInstance().player.sendMessage(Text.literal("Valid key!"), 0);
            return;
        }
        MinecraftClient.getInstance().player.sendMessage(Text.literal((String) ap(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(wb) /* invoke-custom */), 0);
    }

    private static SecretKeySpec ag() {
        try {
            String a = aj();
            MessageDigest b = MessageDigest.getInstance("SHA-256");
            byte[] c = b.digest(a.getBytes(StandardCharsets.UTF_8));
            byte[] d = new byte[16];
            System.arraycopy(c, 0, d, 0, 16);
            return new SecretKeySpec(d, "AES");
        } catch (Exception e) {
            return null;
        }
    }

    private static String ah() {
        try {
            if (!EntityHider.exists()) {
                return null;
            }
            byte[] a = Files.readAllBytes(EntityHider.toPath());
            Cipher b = Cipher.getInstance("AES");
            b.init(2, ag());
            return new String(b.doFinal(a), StandardCharsets.UTF_8).trim();
        } catch (Exception e) {
            return null;
        }
    }

    private static void ai(String key) {
        try {
            if (!nN.exists()) {
                nN.mkdirs();
            }
            Cipher a = Cipher.getInstance("AES");
            a.init(1, ag());
            Files.write(EntityHider.toPath(), a.doFinal(key.getBytes(StandardCharsets.UTF_8)), new OpenOption[0]);
        } catch (Exception e) {
        }
    }

    public static String aj() {
        Process g;
        if (kS != null) {
            return kS;
        }
        String n = System.getProperty("java.vm.name", wP[13]).toLowerCase();
        if (((n.contains("dalvik") || n.contains("art")) ? 1: 0) != 0) {
            String a = ak();
            if (a != null) {
                kS = a;
                return kS;
            }
            kS = UUID.randomUUID().toString();
            return kS;
        }
        String i = null;
        try {
            try {
                String f = System.getProperty("os.name", wP[13]).toLowerCase();
                if (f.contains("win")) {
                    g = Runtime.getRuntime().exec("wmic baseboard get serialnumber");
                } else if (f.contains("mac")) {
                    Runtime runtime = Runtime.getRuntime();
                    String[] strArr = new String[3];
                    strArr[0] = "sh";
                    strArr[1] = "-c";
                    strArr[2] = "ioreg -l | grep IOPlatformSerialNumber";
                    g = runtime.exec(strArr);
                } else {
                    Runtime runtime2 = Runtime.getRuntime();
                    String[] strArr2 = new String[3];
                    strArr2[0] = "sh";
                    strArr2[1] = "-c";
                    strArr2[2] = "cat /sys/class/dmi/id/board_serial";
                    g = runtime2.exec(strArr2);
                }
                BufferedReader e = new BufferedReader(new InputStreamReader(g.getInputStream()));
                while (true) {
                    try {
                        String d = e.readLine();
                        if (d == null) {
                            break;
                        }
                        String d2 = d.trim();
                        if (!d2.isEmpty() && !d2.equalsIgnoreCase("SerialNumber") && !d2.equals("To be filled by O.E.M.")) {
                            i = d2;
                            break;
                        }
                    } catch (Throwable th) {
                        try {
                            e.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                e.close();
            } catch (Exception e2) {
            }
            if (i == null || i.isEmpty()) {
                i = (String) aq(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class, String.class), "\u0001\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(System.getProperty("os.name"), System.getProperty("user.name"), System.getProperty("user.home")) /* invoke-custom */;
            }
            MessageDigest j = MessageDigest.getInstance("SHA-256");
            byte[] k = j.digest(i.getBytes(StandardCharsets.UTF_8));
            StringBuilder l = new StringBuilder();
            int length = k.length;
            for (int i2 = 0; i2 < length; i2++) {
                byte h = k[i2];
                String str = "%02x";
                Object[] objArr = new Object[1];
                objArr[0] = Byte.valueOf(h);
                l.append(String.format(str, objArr));
            }
            kS = l.toString();
            return kS;
        } catch (Exception e3) {
            kS = UUID.randomUUID().toString();
            return kS;
        }
    }

    private static String ak() {
        try {
            StringBuilder i = new StringBuilder();
            try {
                String d = Files.readString(Path.of("/proc/cpuinfo", new String[0]));
                String[] strArrSplit = d.split("\n");
                int length = strArrSplit.length;
                for (int i2 = 0; i2 < length; i2++) {
                    String c = strArrSplit[i2];
                    String b = c.toLowerCase();
                    if (b.contains("serial") || b.contains("hardware") || b.contains("revision")) {
                        String[] a = c.split(":");
                        if (a.length > 1) {
                            i.append(a[1].trim());
                        }
                    }
                }
            } catch (Exception e) {
            }
            i.append(System.getProperty("os.version", wP[13]));
            i.append(System.getProperty("os.arch", wP[13]));
            i.append(System.getProperty("java.vm.version", wP[13]));
            if (i.length() > 0) {
                MessageDigest f = MessageDigest.getInstance("SHA-256");
                byte[] g = f.digest(i.toString().getBytes(StandardCharsets.UTF_8));
                StringBuilder h = new StringBuilder();
                int length2 = g.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    byte e2 = g[i3];
                    String str = "%02x";
                    Object[] objArr = new Object[1];
                    objArr[0] = Byte.valueOf(e2);
                    h.append(String.format(str, objArr));
                }
                return h.toString();
            }
            return null;
        } catch (Exception e3) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean al(String key) {
        try {
            String a = aj();
            HttpClient b = HttpClient.newHttpClient();
            HttpRequest c = HttpRequest.newBuilder().uri(URI.create((String) ar(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(URLEncoder.encode(key, StandardCharsets.UTF_8), URLEncoder.encode(a, StandardCharsets.UTF_8)) /* invoke-custom */)).GET().build();
            HttpResponse<String> d = b.send(c, HttpResponse.BodyHandlers.ofString());
            if (((String) d.body()).contains("\"valid\":true")) {
                return 1;
            }
            if (((String) d.body()).contains("key_expired")) {
                wb = "Key expired";
            } else if (((String) d.body()).contains("hwid_mismatch")) {
                wb = "HWID mismatch";
            } else if (((String) d.body()).contains("key_not_found")) {
                wb = "Key not found";
            } else {
                wb = "Unknown error";
            }
            return 0;
        } catch (Exception e) {
            wb = "Network error";
            return 0;
        }
    }

    public void onRegisterCategories() {
        Modules.registerCategory(ql);
        Modules.registerCategory(xS);
        Modules.registerCategory(fQ);
    }

    public String getPackage() {
        return "com.student.addon";
    }

    public GithubRepo getRepo() {
        return new GithubRepo("MeteorDevelopment", "meteor-addon-template");
    }
}
