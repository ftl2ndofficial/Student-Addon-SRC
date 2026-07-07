import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

public class StudentAddon extends MeteorAddon {
   public static final Logger cW = LogUtils.getLogger();
   public static final Category lH = new Category("Student");
   public static final Category EV = new Category("Student pvp");
   public static final Category Ec = new Category("Student esp");
   public static final HudGroup Ar = new HudGroup("Student");
   private static String[] ra = new String[7];

   public void onInitialize() {
      cW.info("Student Addon");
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
      Modules.get().add(new DripstoneESP1());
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
   }

   public void onRegisterCategories() {
      Modules.registerCategory(lH);
      Modules.registerCategory(EV);
      Modules.registerCategory(Ec);
   }

   public String getPackage() {
      return "com.student.addon";
   }

   public GithubRepo getRepo() {
      return new GithubRepo("MeteorDevelopment", "meteor-addon-template");
   }

   static {
      tK();
   }

   private static String tJ(char[] var0, long var1, int var3) {
      int var4 = (int)-1304391527L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void tK() {
      ra[(int)0L] = tJ("鰻嫇龏뷷蜰\ue3a3ꎢ\uf597셹批癮ր彃".toCharArray(), 90914L, (int)-552296826L);
      ra[1] = tJ("뎹뎾颣鯹闇\ud919钃\uefc3푊葡譺옱歾ꇹ팪绐ᄲ".toCharArray(), 5496L, (int)1358155453L);
      ra[(int)2L] = tJ("鳽뾀攮랢㔛Ｗ懂礂鶮썪䥆罴饜ꤠ숻뒡䭬".toCharArray(), 22098L, (int)687959588L);
      ra[3] = tJ("鳉妢ᶒ搜읻\uecfd蔫\ua9ce⬙㰟湱ῡ\udea0솉\ua9db⌢뉠ࠟ댓\ufa6fퟑ".toCharArray(), 9266L, -74212613);
      ra[4] = tJ("ᴵ\ue129觿퐇诋ቫ랫\ue71f嫩늊̚".toCharArray(), 15109L, 748860702);
      ra[5] = tJ("ೌ셑薛ᪧꖹ麻谳".toCharArray(), 1319L, (int)2096496929L);
      ra[(int)6L] = tJ("㿏娣홻ࠇ遡度⏢눇\ud8b8ᯟꗚ".toCharArray(), 88236L, (int)49549386L);
   }
}
