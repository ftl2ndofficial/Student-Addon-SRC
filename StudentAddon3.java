import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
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
import meteordevelopment.meteorclient.commands.Command;
import meteordevelopment.meteorclient.commands.Commands;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.CopyToClipboard;
import org.slf4j.Logger;

public class StudentAddon3 extends MeteorAddon {
   public static final Logger vQ = LogUtils.getLogger();
   public static final File ET = FabricLoader.getInstance().getGameDir().resolve("student-addon").toFile();
   public static final Category Df = new Category("Student");
   public static final Category fB = new Category("Student pvp");
   public static final Category tq = new Category("Student esp");
   public static final HudGroup yu = new HudGroup("Student");
   private static boolean hG = false;
   private static String yQ = "unknown";
   private static String zr = null;
   private static String ou = null;
   private static final File uY = new File(ET, "key.dat");
   private static final ScheduledExecutorService mz = Executors.newSingleThreadScheduledExecutor();
   private static String[] BT = new String[63];

   public static boolean Z() {
      return hG;
   }

   public void onInitialize() {
      MeteorClient.EVENT_BUS.registerLambdaFactory("", (a, b) -> MethodHandles.privateLookupIn(b, MethodHandles.lookup()));
      vQ.info("Student Addon initializing...");
      ad();
      new Thread(() -> {
         if (!ET.exists()) {
            ET.mkdirs();
         }

         String a = ah();
         if (a != null && !a.isEmpty() && al(a)) {
            hG = true;
            ou = a;
         }
      }, "student-license-check").start();
      ae();
      Commands.add(new Command("key", "Enter license key") {
         private static String[] xg = new String[(int)1L];

         public void build(LiteralArgumentBuilder<CommandSource> builder) {
            a.then(argument("key", StringArgumentType.greedyString()).executes(ax -> {
               String b = (String)ax.getArgument("key", String.class);
               StudentAddon3.af(b);
               return (int)1L;
            }));
         }

         static {
            X();
         }

         private static String W(char[] var0, long var1, int var3) {
            int var4 = -117221424 ^ var3;

            for (int var5 = 0; var5 < var0.length; var5++) {
               int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
               int var8 = var7 ^ var3 - var5 * var0.length;
               var4 = -var8 * var3 | var5;
               var0[var5] = (char)(var0[var5] ^ var4);
               int var6 = var5 & (int)255L;
               var3 = var3 << var6 | var3 >>> -var6;
               var1 ^= var6;
            }

            return new String(var0);
         }

         private static void X() {
            xg[0] = W("셦堚跃".toCharArray(), 82060L, (int)325657969L);
         }
      });
      Commands.add(new Command("getkey", "Get your license key link") {
         public void build(LiteralArgumentBuilder<CommandSource> builder) {
            a.executes(ax -> {
               StudentAddon3.ac();
               return 1;
            });
         }
      });
   }

   public static String aa() {
      return yQ;
   }

   public static void ab(String key) {
      hG = (boolean)((int)1L);
      ou = a;
      ai(a);
   }

   private static void ac() {
      String a = aj();
      String b = a + "";
      Text c = Text.literal("[Click here to copy key link]").setStyle(Style.EMPTY.withClickEvent(new CopyToClipboard(b)));
      if (MinecraftClient.getInstance().player != null) {
         MinecraftClient.getInstance().player.method_7353(c, false);
      }
   }

