import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

public class TrapBuild1 extends Module {
   private final SettingGroup gT = this.settings.getDefaultGroup();
   private final Setting<TrapBuild> Bl = this.gT
      .add(((Builder)((Builder)((Builder)new Builder().name("mode")).description("Chế độ đặt block.")).defaultValue(TrapBuild.ss)).build());
   private final Setting<List<Block>> rQ = this.gT
      .add(
         ((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
                  .name("blocks"))
               .description("Danh sách block để đặt."))
            .defaultValue(new Block[]{Blocks.OBSIDIAN})
            .build()
      );
   private final Setting<Set<EntityType<?>>> xd;
   private final Setting<Integer> iI;
   private int cM;
   private static String[] pt = new String[10];

   public TrapBuild1() {
      super(StudentAddon3.fB, "Trap-Build", "Đặt block bẫy entity.");
      SettingGroup var10001 = this.gT;
      meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)new meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder()
            .name("entities"))
         .description("Danh sách entity để bẫy.");
      EntityType[] var10003 = new EntityType[(int)1L];
      var10003[(int)0L] = EntityType.PLAYER;
      this.xd = var10001.add(var10002.defaultValue(var10003).build());
      this.iI = this.gT
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("delay"))
                     .description("Delay giữa mỗi lần đặt (tick)."))
                  .defaultValue((int)0L))
               .min((int)0L)
               .sliderMax((int)10L)
               .build()
         );
      this.cM = 0;
   }

   @EventHandler
   private void uI(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.mc.interactionManager != null) {
            if (this.mc.interactionManager.getCurrentGameMode() != GameMode.SPECTATOR) {
               if (this.cM > 0) {
                  this.cM -= (int)1L;
               } else {
                  this.cM = (Integer)this.iI.get();
                  int e = (int)-1L;

                  for (int c = (int)0L; c < 9; c++) {
                     ItemStack b = this.mc.player.method_31548().method_5438(c);
                     if (b.getItem() instanceof BlockItem a && ((List)this.rQ.get()).contains(a.getBlock())) {
                        e = c;
                        break;
                     }
                  }

                  if (e != (int)-1L) {
                     int f = this.mc.player.method_31548().getSelectedSlot();
                     this.mc.getNetworkHandler().method_52787(new UpdateSelectedSlotC2SPacket(e));
                     this.mc.world.getEntities().forEach(bx -> {
                        if (bx != this.mc.player) {
                           if (((Set)this.xd.get()).contains(bx.getType())) {
                              for (BlockPos ax : this.uJ(bx.method_24515())) {
                                 if (this.mc.world.method_8320(ax).method_26215()) {
                                    this.uK(ax);
                                 }
                              }
                           }
                        }
                     });
                     this.mc.getNetworkHandler().method_52787(new UpdateSelectedSlotC2SPacket(f));
                  }
               }
            }
         }
      }
   }

   private List<BlockPos> uJ(BlockPos origin) {
      List<BlockPos> b = new ArrayList<>();
      switch ((TrapBuild)this.Bl.get()) {
         case ss:
            b.add(a.north());
            b.add(a.south());
            b.add(a.east());
            b.add(a.west());
            b.add(a.north().up());
            b.add(a.south().up());
            b.add(a.east().up());
            b.add(a.west().up());
            b.add(a.up(2));
            break;
         case Ab:
            b.add(a);
            break;
         case te:
            b.add(a.add((int)0L, (int)0L, 0));
            b.add(a.add((int)0L, 1, (int)0L));
      }

      return b;
   }

   private void uK(BlockPos pos) {
      for (Direction c : Direction.values()) {
         BlockPos a = d.offset(c);
         if (!this.mc.world.method_8320(a).method_26215()) {
            Vec3d b = Vec3d.ofCenter(d).add(c.getOffsetX() * 0.5, c.getOffsetY() * 0.5, c.getOffsetZ() * 0.5);
            this.mc.getNetworkHandler().method_52787(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(b, c.getOpposite(), a, false), 0));
            return;
         }
      }
   }

   static {
      uN();
   }

   private static String uM(char[] var0, long var1, int var3) {
      int var4 = (int)406403600L ^ var3;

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

   private static void uN() {
      pt[(int)0L] = uM("蚬゚튵\u124f\uecdc瞄᧧컬忶〩藞囕碊ʤ\uf26b殆제堎⣝쉗緼ɔ驆뾑".toCharArray(), 37555L, (int)-1901289686L);
      pt[1] = uM("㙤럎洣翊鶝".toCharArray(), 42991L, -2109013643);
      pt[(int)2L] = uM("聯⅐訪\uda5b폖▫穡錜Ã䟝ቌ嗤⡕鲝晫⫱\uf6c4\udb9a\n銮曚".toCharArray(), 3428L, (int)845081739L);
      pt[3] = uM("쎗녀컺㨖졥页\uec49좶η쏘\ue5ce옖欚涄ﳎ\udef3쫗\uabff放숢㓪쾣踶\uf557ꊌ뮔ℽ홐䲔ﬓ".toCharArray(), 11558L, (int)2018610757L);
      pt[(int)4L] = uM("៵ࣗ샛垫❈푷㤻㊮\ude45땽".toCharArray(), 76214L, 1026687863);
      pt[5] = uM("Ꟈ툲̫涒".toCharArray(), 9489L, -982241707);
      pt[(int)6L] = uM("\ude05훑⾅螠⽯坾".toCharArray(), 99822L, -1155407463);
      pt[7] = uM("颛贬ꨜ躻⫌佖凷₼輀봉憌颓蘃㡎ኅꍟ砅伞揖\uf286苃훡牰".toCharArray(), 87340L, 421538379);
      pt[8] = uM("婃摩咔끯ꦵ㟜\uf6b7穮痯\ueba9ᨚ\ueb2d룢靰꣭\uda74‴".toCharArray(), 1525L, -250093824);
      pt[(int)9L] = uM("ꢡႋ㧖町㥰쎶쪳꼌".toCharArray(), 49411L, 281900157);
   }
}
