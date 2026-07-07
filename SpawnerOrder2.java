import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import meteordevelopment.meteorclient.events.game.ReceiveMessageEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class SpawnerOrder2 extends Module {
   private final SettingGroup FI = this.settings.getDefaultGroup();
   private final SettingGroup dp = this.settings.createGroup("Order Items");
   private final Setting<Boolean> sY = this.FI
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("click-cauldron")).description("Click cauldron in order GUI"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> Fu = this.FI
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("action-delay-ticks"))
               .defaultValue((int)1L))
            .min(1)
            .max(100)
            .build()
      );
   private final Setting<Integer> pS = this.FI
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("drop-delay-ticks"))
                  .description("Ticks to wait between cycles."))
               .defaultValue(1))
            .min((int)1L)
            .max((int)100000L)
            .build()
      );
   private final Setting<Integer> nK = this.FI
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("dispenser-wait-multiplier"))
                  .description("Multiplier for dispenser drop wait"))
               .defaultValue((int)1L))
            .min((int)1L)
            .max(100)
            .build()
      );
   private final Setting<Integer> qD = this.FI
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("drop-click-count"))
                  .description("Number of dispenser clicks per spawner."))
               .defaultValue(1))
            .min(1)
            .max(10)
            .build()
      );
   private final Setting<Boolean> AX = this.FI
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("check-remaining")).description("Skip orders with less than 64 items remaining."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> eL = this.FI
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("check-price")).description("Skip orders below minimum price per item.")).defaultValue(true)).build()
      );
   private final Setting<Double> rw = this.FI
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("min-price-per-item"))
               .description("Minimum price per item to accept order."))
            .defaultValue(0.01)
            .min(0.0)
            .max(1000.0)
            .build()
      );
   private final Setting<Boolean> dB = this.FI
      .add(((Builder)((Builder)((Builder)new Builder().name("show-hud")).description("Show session stats HUD.")).defaultValue(true)).build());
   private final Setting<Item> FW = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-1"))
               .defaultValue(Items.PORKCHOP))
            .build()
      );
   private final Setting<String> AI = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-1"))
               .defaultValue("porkchop"))
            .build()
      );
   private final Setting<SpawnerOrder> Am = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-1"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> Da = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-2"))
               .defaultValue(Items.COOKED_PORKCHOP))
            .build()
      );
   private final Setting<String> aA = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-2"))
               .defaultValue("cooked porkchop"))
            .build()
      );
   private final Setting<SpawnerOrder> FE = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-2"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> CE = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-3"))
               .defaultValue(Items.BEEF))
            .build()
      );
   private final Setting<String> rl = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-3"))
               .defaultValue("beef"))
            .build()
      );
   private final Setting<SpawnerOrder> Db = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-3"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> eo = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-4"))
               .defaultValue(Items.LEATHER))
            .build()
      );
   private final Setting<String> FC = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-4"))
               .defaultValue("leather"))
            .build()
      );
   private final Setting<SpawnerOrder> mL = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-4"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> pX = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-5"))
               .defaultValue(Items.ROTTEN_FLESH))
            .build()
      );
   private final Setting<String> gK = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-5"))
               .defaultValue("rotten flesh"))
            .build()
      );
   private final Setting<SpawnerOrder> eA = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-5"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> oJ = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-6"))
               .defaultValue(Items.IRON_INGOT))
            .build()
      );
   private final Setting<String> ge = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-6"))
               .defaultValue("iron ingot"))
            .build()
      );
   private final Setting<SpawnerOrder> Cm = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-6"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> xW = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-7"))
               .defaultValue(Items.STRING))
            .build()
      );
   private final Setting<String> Eu = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-7"))
               .defaultValue("string"))
            .build()
      );
   private final Setting<SpawnerOrder> nP = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-7"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> cK = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-8"))
               .defaultValue(Items.SPIDER_EYE))
            .build()
      );
   private final Setting<String> AH = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-8"))
               .defaultValue("spider eye"))
            .build()
      );
   private final Setting<SpawnerOrder> qM = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-8"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> aF = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-9"))
               .defaultValue(Items.BONE))
            .build()
      );
   private final Setting<String> DU = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-9"))
               .defaultValue("bone"))
            .build()
      );
   private final Setting<SpawnerOrder> zq = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-9"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> bt = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-10"))
               .defaultValue(Items.ARROW))
            .build()
      );
   private final Setting<String> Ca = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-10"))
               .defaultValue("arrow"))
            .build()
      );
   private final Setting<SpawnerOrder> mf = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-10"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> fl = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-11"))
               .defaultValue(Items.GUNPOWDER))
            .build()
      );
   private final Setting<String> me = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-11"))
               .defaultValue("gunpowder"))
            .build()
      );
   private final Setting<SpawnerOrder> zH = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-11"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> CV = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-12"))
               .defaultValue(Items.MAGMA_CREAM))
            .build()
      );
   private final Setting<String> xA = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-12"))
               .defaultValue("magma cream"))
            .build()
      );
   private final Setting<SpawnerOrder> W = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-12"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> wQ = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-13"))
               .defaultValue(Items.GLOWSTONE_DUST))
            .build()
      );
   private final Setting<String> ee = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-13"))
               .defaultValue("glowstone dust"))
            .build()
      );
   private final Setting<SpawnerOrder> wM = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-13"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> dZ = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-14"))
               .defaultValue(Items.BLAZE_ROD))
            .build()
      );
   private final Setting<String> dV = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-14"))
               .defaultValue("blaze rod"))
            .build()
      );
   private final Setting<SpawnerOrder> qf = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-14"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> Ch = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-15"))
               .defaultValue(Items.POPPY))
            .build()
      );
   private final Setting<String> gm = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-15"))
               .defaultValue("poppy"))
            .build()
      );
   private final Setting<SpawnerOrder> ro = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-15"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> vY = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-16"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<String> fz = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-16"))
               .defaultValue(""))
            .build()
      );
   private final Setting<SpawnerOrder> mW = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-16"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> mc = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-17"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<String> kc = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-17"))
               .defaultValue(""))
            .build()
      );
   private final Setting<SpawnerOrder> wI = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-17"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Setting<Item> kG = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item-18"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<String> Fg = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("name-18"))
               .defaultValue(""))
            .build()
      );
   private final Setting<SpawnerOrder> dR = this.dp
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("mode-18"))
               .defaultValue(SpawnerOrder.tU))
            .build()
      );
   private final Queue<Entry<Item, String>> lJ = new LinkedList<>();
   private Item wU = Items.AIR;
   private String zP = "";
   private final Map<Item, String> CT = new LinkedHashMap<>();
   private Item kK = Items.AIR;
   private SpawnerOrder1 bI = SpawnerOrder1.CR;
   private int rn = (int)0L;
   private int dD = 0;
   private int vW = 3;
   private int zo = (int)0L;
   private static final int ps = 100;
   private final List<BlockPos> AQ = new ArrayList<>();
   private int vS = (int)0L;
   private BlockPos EZ = null;
   private int cz = (int)0L;
   private int hO = (int)0L;
   private static final int fm = 20;
   private static final int sl = 60;
   private static final long Gh = 500L;
   private float ik = 0.0F;
   private float bh = 0.0F;
   private float wq = 0.0F;
   private float EY = 0.0F;
   private int kg = (int)0L;
   private static final int ex = 3;
   private int lg = (int)0L;
   private int uw = (int)0L;
   private static final int lY = 200;
   private int rE = 0;
   private int BN = (int)0L;
   private int Bi = (int)0L;
   private static SpawnerOrder2 mF;
   public long nk = 0L;
   public double xT = 0.0;
   public int qs = (int)0L;
   private boolean qt = (boolean)((int)1L);
   private static final Random hV = new Random();
   private static String[] EM = new String[117];

   private void sv(Map<Item, String> orderMap, Map<Item, String> sellMap) {
      Item[] var10000 = new Item[18];
      var10000[(int)0L] = (Item)this.FW.get();
      var10000[1] = (Item)this.Da.get();
      var10000[2] = (Item)this.CE.get();
      var10000[3] = (Item)this.eo.get();
      var10000[(int)4L] = (Item)this.pX.get();
      var10000[(int)5L] = (Item)this.oJ.get();
      var10000[(int)6L] = (Item)this.xW.get();
      var10000[(int)7L] = (Item)this.cK.get();
      var10000[(int)8L] = (Item)this.aF.get();
      var10000[(int)9L] = (Item)this.bt.get();
      var10000[10] = (Item)this.fl.get();
      var10000[(int)11L] = (Item)this.CV.get();
      var10000[(int)12L] = (Item)this.wQ.get();
      var10000[13] = (Item)this.dZ.get();
      var10000[(int)14L] = (Item)this.Ch.get();
      var10000[15] = (Item)this.vY.get();
      var10000[16] = (Item)this.mc.get();
      var10000[(int)17L] = (Item)this.kG.get();
      Item[] e = var10000;
      Setting[] var8 = new Setting[(int)18L];
      var8[0] = this.AI;
      var8[(int)1L] = this.aA;
      var8[(int)2L] = this.rl;
      var8[(int)3L] = this.FC;
      var8[(int)4L] = this.gK;
      var8[5] = this.ge;
      var8[(int)6L] = this.Eu;
      var8[(int)7L] = this.AH;
      var8[8] = this.DU;
      var8[(int)9L] = this.Ca;
      var8[10] = this.me;
      var8[(int)11L] = this.xA;
      var8[(int)12L] = this.ee;
      var8[(int)13L] = this.dV;
      var8[14] = this.gm;
      var8[(int)15L] = this.fz;
      var8[16] = this.kc;
      var8[(int)17L] = this.Fg;
      Setting<String>[] f = var8;
      Setting[] var9 = new Setting[(int)18L];
      var9[(int)0L] = this.Am;
      var9[1] = this.FE;
      var9[(int)2L] = this.Db;
      var9[(int)3L] = this.mL;
      var9[(int)4L] = this.eA;
      var9[(int)5L] = this.Cm;
      var9[6] = this.nP;
      var9[7] = this.qM;
      var9[(int)8L] = this.zq;
      var9[9] = this.mf;
      var9[10] = this.zH;
      var9[(int)11L] = this.W;
      var9[12] = this.wM;
      var9[13] = this.qf;
      var9[(int)14L] = this.ro;
      var9[15] = this.mW;
      var9[16] = this.wI;
      var9[(int)17L] = this.dR;
      Setting<SpawnerOrder>[] g = var9;

      for (int b = 0; b < e.length; b++) {
         if (e[b] != Items.AIR) {
            String a = ((String)f[b].get()).trim();
            if (!a.isEmpty()) {
               if (g[b].get() == SpawnerOrder.vO) {
                  d.put(e[b], a);
               } else {
                  c.put(e[b], a);
               }
            }
         }
      }
   }

   public SpawnerOrder2() {
      super(StudentAddon3.Df, "Spawner-Order", "Drop spawner loot then auto order all matching items in inventory.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         mF = this;
         this.sI();
         this.nk = System.currentTimeMillis();
         this.xT = 0.0;
         this.qs = 0;
      }
   }

   public void onDeactivate() {
      mF = null;
      if (this.mc.currentScreen != null) {
         this.mc.player.method_7346();
      }
   }

   @EventHandler
   private void sw(ReceiveMessageEvent event) {
      String g = f.getMessage().getString();
      if (!g.contains("Số lượng giao vượt quá số lượng còn lại")) {
         if (!g.contains("Có lỗi xảy ra khi giao hàng") && !g.contains("Co loi xay ra khi giao hang")) {
            if (g.contains("nhận được") || g.contains("nhan duoc")) {
               Matcher h = Pattern.compile("\\+\\$\\s*([0-9]+\\.?[0-9]*[KkMmBb]?)").matcher(g);
               if (h.find()) {
                  this.xT = this.xT + this.sJ(h.group(1));
               }

               this.qs++;
            }
         } else {
            if (this.mc.currentScreen != null) {
               this.mc.player.method_7346();
            }

            this.bI = SpawnerOrder1.jv;
            this.dD = 0;
            this.lg = 0;
            this.uw = (int)0L;
         }
      } else {
         if (this.mc.currentScreen instanceof GenericContainerScreen e) {
            GenericContainerScreenHandler c = (GenericContainerScreenHandler)e.method_17577();
            boolean d = false;

            for (int b = 0; b < c.field_7761.size(); b++) {
               ItemStack a = ((Slot)c.field_7761.get(b)).getStack();
               if (!a.isEmpty() && a.getItem() == this.wU) {
                  d = true;
                  break;
               }
            }

            if (d) {
               this.mc.player.method_7346();
               this.bI = SpawnerOrder1.gn;
               this.lg = this.sB() * 3;
               this.uw = (int)0L;
            } else {
               this.mc.player.method_7346();
               this.lg = this.sB() * 3;
               this.uw = (int)0L;
               if (this.sz()) {
                  this.bI = SpawnerOrder1.fy;
               } else {
                  this.sH();
               }
            }
         }
      }
   }

   private boolean sx(Item item) {
      if (c == Items.AIR) {
         return true;
      }

      for (int b = 0; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() == c) {
            return true;
         }
      }

      return false;
   }

   private void sy() {
      Map<Item, String> c = new LinkedHashMap<>();
      Map<Item, String> d = new LinkedHashMap<>();
      this.sv(c, d);
      this.lJ.clear();

      for (Entry<Item, String> a : c.entrySet()) {
         if (this.sx(a.getKey())) {
            this.lJ.add(a);
         }
      }

      this.CT.clear();

      for (Entry<Item, String> b : d.entrySet()) {
         if (this.sx(b.getKey())) {
            this.CT.put(b.getKey(), b.getValue());
         }
      }
   }

   private boolean sz() {
      while (!this.lJ.isEmpty()) {
         Entry<Item, String> a = this.lJ.poll();
         if (this.sx(a.getKey())) {
            this.wU = a.getKey();
            this.zP = a.getValue();
            return true;
         }
      }

      return (boolean)((int)0L);
   }

   private long sA() {
      if (this.mc.getNetworkHandler() == null) {
         return 0L;
      }

      PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667());
      return a != null ? a.getLatency() : 0L;
   }

   private int sB() {
      long a = this.sA();
      if (a < 50L) {
         return (int)2L;
      } else if (a < 100L) {
         return (int)3L;
      } else if (a < 200L) {
         return 5;
      } else {
         return a < 300L ? (int)8L : (int)12L;
      }
   }

   private float sC(BlockPos pos) {
      double b = Vec3d.ofCenter(a).x - this.mc.player.method_23317();
      double c = Vec3d.ofCenter(a).z - this.mc.player.method_23321();
      return (float)Math.toDegrees(Math.atan2(c, b)) - 90.0F;
   }

   private float sD(BlockPos pos) {
      double b = Vec3d.ofCenter(a).x - this.mc.player.method_23317();
      double c = Vec3d.ofCenter(a).y - this.mc.player.method_23320();
      double d = Vec3d.ofCenter(a).z - this.mc.player.method_23321();
      return (float)(-Math.toDegrees(Math.atan2(c, Math.sqrt(b * b + d * d))));
   }

   private void sE(float yaw, float pitch) {
      this.mc.player.networkHandler.method_52787(new LookAndOnGround(a, b, this.mc.player.method_24828(), (boolean)((int)0L)));
   }

   private void sF(BlockPos pos) {
      Vec3d d = Vec3d.ofCenter(c);
      Vec3d e = this.mc.player.method_73189();
      double f = e.x - d.x;
      double g = e.y - d.y;
      double h = e.z - d.z;
      double i = Math.abs(f);
      double j = Math.abs(g);
      double k = Math.abs(h);
      Direction a;
      if (j >= i && j >= k) {
         a = g > 0.0 ? Direction.UP : Direction.DOWN;
      } else if (i >= k) {
         a = f > 0.0 ? Direction.EAST : Direction.WEST;
      } else {
         a = h > 0.0 ? Direction.SOUTH : Direction.NORTH;
      }

      this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(d, a, c, false));
   }

   private void sG() {
      this.sy();
      this.lg = this.sB() * 3;
      this.uw = 0;
      this.rE = 0;
      if (!this.CT.isEmpty()) {
         Entry<Item, String> a = this.CT.entrySet().iterator().next();
         this.kK = a.getKey();
         this.CT.remove(this.kK);
         this.bI = SpawnerOrder1.dW;
      } else if (this.sz()) {
         this.bI = SpawnerOrder1.fy;
      } else {
         this.sH();
      }
   }

   private void sH() {
      this.cz = (int)0L;
      this.kg = (int)0L;
      this.BN = 0;
      this.Bi = 0;
      this.qt = (boolean)((int)1L);
      this.lJ.clear();
      this.vS += (int)1L;
      if (this.vS < this.AQ.size()) {
         this.EZ = this.AQ.get(this.vS);
         this.bI = SpawnerOrder1.oI;
         this.hO = 0;
      } else {
         this.bI = SpawnerOrder1.jv;
         this.dD = (int)0L;
      }
   }

   private void sI() {
      this.AQ.clear();
      this.vS = 0;
      this.EZ = null;
      this.cz = (int)0L;
      this.kg = (int)0L;
      this.hO = 0;
      this.rn = (int)0L;
      this.lg = 0;
      this.uw = (int)0L;
      this.rE = (int)0L;
      this.BN = (int)0L;
      this.Bi = 0;
      this.qt = (boolean)((int)1L);
      this.zo = 0;
      this.lJ.clear();
      this.wU = Items.AIR;
      this.zP = "";
      this.bI = SpawnerOrder1.CR;
   }

   private double sJ(String text) {
      try {
         d = d.trim();
         Matcher a = Pattern.compile("([0-9]+\\.?[0-9]*)([KkMmBb]?)").matcher(d);
         if (!a.find()) {
            return 0.0;
         }

         double b = Double.parseDouble(a.group(1));
         String var5 = a.group((int)2L).toUpperCase();
         int var6 = (int)-1L;
         switch (var5.hashCode()) {
            case 66:
               if (var5.equals("B")) {
                  var6 = 2;
               }
               break;
            case 75:
               if (var5.equals("K")) {
                  var6 = (int)0L;
               }
               break;
            case 77:
               if (var5.equals("M")) {
                  var6 = 1;
               }
         }
         return switch (var6) {
            case 0 -> b * 1000.0;
            case 1 -> b * 1000000.0;
            case 2 -> b * 1.0E9;
            default -> b;
         };
      } catch (Exception c) {
         return 0.0;
      }
   }

   private double sK(GenericContainerScreen screen, int slotIndex) {
      GenericContainerScreenHandler g = (GenericContainerScreenHandler)e.method_17577();
      if (f >= 0 && f < g.field_7761.size()) {
         ItemStack h = ((Slot)g.field_7761.get(f)).getStack();
         if (h.isEmpty()) {
            return 0.0;
         }

         LoreComponent i = (LoreComponent)h.method_58694(DataComponentTypes.LORE);
         if (i != null) {
            for (Text c : i.lines()) {
               String b = c.getString();
               if (b.contains("$")) {
                  double a = this.sJ(b.replace("$", "").trim());
                  if (a > 0.0) {
                     return a;
                  }
               }
            }
         }

         String j = h.getName().getString();
         if (j.contains("$")) {
            double d = this.sJ(j.replace("$", "").trim());
            if (d > 0.0) {
               return d;
            }
         }

         return 0.0;
      } else {
         return 0.0;
      }
   }

   private int sL(GenericContainerScreen screen, int slotIndex) {
      GenericContainerScreenHandler g = (GenericContainerScreenHandler)e.method_17577();
      if (f >= 0 && f < g.field_7761.size()) {
         ItemStack h = ((Slot)g.field_7761.get(f)).getStack();
         if (h.isEmpty()) {
            return (int)0L;
         }

         LoreComponent i = (LoreComponent)h.method_58694(DataComponentTypes.LORE);
         if (i == null) {
            return 0;
         }

         for (Text d : i.lines()) {
            Matcher c = Pattern.compile("(\\d+)\\s*/\\s*(\\d+)").matcher(d.getString());
            if (d.getString().contains("ɢɪᴀᴏ") && c.find()) {
               int a = Integer.parseInt(c.group(1));
               int b = Integer.parseInt(c.group(2));
               return b - a;
            }
         }

         return Integer.MAX_VALUE;
      } else {
         return 0;
      }
   }

   private double sM(GenericContainerScreen screen, int slotIndex) {
      GenericContainerScreenHandler e = (GenericContainerScreenHandler)c.method_17577();
      if (d >= 0 && d < e.field_7761.size()) {
         ItemStack f = ((Slot)e.field_7761.get(d)).getStack();
         if (f.isEmpty()) {
            return 0.0;
         }

         LoreComponent g = (LoreComponent)f.method_58694(DataComponentTypes.LORE);
         if (g == null) {
            return 0.0;
         }

         for (Text b : g.lines()) {
            if (b.getString().contains("ɢɪá ᴍỗɪ")) {
               Matcher a = Pattern.compile("\\$\\s*([0-9]+\\.?[0-9]*)").matcher(b.getString());
               if (a.find()) {
                  return Double.parseDouble(a.group(1));
               }
            }
         }

         return 0.0;
      } else {
         return 0.0;
      }
   }

   private int sN(GenericContainerScreen screen, Item filterItem) {
      GenericContainerScreenHandler g = (GenericContainerScreenHandler)e.method_17577();

      for (int d = (int)0L; d <= (int)44L && d < g.field_7761.size(); d++) {
         ItemStack c = ((Slot)g.field_7761.get(d)).getStack();
         if (!c.isEmpty() && (f == Items.AIR || c.getItem() == f)) {
            if ((Boolean)this.AX.get()) {
               int a = this.sL(e, d);
               if (a < (int)64L) {
                  continue;
               }
            }

            if (!(Boolean)this.eL.get()) {
               return d;
            }

            double b = this.sM(e, d);
            if (!(b < (Double)this.rw.get())) {
               return d;
            }
         }
      }

      return -1;
   }

   private boolean sO() {
      return switch (this.bI) {
         case dW, im, kR, aq, fy, BV, lk, dU, BA, hi, FN, gn, EJ, jA, yh -> true;
         default -> false;
      };
   }

   @EventHandler
   private void sP(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.bI == SpawnerOrder1.jv) {
            if (++this.dD >= (Integer)this.pS.get()) {
               this.dD = (int)0L;
               this.sI();
            }
         } else if (this.bI == SpawnerOrder1.xX) {
            if ((this.BN += (int)1L) >= this.sB() * (Integer)this.nK.get()) {
               this.BN = (int)0L;
               this.Bi++;
               if (this.Bi >= (Integer)this.qD.get()) {
                  this.Bi = (int)0L;
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.bI = SpawnerOrder1.hA;
               } else {
                  this.bI = this.qt ? SpawnerOrder1.fD : SpawnerOrder1.Eh;
                  this.qt = (boolean)(!this.qt ? (int)1L : 0);
               }
            }
         } else if (this.bI == SpawnerOrder1.ib) {
            if (++this.rn >= 5) {
               this.rn = 0;
               this.sG();
            }
         } else if (!this.sO()) {
            if ((this.zo += (int)1L) >= 100) {
               this.zo = 0;
               if (this.mc.currentScreen != null) {
                  this.mc.player.method_7346();
               }

               this.sI();
            } else {
               long b = this.sA();
               this.vW = b > 500L ? (Integer)this.Fu.get() + (int)(b / 100L) : (Integer)this.Fu.get();
               if ((this.rn += (int)1L) >= this.vW) {
                  this.zo = 0;
                  this.sQ();
                  this.rn = (int)0L;
               }
            }
         } else if (this.lg > 0) {
            this.lg -= (int)1L;
         } else if ((this.uw += (int)1L) >= (int)200L) {
            this.uw = (int)0L;
            if (this.mc.currentScreen != null) {
               this.mc.player.method_7346();
            }

            this.sH();
         } else {
            this.sQ();
         }
      }
   }

   private void sQ() {
      switch (this.bI) {
         case CR:
            this.AQ.clear();
            BlockPos e = this.mc.player.method_24515();
            int f = (int)5L;

            for (int d = -f; d <= f; d++) {
               for (int c = -f; c <= f; c++) {
                  for (int b = -f; b <= f; b++) {
                     BlockPos a = e.add(d, c, b);
                     if (this.mc.world.method_8320(a).method_26204() instanceof SpawnerBlock) {
                        this.AQ.add(a);
                     }
                  }
               }
            }

            if (this.AQ.isEmpty()) {
               this.bI = SpawnerOrder1.jv;
               this.dD = (int)0L;
               return;
            }

            this.vS = (int)0L;
            this.EZ = this.AQ.get(0);
            this.bI = SpawnerOrder1.oI;
            this.hO = 0;
            break;
         case oI:
            if (this.EZ == null) {
               this.bI = SpawnerOrder1.CR;
               return;
            }

            if (this.mc.player.method_73189().distanceTo(Vec3d.ofCenter(this.EZ)) <= 4.0) {
               this.ik = this.mc.player.method_36454();
               this.bh = this.mc.player.method_36455();
               this.hO = 0;
               this.kg = (int)0L;
               this.wq = this.ik;
               this.EY = this.bh;
               this.bI = SpawnerOrder1.nV;
            } else if (++this.hO >= 20) {
               this.hO = 0;
               this.sH();
            }
            break;
         case nV:
            this.kg = (int)0L;
            this.bI = SpawnerOrder1.Et;
            break;
         case Et:
            if (this.EZ == null) {
               this.bI = SpawnerOrder1.CR;
               return;
            }

            float h = this.sC(this.EZ);
            float i = this.sD(this.EZ);
            if ((this.kg += (int)1L) >= 3) {
               this.sE(h, i);
               this.mc.player.method_36456(h);
               this.mc.player.method_36457(i);
               this.cz = (int)0L;
               this.bI = SpawnerOrder1.lI;
            } else {
               float g = this.kg / 3.0F;
               this.wq = this.wq + (h - this.wq) * g;
               this.EY = this.EY + (i - this.EY) * g;
               this.sE(this.wq, this.EY);
               this.mc.player.method_36456(this.wq);
               this.mc.player.method_36457(this.EY);
            }
            break;
         case lI:
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.cz = (int)0L;
               this.bI = SpawnerOrder1.dj;
               return;
            }

            if (this.cz % (int)20L == 0 && this.EZ != null) {
               this.sF(this.EZ);
            }

            if ((this.cz += (int)1L) >= (int)60L) {
               this.sH();
            }
            break;
         case dj:
            this.bI = SpawnerOrder1.pL;
            break;
         case pL:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen j)) {
               this.bI = SpawnerOrder1.hA;
               return;
            }

            ScreenHandler var41 = j.method_17577();
            if (hV.nextInt(100) < 5) {
               for (Slot k : var41.slots) {
                  if (k.inventory != this.mc.player.method_31548() && k.getStack().getItem() == Items.EXPERIENCE_BOTTLE) {
                     this.mc.interactionManager.clickSlot(var41.syncId, k.id, (int)0L, SlotActionType.PICKUP, this.mc.player);
                     break;
                  }
               }
            } else {
               for (Slot l : var41.slots) {
                  if (l.inventory != this.mc.player.method_31548() && l.getStack().getItem() == Items.BUNDLE) {
                     this.mc.interactionManager.clickSlot(var41.syncId, l.id, (int)0L, SlotActionType.PICKUP, this.mc.player);
                     break;
                  }
               }
            }

            this.bI = SpawnerOrder1.of;
            break;
         case of:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen o)) {
               this.bI = SpawnerOrder1.hA;
               return;
            }

            ScreenHandler r = o.method_17577();

            for (Slot p : r.slots) {
               if (p.inventory != this.mc.player.method_31548() && p.getStack().getItem() == Items.DISPENSER) {
                  this.mc.interactionManager.clickSlot(r.syncId, p.id, (int)0L, SlotActionType.PICKUP, this.mc.player);
                  break;
               }
            }

            this.BN = 0;
            this.bI = SpawnerOrder1.xX;
         case xX:
         case ib:
         default:
            break;
         case fD:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen s)) {
               this.bI = SpawnerOrder1.hA;
               return;
            }

            GenericContainerScreenHandler u = (GenericContainerScreenHandler)s.method_17577();
            if (u.field_7761.size() > (int)53L) {
               this.mc.interactionManager.clickSlot(u.field_7763, (int)53L, 0, SlotActionType.PICKUP, this.mc.player);
            }

            this.bI = SpawnerOrder1.of;
            break;
         case Eh:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen v)) {
               this.bI = SpawnerOrder1.hA;
               return;
            }

            GenericContainerScreenHandler x = (GenericContainerScreenHandler)v.method_17577();
            if (x.field_7761.size() > 45) {
               this.mc.interactionManager.clickSlot(x.field_7763, 45, 0, SlotActionType.PICKUP, this.mc.player);
            }

            this.bI = SpawnerOrder1.of;
            break;
         case hA:
            if (this.mc.currentScreen != null) {
               this.mc.player.method_7346();
            }

            this.rn = 0;
            this.bI = SpawnerOrder1.ib;
            break;
         case dW:
            if (!this.sx(this.kK)) {
               if (!this.CT.isEmpty()) {
                  Entry<Item, String> y = this.CT.entrySet().iterator().next();
                  this.kK = y.getKey();
                  this.CT.remove(this.kK);
                  this.bI = SpawnerOrder1.dW;
               } else if (this.sz()) {
                  this.bI = SpawnerOrder1.fy;
               } else {
                  this.sH();
               }

               return;
            }

            this.mc.player.networkHandler.sendChatCommand("sell");
            this.bI = SpawnerOrder1.im;
            this.lg = this.sB() * 5;
            this.uw = 0;
            break;
         case im:
            if (this.mc.currentScreen != null && this.mc.player.field_7512 instanceof GenericContainerScreenHandler) {
               this.bI = SpawnerOrder1.kR;
               this.lg = this.sB();
               this.uw = 0;
            }
            break;
         case kR:
            if (this.mc.player.field_7512 instanceof GenericContainerScreenHandler C) {
               boolean B = false;

               for (int A = 0; A < C.field_7761.size(); A++) {
                  Slot z = (Slot)C.field_7761.get(A);
                  if (z.inventory == this.mc.player.method_31548() && !z.getStack().isEmpty() && z.getStack().getItem() == this.kK) {
                     this.mc.interactionManager.clickSlot(C.field_7763, z.id, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
                     B = true;
                  }
               }

               if (B) {
                  this.lg = this.sB() * (int)2L;
                  this.uw = 0;
                  this.bI = SpawnerOrder1.kR;
               } else {
                  this.mc.player.method_7346();
                  this.bI = SpawnerOrder1.aq;
                  this.lg = this.sB() * (int)3L;
                  this.uw = (int)0L;
               }
            } else {
               this.bI = SpawnerOrder1.aq;
            }
            break;
         case aq:
            if (this.mc.currentScreen != null) {
               this.mc.player.method_7346();
            }

            this.lg = this.sB() * 2;
            this.uw = (int)0L;
            if (!this.CT.isEmpty()) {
               Entry<Item, String> D = this.CT.entrySet().iterator().next();
               this.kK = D.getKey();
               this.CT.remove(this.kK);
               this.bI = SpawnerOrder1.dW;
            } else if (this.sz()) {
               this.bI = SpawnerOrder1.fy;
            } else {
               this.sH();
            }
            break;
         case fy:
            if (!this.sx(this.wU)) {
               this.lg = this.sB() * 3;
               this.uw = 0;
               if (this.sz()) {
                  this.bI = SpawnerOrder1.fy;
               } else {
                  this.sH();
               }

               return;
            }

            this.mc.player.networkHandler.sendChatCommand(this.zP + "");
            this.bI = SpawnerOrder1.BV;
            this.lg = this.sB() * 3;
            this.uw = 0;
            break;
         case BV:
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.bI = SpawnerOrder1.lk;
               this.lg = this.sB();
               this.uw = (int)0L;
            }
            break;
         case lk:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen E)) {
               this.bI = SpawnerOrder1.fy;
               return;
            }

            if (!(Boolean)this.sY.get()) {
               this.bI = SpawnerOrder1.BA;
               this.lg = this.sB();
               return;
            }

            GenericContainerScreenHandler H = (GenericContainerScreenHandler)E.method_17577();

            for (int F = (int)0L; F < H.field_7761.size(); F++) {
               if (((Slot)H.field_7761.get(F)).getStack().getItem() == Items.CAULDRON) {
                  this.mc.interactionManager.clickSlot(H.field_7763, F, (int)0L, SlotActionType.PICKUP, this.mc.player);
                  this.mc.player.method_7346();
                  this.bI = SpawnerOrder1.dU;
                  this.lg = this.sB() * (int)3L;
                  this.uw = (int)0L;
                  return;
               }
            }

            this.bI = SpawnerOrder1.BA;
            this.lg = this.sB();
            break;
         case dU:
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.bI = SpawnerOrder1.BA;
               this.lg = this.sB();
               this.uw = 0;
               this.rE = (int)0L;
            }
            break;
         case BA:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen I)) {
               this.bI = SpawnerOrder1.fy;
               return;
            }

            GenericContainerScreenHandler var29 = (GenericContainerScreenHandler)I.method_17577();
            int L = this.sN(I, this.wU);
            if (L != (int)-1L) {
               this.rE = 0;
               this.mc.interactionManager.clickSlot(var29.field_7763, L, 0, SlotActionType.PICKUP, this.mc.player);
               this.bI = SpawnerOrder1.hi;
               this.lg = this.sB();
               this.uw = 0;
            } else if (var29.field_7761.size() > (int)53L && !((Slot)var29.field_7761.get(53)).getStack().isEmpty()) {
               if ((this.rE += (int)1L) > 10) {
                  this.rE = 0;
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.lg = this.sB() * 3;
                  this.uw = (int)0L;
                  if (this.sz()) {
                     this.bI = SpawnerOrder1.fy;
                     this.uw = (int)0L;
                  } else {
                     this.sH();
                  }

                  return;
               }

               this.mc.interactionManager.clickSlot(var29.field_7763, 53, (int)0L, SlotActionType.PICKUP, this.mc.player);
               this.lg = this.sB() * 6;
            } else {
               if (this.mc.currentScreen != null) {
                  this.mc.player.method_7346();
               }

               this.lg = this.sB() * (int)3L;
               this.uw = 0;
               if (this.sz()) {
                  this.bI = SpawnerOrder1.fy;
                  this.uw = (int)0L;
               } else {
                  this.sH();
               }
            }
            break;
         case hi:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen M)) {
               this.bI = SpawnerOrder1.fy;
               return;
            }

            this.mc
               .interactionManager
               .clickSlot(((GenericContainerScreenHandler)M.method_17577()).field_7763, (int)1L, 0, SlotActionType.PICKUP, this.mc.player);
            this.bI = SpawnerOrder1.FN;
            this.lg = this.sB();
            this.uw = (int)0L;
            break;
         case FN:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen O)) {
               this.bI = SpawnerOrder1.fy;
               return;
            }

            String T = O.method_25440().getString().replaceAll("§.", "");
            if (!T.contains("ʙỏ ᴠậᴛ ᴘʜẩᴍ ᴠàᴏ để ɢɪᴀᴏ")) {
               this.mc.player.method_7346();
               this.lg = this.sB() * 3;
               this.uw = (int)0L;
               if (this.sz()) {
                  this.bI = SpawnerOrder1.fy;
               } else {
                  this.sH();
               }

               return;
            }

            GenericContainerScreenHandler U = (GenericContainerScreenHandler)O.method_17577();
            boolean V = (boolean)((int)0L);

            for (int P = (int)0L; P < (int)54L && P < U.field_7761.size(); P++) {
               if (((Slot)U.field_7761.get(P)).inventory != this.mc.player.method_31548() && ((Slot)U.field_7761.get(P)).getStack().isEmpty()) {
                  V = (boolean)((int)1L);
                  break;
               }
            }

            if (V == 0) {
               this.mc.player.method_7346();
               this.bI = SpawnerOrder1.gn;
               this.lg = this.sB() * (int)5L;
               this.uw = (int)0L;
               return;
            }

            boolean W = false;

            for (int R = 0; R < U.field_7761.size(); R++) {
               Slot Q = (Slot)U.field_7761.get(R);
               if (Q.inventory == this.mc.player.method_31548() && !Q.getStack().isEmpty() && (this.wU == Items.AIR || Q.getStack().getItem() == this.wU)) {
                  this.mc.interactionManager.clickSlot(U.field_7763, Q.id, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                  W = true;
               }
            }

            if (W) {
               this.lg = this.sB() * 2;
               this.uw = 0;
               this.bI = SpawnerOrder1.FN;
            } else {
               this.mc.player.method_7346();
               this.bI = SpawnerOrder1.gn;
               this.lg = this.sB() * 5;
               this.uw = (int)0L;
            }
            break;
         case gn:
            if (this.mc.currentScreen instanceof GenericContainerScreen Z) {
               GenericContainerScreenHandler Y = (GenericContainerScreenHandler)Z.method_17577();

               for (int X = (int)0L; X < Y.field_7761.size(); X++) {
                  if (((Slot)Y.field_7761.get(X)).getStack().getItem() == Items.LIME_STAINED_GLASS_PANE) {
                     this.bI = SpawnerOrder1.EJ;
                     this.lg = this.sB();
                     this.uw = 0;
                     return;
                  }
               }
            }
            break;
         case EJ:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen aa)) {
               this.bI = SpawnerOrder1.yh;
               return;
            }

            GenericContainerScreenHandler var22 = (GenericContainerScreenHandler)aa.method_17577();

            for (int ad = 0; ad < var22.field_7761.size(); ad++) {
               Item ac = ((Slot)var22.field_7761.get(ad)).getStack().getItem();
               if (ac == Items.LIME_STAINED_GLASS_PANE || ac == Items.GREEN_STAINED_GLASS_PANE) {
                  this.mc.interactionManager.clickSlot(var22.field_7763, ad, 0, SlotActionType.PICKUP, this.mc.player);
                  this.qs++;
                  double ab = this.sK(aa, ad);
                  if (ab > 0.0) {
                     this.xT += ab;
                  }

                  this.lg = this.sB() * 10;
                  this.uw = 0;
                  this.bI = SpawnerOrder1.jA;
                  return;
               }
            }

            this.bI = SpawnerOrder1.yh;
            break;
         case jA:
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               if (this.sx(this.wU)) {
                  this.bI = SpawnerOrder1.FN;
                  this.lg = this.sB();
                  this.uw = 0;
               } else {
                  this.mc.player.method_7346();
                  this.bI = SpawnerOrder1.yh;
                  this.lg = this.sB() * (int)2L;
               }
            } else {
               this.lg = this.sB();
            }
            break;
         case yh:
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.mc.player.method_7346();
            }

            this.lg = this.sB() * (int)3L;
            this.uw = 0;
            this.sy();
            if (this.sz()) {
               this.bI = SpawnerOrder1.fy;
            } else {
               this.sH();
            }
      }
   }

   public static SpawnerOrder2 sR() {
      return mF;
   }

   public String getInfoString() {
      if (!this.isActive()) {
         return null;
      }

      if (this.bI == SpawnerOrder1.jv) {
         return (Integer)this.pS.get() - this.dD + "";
      }

      if (this.bI == SpawnerOrder1.xX) {
         return "" + this.BN + this.sB() * (Integer)this.nK.get();
      }

      String a = !this.zP.isEmpty() ? this.zP + "" : "";
      return a + this.bI.name().replace("_", " ") + this.sA();
   }

   static {
      sY();
   }

   private static CallSite sS(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"order "};
   }

   private static CallSite sT(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = " | ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite sU(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = " | ";
      var10004[(int)1L] = "ms";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite sV(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "WAITING | ";
      var10004[(int)1L] = "t";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite sW(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)3L];
      var10004[0] = "DROP | ";
      var10004[1] = "/";
      var10004[(int)2L] = "t";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static String sX(char[] var0, long var1, int var3) {
      int var4 = -1035987903 ^ var3;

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

   private static void sY() {
      EM[0] = sX("".toCharArray(), 6036L, (int)547877072L);
      EM[1] = sX("큌".toCharArray(), 76226L, (int)-1183101862L);
      EM[(int)2L] = sX("ᮿ⾔땶軫뾠䪜领ꆟ٩䴢鑞ꫝ觮殍\ue895웇䌵㮑継⾲\ue2b6ᗲ빞ࣿ\u209e朷砝".toCharArray(), 24296L, (int)1976563206L);
      EM[3] = sX("猲爷搫䎡ᳯퟬ麞䳔̻".toCharArray(), 49248L, (int)1864229070L);
      EM[4] = sX("腱扟爷檅큦࠳鯂鿐ﱟ".toCharArray(), 34829L, 415668507);
      EM[(int)5L] = sX("㲳㞒隟㙷쩁庴䉦ⲧ㲭ꋐ歚焙謹ϭჄ\ue857賕࠹屽㊖\ue715鳸趾竿鞜탗ﲜ".toCharArray(), 72853L, (int)-1136606928L);
      EM[6] = sX("뚎唊߲妣훨햦鄼蝇볃呟鬇\u0e66꠲褴䱲瓱廯ᓈ\uf5a2䄶솦멂렼᥌ꗴ椒\u1af3큒奝\ue8fd䯣禠寙".toCharArray(), 30952L, (int)-756261691L);
      EM[7] = sX("⋜賂ׇ眯鑼\uf5a4襨俘㴮꥓ེ討ৡ쫭\ue5d9痿\ud97fꎅ॓\ud9a2巋밴搖㵄腯컙슖翯ꩽ音⋘抿쮓ᕉ႐期ꥐೆ菖".toCharArray(), 91697L, -801020673);
      EM[8] = sX("캇".toCharArray(), 88829L, 112292754);
      EM[(int)9L] = sX("磈".toCharArray(), 17703L, (int)249379558L);
      EM[10] = sX("\uf50b".toCharArray(), 84606L, -1703474627);
      EM[(int)11L] = sX("熢₀㔻奢헵\ud8fa㾼갋Ւ凜崙⠻価㞴욒굅齿\ud973鴉ὔ㡟쿐\udd9b\uf1fd線㢂䗡徲".toCharArray(), 57531L, (int)-235521410L);
      EM[(int)12L] = sX("ẛ훵䚫".toCharArray(), 85903L, (int)-1241649835L);
      EM[13] = sX("Ʉ❳䈍ﻧ劣㘉䤾".toCharArray(), 83630L, (int)-983279136L);
      EM[(int)14L] = sX("衋".toCharArray(), 2938L, -1278768745);
      EM[(int)15L] = sX("賔".toCharArray(), 79290L, -455128872);
      EM[16] = sX("쭰亥햾Ӕ".toCharArray(), 32000L, 257834729);
      EM[17] = sX("必\udffb熗窌Ⱨ\u1ad9鈵\uef85픓썕ᘍȑẤ\uef61ힺ⑴˙".toCharArray(), 22375L, -401481525);
      EM[18] = sX("렭x\udb7a쵊鈰ᆌ赸".toCharArray(), 24094L, -555182346);
      EM[19] = sX("䢸근镞楓⍽".toCharArray(), 17034L, 22999046);
      EM[20] = sX("흱ꎻধ濪墘砤枦".toCharArray(), 12182L, -955799111);
      EM[(int)21L] = sX("惂摌ڳ⧶瓀\u0094⟣".toCharArray(), 50658L, (int)1057965427L);
      EM[22] = sX("錱萚왯\ue702퀑鲄".toCharArray(), 48569L, (int)-1791695556L);
      EM[(int)23L] = sX("娭溳伩ᆵ\ue98c黬\ue200\udd68\ue917캹".toCharArray(), 12850L, 1342601349);
      EM[24] = sX("은夘娋윪쁪疈".toCharArray(), 44236L, -1911589327);
      EM[(int)25L] = sX("\ue531鳲ૄ\ue740\ud9df폧놁㏷".toCharArray(), 72853L, 913105085);
      EM[26] = sX("⫄\ue070㦯殮ﮒ\udb5c更".toCharArray(), 15812L, (int)915876871L);
      EM[27] = sX("꤫⎼뙖櫮ѹ\ue274\ue104".toCharArray(), 95092L, (int)1348487065L);
      EM[28] = sX("\ud8b3謹អ襞뿻틥".toCharArray(), 6445L, (int)-1157106174L);
      EM[29] = sX("Ꚁ秷ḝ騳썹䕁ꗚ쏫四岰ꑧ\ue2cf⢕蓾₵템".toCharArray(), 76191L, (int)252931484L);
      EM[(int)30L] = sX("쥝더\ue2e6ᬂ䊰\ude9c㣑".toCharArray(), 64726L, -593869566);
      EM[31] = sX("\u242a만塞㶞蠋翽".toCharArray(), 72969L, (int)-658037212L);
      EM[32] = sX("쇢⑼쉧퇺럸퍌Ở".toCharArray(), 33986L, -163544061);
      EM[33] = sX("걫\ueed9艋뉯\u2fe9\uf415ㆇ鋒\uf2e3ጚ".toCharArray(), 19615L, 1851465448);
      EM[(int)34L] = sX("ㅫ蛞멫●鷔⤪챌鋻ప\uf30d\ueded粯㪝\uf298䘒唠灇㤵⢿젾\uded9ゾ셻ப깲꿙எ\ue92d烵쟜헻錿\ud8ccƎ果\uec47螆㔉\ue2cb턒ﭒ".toCharArray(), 88640L, -752692068);
      EM[(int)35L] = sX("╇僤ワ粦蛫\uee9c".toCharArray(), 36355L, 455858723);
      EM[(int)36L] = sX("!Đ෪ꠊ鈙㺞\uaaca".toCharArray(), 65804L, 953356650);
      EM[37] = sX("橹홭푃䇆笨繤".toCharArray(), 44082L, (int)-1375482540L);
      EM[38] = sX("䐱\ue72e͋嶦ꫣ⛜쫇".toCharArray(), 69583L, -2063452188);
      EM[39] = sX("客ᜆ羧\uf416璡瀌誄".toCharArray(), 25829L, -476586909);
      EM[40] = sX("㶒舉മ\udb4e齱\uf5b1".toCharArray(), 94041L, (int)-794527693L);
      EM[(int)41L] = sX("믌\udd61利㚀╫ṅ☲㆓".toCharArray(), 60879L, 657400529);
      EM[(int)42L] = sX("⦮饠왯黮ጃὬ끌".toCharArray(), 10667L, (int)1493650752L);
      EM[43] = sX("⒝휋䶓钚嘨ڄỚ".toCharArray(), 21938L, 1183643585);
      EM[44] = sX("謂殘㨫ﬦ\uf660㭡".toCharArray(), 58642L, -1102851473);
      EM[(int)45L] = sX("틝今ꈦ涪큹顮".toCharArray(), 93934L, -363839359);
      EM[46] = sX("믔谘แꯐ䂾\ue35f쏢琐\ue399豼詋皲ꧩ嫭\ued7c☊㣌\ud98c蚷\ue8de펲◿\uecfd㸦ꖚ\u0e75勻\uf148沲".toCharArray(), 59494L, 2009775280);
      EM[47] = sX("\u2ef5竭痋ꃮ쾩뾾녕".toCharArray(), 12962L, (int)43233375L);
      EM[48] = sX("\u0b50\ue9c7\uf6cc뻆㢺嗺".toCharArray(), 13211L, 1106022489);
      EM[(int)49L] = sX("쿧멢ౝ鷄\uec68﵁鿶끗㆒渏频飌\ue255⇢Ṯ".toCharArray(), 88842L, (int)-595432197L);
      EM[(int)50L] = sX("ຽ㻽菇◤긔\ue7d8늭䨎\udfad㥱졪㔽몳꣑".toCharArray(), 85376L, -1391563185);
      EM[(int)51L] = sX("췻\u0013岯쪲ࣦᐵ\u197e\uee73ᾍ﵀㼽".toCharArray(), 98915L, -774503236);
      EM[52] = sX("ᩳ⽛᱁\ue054ꁽ㉶傫遴\u2e6a\ueae0\uf6b1\uf161鴼䉜翪\udfee䏌漎坾\udfd7ꪈ\uf851ᤐ".toCharArray(), 92382L, 69730941);
      EM[53] = sX("用꯭៷䩪䔛\ue203".toCharArray(), 21023L, (int)1971890271L);
      EM[(int)54L] = sX("\uf440⬩\udd6a珸\ue557⓽薅珎ॻ\ue105暏矉翱늳ꇟꙶ\ud85c㢕✰\ueaa5鄸ﶺ浤⛟쯹厈盧".toCharArray(), 26657L, (int)-1850873117L);
      EM[55] = sX("\uf7d9튀惢\ue8ca艃ᕈ".toCharArray(), 13409L, -1672577833);
      EM[56] = sX("䨒᧵宥䐄鸭㑻잡뎱ӭൽ\uf43e㰮命\uecb9".toCharArray(), 80627L, 2012526135);
      EM[(int)57L] = sX("Ო헼᧤鑮䑰俰ͳ苏難﨩內⠸鴉븏쬮ᝪ歇潹\u009f㻣ט⇘戾㣣㤲➽샿\ue93c턿硸\uda0e\uf64b큕퉆ໜ䓗ᶙ帇뱀".toCharArray(), 14170L, -1344826580);
      EM[58] = sX("બ璻ᜍ䯳먋ᕬ⧻䲆昉僠弶곘\uf383ﱚ襐쐻".toCharArray(), 65307L, (int)462045912L);
      EM[59] = sX("Ữ攉庋쎚톣䱒".toCharArray(), 84053L, (int)1026280235L);
      EM[(int)60L] = sX("ꛋ萡稯\u0e7e㨩먦ླ".toCharArray(), 26225L, (int)90183234L);
      EM[(int)61L] = sX("椉쵷⧫ৎ汰Ṽ㡷".toCharArray(), 21662L, 92335005);
      EM[62] = sX("ﮞ㲩鳢귮涡䎴".toCharArray(), 11717L, -777569717);
      EM[63] = sX("믱룤좫Ⴚ䑃鐼\ue190".toCharArray(), 78787L, (int)2064925877L);
      EM[64] = sX("\u0a55빋⩻‾뗡騖\ue9c9".toCharArray(), 76922L, -227228799);
      EM[65] = sX("∕᱆\uf466觺띙賿".toCharArray(), 19313L, 825613304);
      EM[(int)66L] = sX("헶㏴♃눧렆ឺ쬽".toCharArray(), 44587L, 340417358);
      EM[67] = sX("쬭\ued63অ莈ꫛ".toCharArray(), 81953L, -1215607092);
      EM[(int)68L] = sX("恀貛ṊᲖ꽙췭".toCharArray(), 77237L, (int)-140744475L);
      EM[69] = sX("ꔾ殢ᘬ勚".toCharArray(), 65289L, 916799100);
      EM[70] = sX("ꗽ♐벽ⰻ﨡᪲鳓\ude1a\ue1a8".toCharArray(), 17987L, -436326946);
      EM[(int)71L] = sX("ằ\uecd0ᴩ戒\ue285뭍\u1a9d\uef75♝├潳".toCharArray(), 86098L, -890404213);
      EM[72] = sX("㘷琦蠆鿶ꐂ袩".toCharArray(), 93712L, (int)-442176923L);
      EM[73] = sX("ẖ駀쎆ᇦꋹ챴鞝".toCharArray(), 34459L, -1889385880);
      EM[(int)74L] = sX("郱鞂ꂏ䂁".toCharArray(), 34753L, (int)1820696083L);
      EM[(int)75L] = sX("ؔؠೖ褂俁ూ".toCharArray(), 51717L, 1716909221);
      EM[76] = sX("\uf195㗽豿ᔔಒҢꂼ鞂閃絽⢊햊땾".toCharArray(), 74460L, -1738107859);
      EM[77] = sX("펙홄\ude7c֪瘤\uf397\uf537\udb04船鯄튺⒊⩮\udb80뾇ᤋĒ\ue91a".toCharArray(), 43472L, -1978927830);
      EM[78] = sX("㮫\ue7a6\u0bfe⹒䴚\ue1b4".toCharArray(), 4140L, 1608899509);
      EM[79] = sX("ᐇ卅ǳ\udc6c緾熨깆誅\uf4b4\ue2de摛".toCharArray(), 95994L, (int)640917687L);
      EM[(int)80L] = sX("\udb25ᩡ폿䡎\uedc2꣪".toCharArray(), 10592L, (int)-464686522L);
      EM[(int)81L] = sX("睹⤀걪Ⱞ\uec52䙔䢯".toCharArray(), 8040L, (int)1068308194L);
      EM[82] = sX("΅㝠盯耒㡉\ue631".toCharArray(), 69128L, (int)1747788992L);
      EM[83] = sX("\ue9cd迕懧笞醙፬ԭ".toCharArray(), 83207L, (int)1385413436L);
      EM[(int)84L] = sX("ᇻᵥᵛ\ueda8㥜쁨\u193cࢢ蕲퐼悗䄅螶偳鰹".toCharArray(), 81144L, (int)-439017668L);
      EM[85] = sX(
         "\uee3c愓䔡癛疽ᵎ≎\ud976즯䚓袻飽ၽ嶃勑\ue790ᩭ\ue353鎆┻瓐\u0df9畞䒖슬㾏ᶱ쎿鷓\udf0f衚䪺퍓⺟\ue683좋疐낍\ue493\ueede熍䪞⁒풆惓杚㪞깆㺄畜ԓ遌傕灞ⱘ蔟ﮐ⧑鏈ꦞ끒삉ꓑ反┘䕩".toCharArray(),
         55062L,
         (int)1981118765L
      );
      EM[(int)86L] = sX("켆ﺚᧃ◵\uf781궧呞㭸΅ঝꅚ쇲疎\ude3d◛\uebd1슦樼㰤㤳ힾ腙\u0cdf\ue714歖鈮㘚봯ᙸ낏\ue63e橬䲕ퟔ흙偕쁑骍䭈".toCharArray(), 79946L, 1126808390);
      EM[(int)87L] = sX("녽뎦啶ᩆ쑢섄髾".toCharArray(), 51248L, (int)1571200200L);
      EM[88] = sX("ᆞ⻀긿\uda52阪䜆".toCharArray(), 18712L, (int)1160061912L);
      EM[(int)89L] = sX("\uf152ߔﯿ\uf63f\ud8af牿禋삆ꮍ\ud9e9耺ⲉ렡ҽ䯎\udd0b⣷할⺃镒鵚\uf566\ue6ba즅눼ꓹ偭튴\ue12e磽뻉\uaa3e⚋ꉙ".toCharArray(), 55669L, (int)-1102638205L);
      EM[(int)90L] = sX("䅌\uee5e㢶ᥪ꺣绡".toCharArray(), 58823L, (int)2037744151L);
      EM[(int)91L] = sX("슼\ua638Ļ毾\u0bd9\udb37".toCharArray(), 94988L, 419996783);
      EM[(int)92L] = sX("ᝒ㧼锓朢㻉◎敟".toCharArray(), 51922L, (int)1100000611L);
      EM[(int)93L] = sX("퍯谒\uef07쫖礡\udfbe똊".toCharArray(), 42917L, (int)-960300326L);
      EM[(int)94L] = sX("\uf529ॿ\ude63ਮ퀈鼌ᇈ".toCharArray(), 96990L, (int)491939266L);
      EM[(int)95L] = sX("㽛ਕ衫ྡྷ阹ᵾ".toCharArray(), 51332L, 1374686419);
      EM[96] = sX("⏹\ud883ⓛᶢ歰췴⺞".toCharArray(), 21198L, 2114319697);
      EM[97] = sX("꽅냦癚Զ뉸嬯".toCharArray(), 33450L, 360387006);
      EM[98] = sX("ಝ噢\u0be5\uf02b\ue06b貫䱄鉢诈쇤騨\uf78a怵ಙ礒梨ﳏ\uda9d胧퉺\ud8ce㩓真\ue89aⶮ".toCharArray(), 83089L, (int)1745503145L);
      EM[99] = sX("êᦏ\u0dff娽\udd31钕榌躨ᴬ".toCharArray(), 33306L, (int)1652316462L);
      EM[(int)100L] = sX("㜧߀㜏│沓뼺".toCharArray(), 14811L, (int)-1499717762L);
      EM[101] = sX("ꔮἎᓋ窪鬑늬佢".toCharArray(), 77086L, (int)-368895426L);
      EM[(int)102L] = sX("\u2028䥤픷읊䋺儔䶎".toCharArray(), 32544L, 1832014867);
      EM[(int)103L] = sX("汒⪮\ue8e6ⱳﵸ禎㼦膹낱\ua4ca븝둣".toCharArray(), 2026L, -412848360);
      EM[104] = sX("ѱ젂ꕂ骺ȳꁳꤛꀛ풝襅賋\uda22貑흩䕧㽼望\ue24a".toCharArray(), 13838L, -1451854611);
      EM[(int)105L] = sX("紜₸셧⣺귪⥮".toCharArray(), 70752L, 1834351657);
      EM[106] = sX("\ueb87荖ꀧᒻ湷糂䒌墓㵍㉯纹\uf37f㸫\uf804ꦺ䐷⺛啝ퟟ릈ؤ㈷\ue16a샷ｙꝷ暚ら構硽\uec97ꒋ쮎욊눙\u175f\ude4d郘砋ޞ㺁鸇织ᰅ者爑".toCharArray(), 41412L, (int)-1358327858L);
      EM[(int)107L] = sX("븏".toCharArray(), 96202L, (int)-1999033764L);
      EM[(int)108L] = sX("\ueae2".toCharArray(), 47799L, -1263214386);
      EM[(int)109L] = sX("斟ה霳왏粭倻㘹\u070f灔\uf18d".toCharArray(), 42934L, 975573191);
      EM[(int)110L] = sX("ᤋ\u05fc铓ঋ".toCharArray(), 23679L, -193836920);
      EM[111] = sX("䥎䲛".toCharArray(), 76687L, 1540837575);
      EM[(int)112L] = sX("ꂘ뉂Һ轷↡讌\ue6b6닧될췆\ue663䗛ꂼ譯≡鼏숏\u0b12墟ṱ时蛟垹".toCharArray(), 85873L, (int)1416978385L);
      EM[113] = sX("쓟\ue013좺㑪\ue237쁇".toCharArray(), 17510L, -1218364386);
      EM[114] = sX("䁡涞".toCharArray(), 33400L, -377980098);
      EM[(int)115L] = sX("ᦺ솝킒㸐伕ỷ⪍ﺷ⣲陶᷷뫰蜀嬡\ud8b1컄ᾠ꼾꼏䤦豽酼".toCharArray(), 46792L, 763354327);
      EM[116] = sX("ኀ硋ꅣᔿ쉫䑰½".toCharArray(), 11363L, 734247094);
   }
}