   private static void ad() {
      Hud.get().register(StatsHud.Du);
      Modules.get().add(new EntityNotifier());
      Modules.get().add(new ItemSwap());
      Modules.get().add(new AutoFillItem());
      Modules.get().add(new CommandPlayerList1());
      Modules.get().add(new RTPFinderBase2());
      Modules.get().add(new BlockAttackEntity());
      Modules.get().add(new ShopBuyer5());
      Modules.get().add(new AHSeller());
      Modules.get().add(new AntiTrap());
      Modules.get().add(new CrystalLegit());
      Modules.get().add(new AutoOrder1());
      Modules.get().add(new HighPing());
      Modules.get().add(new FakeNotifier());
      Modules.get().add(new SetupHotbar1());
      Modules.get().add(new DropHotbar1());
      Modules.get().add(new AutoLogin());
      Modules.get().add(new SpawnerProtect1());
      Modules.get().add(new KeyPearl());
      Modules.get().add(new AutoSell());
      Modules.get().add(new AnchorMacro1());
      Modules.get().add(new StudentFreeCam());
      Modules.get().add(new AutoInvTotem());
      Modules.get().add(new FakeScoreboard());
      Modules.get().add(new AutoWalk());
      Modules.get().add(new AutoMine1());
      Modules.get().add(new SafeWalk());
      Modules.get().add(new AutoFirework());
      Modules.get().add(new TNTMinecartMacro());
      Modules.get().add(new ClusterFinder1());
      Modules.get().add(new DropItemGui());
      Modules.get().add(new TunnelFinderBase1());
      Modules.get().add(new ChunkFinder5());
      Modules.get().add(new CustomCrosshair1());
      Modules.get().add(new AutoJoin());
      Modules.get().add(new DropItem());
      Modules.get().add(new FreezePlayer());
      Modules.get().add(new TotemSize());
      Modules.get().add(new SwingHand());
      Modules.get().add(new TrapBuild1());
      Modules.get().add(new CrafterSetup());
      Modules.get().add(new MaceElytraMacro());
      Modules.get().add(new WindPearlMacro());
      Modules.get().add(new ChatColorPicker());
      Modules.get().add(new SpawnerDropper1());
      Modules.get().add(new MaceKiller());
      Modules.get().add(new AhSniper2());
      Modules.get().add(new StudentAura1());
      Modules.get().add(new AutoBuff2());
      Modules.get().add(new GrownFarmEsp2());
      Modules.get().add(new BedrockVoidESP());
      Modules.get().add(new TreeFarm5());
      Modules.get().add(new ArrowDamage());
      Modules.get().add(new AimAssist1());
      Modules.get().add(new MushroomFarm4());
      Modules.get().add(new AutoTotemStudent());
      Modules.get().add(new SpawnerOrder2());
      Modules.get().add(new TunnelESP2());
      Modules.get().add(new EntityHider());
      Modules.get().add(new StealItems1());
      Modules.get().add(new KelpESP());
      Modules.get().add(new AutoSex());
      Modules.get().add(new RegionMap2());
      Modules.get().add(new FastMoveItem());
      Modules.get().add(new SortInventory());
      Modules.get().add(new BedrockPocketESP2());
      Modules.get().add(new BerryFarm1());
      Modules.get().add(new Dupe());
      Modules.get().add(new CocoaFarm2());
      Modules.get().add(new CropFarm2());
      Modules.get().add(new GrassBoneMealFarm1());
      Modules.get().add(new HopperSetup1());
      Modules.get().add(new AutoCraft());
      Modules.get().add(new AutoEnchant1());
      Modules.get().add(new FakePay());
      Modules.get().add(new PhantomHand());
      Modules.get().add(new SpawnerESP4());
      Modules.get().add(new AutoMinePlus1());
   }

   private static void ae() {
      mz.scheduleAtFixedRate(() -> {
         if (hG && ou != null) {
            boolean a = al(ou);
            if (!a) {
               hG = (boolean)((int)0L);
               if (MinecraftClient.getInstance().player != null) {
                  MinecraftClient.getInstance().player.method_7353(Text.literal(yQ + ""), false);
               }
            }
         }
      }, 30L, 30L, TimeUnit.SECONDS);
   }

   public static void af(String key) {
      if (hG) {
         MinecraftClient.getInstance().player.method_7353(Text.literal("You already have a valid key!"), false);
      } else {
         a = a.trim();
         if (a.isEmpty()) {
            MinecraftClient.getInstance().player.method_7353(Text.literal("Please enter a key!"), (boolean)((int)0L));
         } else {
            if (al(a)) {
               hG = true;
               ou = a;
               ai(a);
               MinecraftClient.getInstance().player.method_7353(Text.literal("Valid key!"), false);
            } else {
               MinecraftClient.getInstance().player.method_7353(Text.literal(yQ + ""), (boolean)((int)0L));
            }
         }
      }
   }

   private static SecretKeySpec ag() {
      try {
         String a = aj();
         MessageDigest b = MessageDigest.getInstance("SHA-256");
         byte[] c = b.digest(a.getBytes(StandardCharsets.UTF_8));
         byte[] d = new byte[16];
         System.arraycopy(c, 0, d, 0, (int)16L);
         return new SecretKeySpec(d, "AES");
      } catch (Exception e) {
         return null;
      }
   }

   private static String ah() {
      try {
         if (!uY.exists()) {
            return null;
         }

         byte[] a = Files.readAllBytes(uY.toPath());
         Cipher b = Cipher.getInstance("AES");
         b.init(2, ag());
         return new String(b.doFinal(a), StandardCharsets.UTF_8).trim();
      } catch (Exception c) {
         return null;
      }
   }

