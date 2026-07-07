import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.recipebook.RecipeResultCollection;
import net.minecraft.client.gui.screen.recipebook.RecipeResultCollection.RecipeFilterMode;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.display.SlotDisplayContexts;
import net.minecraft.screen.AbstractCraftingScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class AutoCraft extends Module {
   private final SettingGroup wA = this.settings.getDefaultGroup();
   private final Setting<List<Item>> vw = this.wA
      .add(((Builder)((Builder)((Builder)new Builder().name("items")).description("Items you want to get crafted.")).defaultValue(List.of())).build());
   private final Setting<Boolean> oY = this.wA
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("anti-desync"))
                  .description("Try to prevent inventory desync."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Boolean> bU = this.wA
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("craft-all"))
                  .description("Crafts maximum possible amount per craft (shift-clicking)"))
               .defaultValue(false))
            .build()
      );
   private int Dn = 0;
   private boolean lz = false;
   private RecipeDisplayEntry Ah = null;
   private final Setting<Boolean> iz = this.wA
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("drop"))
                  .description("Automatically drops crafted items (useful for when not enough inventory space)"))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Integer> ne = this.wA
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("craft-delay"))
                  .description("Ticks to wait between crafts."))
               .defaultValue(5))
            .min((int)0L)
            .max(20)
            .sliderMax(20)
            .build()
      );
   private static String[] nE = new String[12];

   public AutoCraft() {
      super(StudentAddon3.Df, "auto-craft", "Automatically crafts items.");
   }

   public void onDeactivate() {
      this.lz = (boolean)((int)0L);
      this.Ah = null;
   }

   @EventHandler
   private void cp(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (meteordevelopment.meteorclient.utils.Utils.canUpdate() && this.mc.interactionManager != null) {
         if (!((List)this.vw.get()).isEmpty()) {
            if (this.Dn > 0) {
               this.Dn -= (int)1L;
            } else if (this.mc.player.field_7512 instanceof AbstractCraftingScreenHandler a) {
               if ((Boolean)this.oY.get()) {
                  this.mc.player.method_31548().updateItems();
               }

               List<Item> h = (List<Item>)this.vw.get();
               if (this.Ah == null) {
                  for (RecipeResultCollection e : this.mc.player.getRecipeBook().getOrderedResults()) {
                     for (RecipeDisplayEntry d : e.filter(RecipeFilterMode.CRAFTABLE)) {
                        for (ItemStack b : d.display().result().getStacks(SlotDisplayContexts.createParameters(this.mc.world))) {
                           if (h.contains(b.getItem())) {
                              this.Ah = d;
                              break;
                           }
                        }

                        if (this.Ah != null) {
                           break;
                        }
                     }

                     if (this.Ah != null) {
                        break;
                     }
                  }
               }

               if (this.Ah != null) {
                  List<ItemStack> i = this.Ah.display().result().getStacks(SlotDisplayContexts.createParameters(this.mc.world));
                  boolean j = i.stream().anyMatch(bx -> h.contains(bx.getItem()));
                  if (!j) {
                     this.Ah = null;
                     this.lz = false;
                  } else if (!this.lz) {
                     this.mc.interactionManager.clickRecipe(a.field_7763, this.Ah.id(), (Boolean)this.bU.get());
                     this.lz = true;
                     this.Dn = 3;
                  } else {
                     Slot k = a.getOutputSlot();
                     if (!k.getStack().isEmpty()) {
                        this.mc
                           .interactionManager
                           .clickSlot(a.field_7763, k.id, 1, this.iz.get() ? SlotActionType.THROW : SlotActionType.QUICK_MOVE, this.mc.player);
                        this.lz = (boolean)((int)0L);
                        this.Dn = (Integer)this.ne.get();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      cs();
   }

   private static String cr(char[] var0, long var1, int var3) {
      int var4 = (int)-1778343611L ^ var3;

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

   private static void cs() {
      nE[(int)0L] = cr("㢅\uf796枚飜\udd99쥄㴒䏶䘻薨䜲ᒧꡥ읿妝\udf7d涑\ud83f⍮ኌ髝\ue07cЪ㦒⪔匊䨔".toCharArray(), 7222L, -1998901019);
      nE[1] = cr("\udc91䦥뛧\ue62e\uf62d".toCharArray(), 13811L, (int)90882760L);
      nE[2] = cr("\ue300ꔒ⹁坰䠌\uf407\ue4baㄘ案狨\uf6ab约ᴻ唝\ue22c発\ue0c7㇄炿딺픺ᯕᘵ\udea5娽悛㎪\uece8\ue671".toCharArray(), 37292L, (int)-448256574L);
      nE[(int)3L] = cr(
         "ꐿ㨾ꏞ과\ue6f9턆谂賎䵛ኞᤓꞳ伵ꡟ䳺儽䳝\u0fe5顬嚓⯕숥ꠟ鸹ފ窘껚ớ輷鉩\ue75a쌲륃䚅ꊟ㸆撇ዂᬙ펚䙆㌝밉址悌聍ꛈઇﰙ\uee95ﲓ姙巙횉ᘟ᱒鵐妖䒋뽜푖䔟쪖\ufbd1娠㾞醄刧\uf0bb贕꾏蓇\ue90bഏᖞូ蔩맖".toCharArray(),
         6669L,
         (int)889041550L
      );
      nE[(int)4L] = cr("\ue690뭁꡷髝쒀倨怆啓炀".toCharArray(), 69545L, 1073959263);
      nE[(int)5L] = cr("\ueef1婋ꈊꅞ㼀ꩡ皋\uf6ac궄斣꽍".toCharArray(), 18922L, (int)1680587483L);
      nE[6] = cr("㿦腔\u1f4f꯬謻쇦\u2d7d鳖븮뢿".toCharArray(), 40013L, (int)-1189655537L);
      nE[7] = cr("栯耱ധ팵㎨ൈ睪\ue0caŇ檼얳".toCharArray(), 93844L, (int)944103734L);
      nE[(int)8L] = cr("뫔㸳⏛怯쨘汪셞겗挿푊圜䒾嚳懋ꭎ輆읓㣧×믽曈窸蒌篮䉸ꑽꀿ須朄\udbb1\ue6dd뙱".toCharArray(), 32642L, (int)1880051664L);
      nE[(int)9L] = cr(
         "쾢鄭컏ꝝ\ufb42⊞\u2e6f䉂Ž㮱⁓\ud8d6甹鴐蘎颯疕㔊\udda0쎞ɞ嚹謺罿䃹蝴㤐ᾪ芐ᥩ\u1afe⢏鑟뵋죗뵀\uf1dc쵎\uf858\udf43䋊삓幝숗垗闉힋痂灑㉟\ude9e怔赟\uea1c쭑榘\ue511".toCharArray(), 1177L, 179477461
      );
      nE[10] = cr("줍꧑凳乺륦哵쑇䮀违ู铽撮큂ꄉጞ\ua83b㠖澳\uf11d⇲ጁ吵嫵魭铹㌿떮뀞標蜓".toCharArray(), 1502L, -1895906361);
      nE[(int)11L] = cr("ﰖ絙薄礧".toCharArray(), 48027L, -1767881778);
   }
}