   private static void ai(String key) {
      try {
         if (!ET.exists()) {
            ET.mkdirs();
         }

         Cipher a = Cipher.getInstance("AES");
         a.init(1, ag());
         Files.write(uY.toPath(), a.doFinal(b.getBytes(StandardCharsets.UTF_8)));
      } catch (Exception var2) {
      }
   }

   public static String aj() {
      if (zr != null) {
         return zr;
      }

      String n = System.getProperty("java.vm.name", "").toLowerCase();
      boolean o = (boolean)(!n.contains("dalvik") && !n.contains("art") ? 0 : (int)1L);
      if (o != 0) {
         String a = ak();
         if (a != null) {
            zr = a;
            return zr;
         } else {
            zr = UUID.randomUUID().toString();
            return zr;
         }
      } else {
         try {
            String i = null;

            try {
               String f = System.getProperty("os.name", "").toLowerCase();
               Process b;
               if (f.contains("win")) {
                  b = Runtime.getRuntime().exec("wmic baseboard get serialnumber");
               } else if (f.contains("mac")) {
                  Runtime var10000 = Runtime.getRuntime();
                  String[] var10001 = new String[3];
                  var10001[(int)0L] = "sh";
                  var10001[1] = "-c";
                  var10001[2] = "ioreg -l | grep IOPlatformSerialNumber";
                  b = var10000.exec(var10001);
               } else {
                  Runtime var20 = Runtime.getRuntime();
                  String[] var21 = new String[]{"sh", null, null};
                  var21[(int)1L] = "-c";
                  var21[2] = "cat /sys/class/dmi/id/board_serial";
                  b = var20.exec(var21);
               }

               String d;
               try (BufferedReader e = new BufferedReader(new InputStreamReader(b.getInputStream()))) {
                  while ((d = e.readLine()) != null) {
                     d = d.trim();
                     if (!d.isEmpty() && !d.equalsIgnoreCase("SerialNumber") && !d.equals("To be filled by O.E.M.")) {
                        i = d;
                        break;
                     }
                  }
               }
            } catch (Exception var12) {
            }

            if (i == null || i.isEmpty()) {
               i = System.getProperty("os.name") + System.getProperty("user.name") + System.getProperty("user.home");
            }

            MessageDigest j = MessageDigest.getInstance("SHA-256");
            byte[] k = j.digest(i.getBytes(StandardCharsets.UTF_8));
            StringBuilder l = new StringBuilder();
            byte[] var19 = k;
            int var7 = var19.length;

            for (int var8 = (int)0L; var8 < var7; var8++) {
               byte h = var19[var8];
               Object[] var10002 = new Object[1];
               var10002[(int)0L] = h;
               l.append(String.format("%02x", var10002));
            }

            zr = l.toString();
            return zr;
         } catch (Exception m) {
            zr = UUID.randomUUID().toString();
            return zr;
         }
      }
   }

   private static String ak() {
      try {
         StringBuilder i = new StringBuilder();

         try {
            String d = Files.readString(Path.of("/proc/cpuinfo"));

            for (String c : d.split("\n")) {
               String b = c.toLowerCase();
               if (b.contains("serial") || b.contains("hardware") || b.contains("revision")) {
                  String[] a = c.split(":");
                  if (a.length > 1) {
                     i.append(a[1].trim());
                  }
               }
            }
         } catch (Exception var8) {
         }

         i.append(System.getProperty("os.version", ""));
         i.append(System.getProperty("os.arch", ""));
         i.append(System.getProperty("java.vm.version", ""));
         if (i.length() > 0) {
            MessageDigest f = MessageDigest.getInstance("SHA-256");
            byte[] g = f.digest(i.toString().getBytes(StandardCharsets.UTF_8));
            StringBuilder h = new StringBuilder();
            byte[] var13 = g;
            int var14 = var13.length;

            for (int var15 = (int)0L; var15 < var14; var15++) {
               byte e = var13[var15];
               Object[] var10002 = new Object[(int)1L];
               var10002[(int)0L] = e;
               h.append(String.format("%02x", var10002));
            }

            return h.toString();
         }
      } catch (Exception var9) {
      }

      return null;
   }

   public static boolean al(String key) {
      try {
         String a = aj();
         HttpClient b = HttpClient.newHttpClient();
         HttpRequest c = HttpRequest.newBuilder()
            .uri(URI.create(URLEncoder.encode(f, StandardCharsets.UTF_8) + URLEncoder.encode(a, StandardCharsets.UTF_8)))
            .GET()
            .build();
         HttpResponse<String> d = b.send(c, BodyHandlers.ofString());
         if (d.body().contains("\"valid\":true")) {
            return true;
         }

         if (d.body().contains("key_expired")) {
            yQ = "Key expired";
         } else if (d.body().contains("hwid_mismatch")) {
            yQ = "HWID mismatch";
         } else if (d.body().contains("key_not_found")) {
            yQ = "Key not found";
         } else {
            yQ = "Unknown error";
         }

         return false;
      } catch (Exception e) {
         yQ = "Network error";
         return false;
      }
   }

   public void onRegisterCategories() {
      Modules.registerCategory(Df);
      Modules.registerCategory(fB);
      Modules.registerCategory(tq);
   }

   public String getPackage() {
      return "com.student.addon";
   }

   public GithubRepo getRepo() {
      return new GithubRepo("MeteorDevelopment", "meteor-addon-template");
   }

   static {
      av();
   }

   private static CallSite ap(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "http://93.115.101.149:15869/?hwid=";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite aq(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[0] = "Invalid key: ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite ar(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"-", null};
      var10004[(int)1L] = "-";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite as(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[0] = "http://93.115.101.149:15869/api/verify?key=";
      var10004[1] = "&hwid=";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite at(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "License invalid: ";
      var10004[(int)1L] = ". Please re-enter key with .key <key>.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static String au(char[] var0, long var1, int var3) {
      int var4 = (int)-1474705928L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void av() {
      BT[(int)0L] = au("Ⴙܰҭ".toCharArray(), 86879L, 1871860515);
      BT[(int)1L] = au("ⵙ淐Ъ\u0ae4舺陧㮕\ue4a7\u18ad\ua83d鹘\ue4f4⒞".toCharArray(), 58918L, -1238868535);
      BT[2] = au("⠂맢埫䧻밺氅遾璮\ue17a쿊켮".toCharArray(), 79544L, (int)911530761L);
      BT[(int)3L] = au("奞䶸僿ᘟ쌡咺솶봜\u0a43塾홾沈᳔".toCharArray(), 37869L, 1581711025);
      BT[(int)4L] = au("礫刀䙒\ue9a0救卭魟϶睈宬옺".toCharArray(), 62055L, -1049469294);
      BT[(int)5L] = au("\ue746珱\uf3fd\ud90d簨ߨ遘ￇ鼊ȩ饸檐讍".toCharArray(), 37456L, (int)1960087131L);
      BT[(int)6L] = au("ޢð\uf567ᴠᎁ\ud8f2ꔲ袘쉺컲伻禵୫".toCharArray(), 32088L, 1167570473);
      BT[7] = au("ᗑ\ue99a볓竿ᑄ뼊攇홬⦕\uf6da֊ꢸ㿔".toCharArray(), 12576L, (int)-1419989311L);
      BT[(int)8L] = au("㒶嶽숢㖳ꠝ黁ᡝ喍㻼뼻蘭䤎".toCharArray(), 77203L, -1923970625);
      BT[9] = au("傋Җ䝆\uef2b࿈梊䧣濯ᛈ\udbc6\u09bbᙵ찪".toCharArray(), 43975L, (int)-2034844453L);
      BT[(int)10L] = au("詧楍ᴷ浖ᜤ槪인".toCharArray(), 95819L, 357939233);
      BT[11] = au("폺曬䗶㘑峍瞖".toCharArray(), 76390L, -1010028638);
      BT[12] = au("ꉹ٢찀ᄦ嫹䒽ⱻӫ绎χ\ue8be쯘샬\ude08鯾ᵏ墽\u1fdc㺧쓛뢵홡\ue890져햪ϔႉ霚塬㮴ᣟ暓⽠ಜ\u0bcf䊁쟋\uf795".toCharArray(), 38947L, (int)1966146716L);
      BT[(int)13L] = au("唱잲择⠝迧ジ髳".toCharArray(), 26793L, -877640297);
      BT[(int)14L] = au("鐀\udf39ᱮ".toCharArray(), 2524L, (int)125457549L);
      BT[15] = au("홭㖚\ued7b봙Ḛ鬽㑙⻚꯭".toCharArray(), 32910L, -378617688);
      BT[(int)16L] = au("폳\uea09".toCharArray(), 46395L, 1767090912);
      BT[17] = au("\ue52d࣌".toCharArray(), 61319L, 1599724706);
      BT[18] = au("Ӏ䚺외癖\uf6d4\uece1ﰰഺ\u0cb4㤽臻隭".toCharArray(), 78398L, 1848722645);
      BT[(int)19L] = au("\udcc3㗨鬖딣傳矞钾韼얡兞䁦⇚읟䊬贐ᡛ㑕ꖘக戚㣒刚ổ酰\ua9dbઋ삻\ud9c0輯\uf5b8ꁌ❶髃ᄓ".toCharArray(), 4091L, 521556776);
      BT[20] = au("﷽骪섔厶ᶪ晃\uf36b劉榑\ue588⠳\uf58e".toCharArray(), 10352L, -2140804577);
      BT[(int)21L] = au("䂍᱕薝ㄇ".toCharArray(), 79761L, -2126463612);
      BT[22] = au("봬〢叢眡艻䁯歘㧾\uf864趥\ue92b鳏뚜ҏ杷馿鴗긻趺ꓹ棙찛".toCharArray(), 65509L, 211053956);
      BT[(int)23L] = au("髙汦竺懁\ue0e0챡ቷ픊\uf57d".toCharArray(), 52765L, -1999248174);
      BT[24] = au("軱ﵐ뒉".toCharArray(), 32533L, 1288105634);
      BT[25] = au("".toCharArray(), 21808L, -1687380420);
      BT[(int)26L] = au("\ueeb7ᡈ独".toCharArray(), 91711L, (int)1876788888L);
      BT[27] = au("\ue524ꨤ\ue4bb⽰᩿㐿ힷ麤ꐭ㐿襱鲪㇍곉\ue9ae忨౾ﳅ⭖鑨\ue132\uf367굿鑞袔ꗳ蜯抶\u0bfeⴘ횬".toCharArray(), 35460L, -858341105);
      BT[28] = au("飅陡䒦\ue0dbꯇ\uf14a눹¶襪䥅頟ዾ䙉媳쀯\udb8f뎁\uef7f䇣徣扅ⅇ\ue007Ⲋ䒁畉䆃䥰늣\uf895ᑉ謶咕址".toCharArray(), 70062L, 501168283);
      BT[29] = au("뼖㥩\udd91뷂쓣غ".toCharArray(), 29876L, (int)-1402264592L);
      BT[(int)30L] = au("뚙⊉㉚\uee93﨎焀\ue6a9᷆켫ꯥࢿꤪ\uf859泱響叏\uef00ﮓ过ꅏ咤姏뷯禂\ue561爫遇驴볜힍頷ᝰ붏\ue910꼄排ೊ톔\ued49퐌⏝뙀䠓".toCharArray(), 40678L, -1553482769);
      BT[(int)31L] = au("꼒䨄蓊ﰣ覵茺\ueffb朅䕛듅䘧ቬ藉#\u0bfd瀚\ue113\udb14ꖟ\uda6a\uf194\u07b3쩷뀹栳".toCharArray(), 35836L, 187518225);
      BT[(int)32L] = au("㍙癣䑋՟\ue0a1䐋舂淂湄ꪠ\udfe9烺\uf342둾酫\uee72딛谕螒䫰\u0e5f".toCharArray(), 25041L, (int)33884545L);
      BT[(int)33L] = au("⥅┏ꤖㄶ島✕豪䡎呛ᨬ缤딜\u0cc9鉭沤燪崋".toCharArray(), 84871L, 42065658);
      BT[(int)34L] = au("\udaea䙜뛾汘䩰嘴".toCharArray(), 31798L, (int)1958832355L);
      BT[35] = au("\uf566풐轏".toCharArray(), 73658L, 1369654895);
      BT[36] = au("℧ࠩ蟟뛋휁鮳脒茟銩嶩౾赴濁阍祷\ue111뮽鋫勺彶鏳⒖\uf4a4\udd3eƲ䝚핰䓑ꗑ".toCharArray(), 97172L, (int)1237380804L);
      BT[37] = au("巌뗎簂쌲ࣞ굞\u180e\uda5f祿卻狯\ufdeb\ue6c8Ẳ釞ۜ菉⼃\uf767芻\ue9b7椸ꜧ蜷럴쿔\ud910\udbb0奁".toCharArray(), 61918L, -1382727407);
      BT[38] = au("犕안坐ཆ\uf69c㌓".toCharArray(), 29822L, (int)-1934047382L);
      BT[(int)39L] = au("汁\udd8c醼\uf37e\ue242煹쳳ﳉ\ue6b9Ẍᗘ墌ׅ\udda0矠".toCharArray(), 71760L, (int)-1160882253L);
      BT[(int)40L] = au("䱑ᡲ\uaad9᱒廔邦\ue8bf".toCharArray(), 71673L, -894472417);
      BT[(int)41L] = au("괊".toCharArray(), 47007L, (int)-28443842L);
      BT[42] = au("墀웯缼涌掬䵪뾽鴯䉾叀ꞔ쑽죳".toCharArray(), 28012L, (int)260241203L);
      BT[43] = au("裍騪\ue0c0䘎\uf267腤㉱닡".toCharArray(), 75592L, (int)-74408337L);
      BT[44] = au("䵚".toCharArray(), 44335L, (int)-398243426L);
      BT[(int)45L] = au("垒݀\ue2d4誷ᯒཬ\udcd4\ue92a".toCharArray(), 74930L, -1373813330);
      BT[46] = au("矏鿮皁퓙\udc03ႍᥕ勖玑坣".toCharArray(), 90023L, (int)-639030481L);
      BT[(int)47L] = au("螬迀颈\ued96틨륞爐돟奅\uf477冹訪퀀勆곋筵熚".toCharArray(), 22143L, (int)-941644100L);
      BT[(int)48L] = au("ᐎ䤓伫ᠣ钁ꨖ\ued4c蟲咈딭⫯갦看槓\udd5a䱪蹌ꖑ䋱蘚ꀅㄝ鈡掾ﺮ睵饺\uf651헷嚚ꎇ츟ᘘ릚◇\uf39a梀̓".toCharArray(), 62615L, (int)-1874650610L);
      BT[49] = au("\uec4b\ue81d܇\ue883둻䐫셃".toCharArray(), 30013L, 1311146372);
      BT[(int)50L] = au("㦌낪왿뷽\uef08\uda16ⷲ".toCharArray(), 33066L, -1329915363);
      BT[(int)51L] = au("僡姫뀫䭻啁\uf5d3牢\udc3a䬝桉웞䛔\uf0f1".toCharArray(), 10940L, (int)2063345258L);
      BT[52] = au("﮿㭩髳\ue883댣搋靛浧\uda9b䎬䶪".toCharArray(), 45835L, 918015767);
      BT[(int)53L] = au("牖呯ᇟꑗ셡ᔱ勚ㇿ愌퍟㿊".toCharArray(), 49728L, (int)-792065363L);
      BT[(int)54L] = au("聧啧\ue0d0ࠕѳ꜈浰".toCharArray(), 70061L, (int)-2058032997L);
      BT[(int)55L] = au("\ue64e".toCharArray(), 33120L, -1354161061);
      BT[56] = au("躾\ue829됇頒鵍诸쌖᱒玒\ue3ff鳛輹猜\uf38e膮꼴죱⼀팳".toCharArray(), 41445L, (int)2129943577L);
      BT[(int)57L] = au("壾쳆㮢\udf9a됸辥젥㌺ፕ囬".toCharArray(), 81279L, (int)825856965L);
      BT[58] = au("ﳓ曠ힻ获蝤ᵡ㎼捒叹\udc6f࣓￫斵ퟬ㧸唺韱鉒ᠶ\u0fe5잴\uebd9Ჿ椻柸륲\ua6fb䖦\uefdc".toCharArray(), 70430L, 1694740454);
      BT[59] = au("涑ὄ쯾铑㩧좑専䚣ᗛ橇㯎䌱濟賫欋Ұ\uda3a".toCharArray(), 52697L, (int)-968438679L);
      BT[(int)60L] = au("꒛诖露誎쉁暽⸢焮ꥌ\ud8adᗐꠕ\u12b1몙\u1afb龢ň簱渒뛃냓".toCharArray(), 53945L, (int)240109723L);
      BT[61] = au("鼑쐒\uecce퇮ͩ脧\u245a\u05fa┬\u2438驳\ue5a4\ue35cﴂ潋冑겤".toCharArray(), 88059L, 622706775);
      BT[(int)62L] = au("\uf32d㔍ֽ誆\uf6b0큄\uf55b\ufaef㵥땜ಇक熌".toCharArray(), 75403L, -6908371);
   }
}
