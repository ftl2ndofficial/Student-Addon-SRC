import meteordevelopment.meteorclient.MeteorClient;
import org.lwjgl.glfw.GLFW;

public final class KeyUtils {
   private static String[] pk = new String[(int)70L];

   public static CharSequence xJ(int key) {
      switch (a) {
         case -1:
            return EncryptedString.xy("Unknown");
         case 0:
            return EncryptedString.xy("LMB");
         case 1:
            return EncryptedString.xy("RMB");
         case 2:
            return EncryptedString.xy("MMB");
         case 32:
            return EncryptedString.xy("Space");
         case 39:
            return EncryptedString.xy("Apostrophe");
         case 44:
            return EncryptedString.xy("Comma");
         case 59:
            return EncryptedString.xy("Semicolon");
         case 61:
            return EncryptedString.xy("Equals");
         case 91:
            return EncryptedString.xy("Left Bracket");
         case 92:
            return EncryptedString.xy("Backslash");
         case 93:
            return EncryptedString.xy("Right Bracket");
         case 96:
            return EncryptedString.xy("Grave Accent");
         case 161:
            return EncryptedString.xy("World 1");
         case 162:
            return EncryptedString.xy("World 2");
         case 256:
            return EncryptedString.xy("Esc");
         case 257:
            return EncryptedString.xy("Enter");
         case 258:
            return EncryptedString.xy("Tab");
         case 259:
            return EncryptedString.xy("Backspace");
         case 260:
            return EncryptedString.xy("Insert");
         case 261:
            return EncryptedString.xy("Delete");
         case 262:
            return EncryptedString.xy("Arrow Right");
         case 263:
            return EncryptedString.xy("Arrow Left");
         case 264:
            return EncryptedString.xy("Arrow Down");
         case 265:
            return EncryptedString.xy("Arrow Up");
         case 266:
            return EncryptedString.xy("Page Up");
         case 267:
            return EncryptedString.xy("Page Down");
         case 268:
            return EncryptedString.xy("Home");
         case 269:
            return EncryptedString.xy("End");
         case 280:
            return EncryptedString.xy("Caps Lock");
         case 281:
            return EncryptedString.xy("Scroll Lock");
         case 282:
            return EncryptedString.xy("Num Lock");
         case 283:
            return EncryptedString.xy("Print Screen");
         case 284:
            return EncryptedString.xy("Pause");
         case 290:
            return EncryptedString.xy("F1");
         case 291:
            return EncryptedString.xy("F2");
         case 292:
            return EncryptedString.xy("F3");
         case 293:
            return EncryptedString.xy("F4");
         case 294:
            return EncryptedString.xy("F5");
         case 295:
            return EncryptedString.xy("F6");
         case 296:
            return EncryptedString.xy("F7");
         case 297:
            return EncryptedString.xy("F8");
         case 298:
            return EncryptedString.xy("F9");
         case 299:
            return EncryptedString.xy("F10");
         case 300:
            return EncryptedString.xy("F11");
         case 301:
            return EncryptedString.xy("F12");
         case 302:
            return EncryptedString.xy("F13");
         case 303:
            return EncryptedString.xy("F14");
         case 304:
            return EncryptedString.xy("F15");
         case 305:
            return EncryptedString.xy("F16");
         case 306:
            return EncryptedString.xy("F17");
         case 307:
            return EncryptedString.xy("F18");
         case 308:
            return EncryptedString.xy("F19");
         case 309:
            return EncryptedString.xy("F20");
         case 310:
            return EncryptedString.xy("F21");
         case 311:
            return EncryptedString.xy("F22");
         case 312:
            return EncryptedString.xy("F23");
         case 313:
            return EncryptedString.xy("F24");
         case 314:
            return EncryptedString.xy("F25");
         case 335:
            return EncryptedString.xy("Numpad Enter");
         case 340:
            return EncryptedString.xy("Left Shift");
         case 341:
            return EncryptedString.xy("Left Control");
         case 342:
            return EncryptedString.xy("Left Alt");
         case 343:
            return EncryptedString.xy("Left Super");
         case 344:
            return EncryptedString.xy("Right Shift");
         case 345:
            return EncryptedString.xy("Right Control");
         case 346:
            return EncryptedString.xy("Right Alt");
         case 347:
            return EncryptedString.xy("Right Super");
         case 348:
            return EncryptedString.xy("Menu");
         default:
            String b = GLFW.glfwGetKeyName(a, 0);
            return b == null ? EncryptedString.xy("None") : org.apache.commons.lang3.StringUtils.capitalize(b);
      }
   }

   public static boolean xK(int n) {
      if (a <= (int)8L) {
         return (boolean)(GLFW.glfwGetMouseButton(MeteorClient.mc.getWindow().getHandle(), a) == (int)1L ? (int)1L : false);
      } else {
         return (boolean)(GLFW.glfwGetKey(MeteorClient.mc.getWindow().getHandle(), a) == (int)1L ? (int)1L : false);
      }
   }

   static {
      xM();
   }

   private static String xL(char[] var0, long var1, int var3) {
      int var4 = (int)-1005455719L ^ var3;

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

   private static void xM() {
      pk[(int)0L] = xL("묆뻼妌".toCharArray(), 73494L, 1381731796);
      pk[(int)1L] = xL("縞㹾\ue2c1䵬嗔燯頷\uefbcㆊ".toCharArray(), 51112L, -1269543074);
      pk[(int)2L] = xL("바㕖⩘\ue50bȕ\ue0beẙﮙꢍ榛蘵\ue4a7".toCharArray(), 27166L, (int)-2060799141L);
      pk[(int)3L] = xL("䰄誔㶾".toCharArray(), 86180L, (int)703995583L);
      pk[(int)4L] = xL("相\ue5b3".toCharArray(), 84725L, -929284362);
      pk[(int)5L] = xL("龛酤嬧".toCharArray(), 38055L, (int)-1763311901L);
      pk[(int)6L] = xL("ຒ腻".toCharArray(), 71879L, (int)-436897364L);
      pk[7] = xL("嫶\uf204㡧".toCharArray(), 74122L, (int)-139341124L);
      pk[(int)8L] = xL("禆䵐⯰".toCharArray(), 68200L, 2115070944);
      pk[9] = xL("㯓ꃣ駧".toCharArray(), 35233L, (int)1755595581L);
      pk[(int)10L] = xL("㫒乤뤍썛选ᦿ\u09d5툰랖껹ᔬ볐뛱".toCharArray(), 48966L, 1147729900);
      pk[(int)11L] = xL("럡叓겕\udfacƩ\u1f7f帣意".toCharArray(), 69813L, (int)-1445594592L);
      pk[(int)12L] = xL("礦ლ\uf361\uf383䙸妍篽\ua632\ud80b⤜▜".toCharArray(), 18356L, (int)-1710057898L);
      pk[(int)13L] = xL("ඊ戧".toCharArray(), 28516L, 813484826);
      pk[14] = xL("喫ꢂ爍䇢鯬㩡犠ᷠ圲".toCharArray(), 8867L, (int)1546332481L);
      pk[(int)15L] = xL("ꔝꃑﲻ뾰䂁".toCharArray(), 31753L, 1151789934);
      pk[16] = xL("㻿盯".toCharArray(), 6389L, 660992509);
      pk[(int)17L] = xL("ﱄ찈".toCharArray(), 33244L, 354761227);
      pk[(int)18L] = xL("머㵜镲".toCharArray(), 71661L, 1462481606);
      pk[(int)19L] = xL("\ue577╢틬뎒".toCharArray(), 41136L, (int)-1553110167L);
      pk[(int)20L] = xL("墕\ue5ab萡\ud9b6银\ue823".toCharArray(), 92056L, -479066770);
      pk[21] = xL("ۓ▫穁ঢ়ﴋ椐\udde8".toCharArray(), 47565L, 390082670);
      pk[(int)22L] = xL("偂\udda3埱".toCharArray(), 55143L, 310847484);
      pk[23] = xL("⑮騏의".toCharArray(), 63316L, -1717594420);
      pk[(int)24L] = xL("镀삈䁒繶佐Ṋ".toCharArray(), 44244L, (int)-1309387090L);
      pk[25] = xL("ࢣ埐ၒꄜ\uec84\ud951点䕤ࡀ".toCharArray(), 11012L, (int)1912787088L);
      pk[(int)26L] = xL("欽⩌㖩".toCharArray(), 64378L, (int)-483595186L);
      pk[27] = xL("\udad7栣ꇶ௱\ue3d9뙥喿㵤\ue68b逞\ue431乿".toCharArray(), 81839L, -267648528);
      pk[(int)28L] = xL("疳룦뿚\ue9cf㊢殐顥춌".toCharArray(), 50807L, (int)-1249841197L);
      pk[(int)29L] = xL("帨\u0d80ꌹﯣ러帔鲓\uf6fb".toCharArray(), 40889L, (int)-791994908L);
      pk[(int)30L] = xL("뒷뙖\u0088ᨔി篩ｶ㒔\uef82".toCharArray(), 19023L, (int)-267208941L);
      pk[31] = xL("ﶪ萚\ue2f5ሾ".toCharArray(), 81013L, (int)-1243061004L);
      pk[32] = xL("궃戰击䰊艻綦".toCharArray(), 81860L, (int)-152050163L);
      pk[(int)33L] = xL("糑Ꞑᓮ䐢ࠗৈᵛ\uf4c0謀".toCharArray(), 28611L, (int)-1638237402L);
      pk[34] = xL("\uf5b1댦৴ᡗ廠謧툏".toCharArray(), 69936L, (int)-2131476569L);
      pk[35] = xL("壪ά".toCharArray(), 86240L, -1982952690);
      pk[(int)36L] = xL("⅊Ⲍ".toCharArray(), 10132L, 716290762);
      pk[37] = xL("㿟\udc2c랊".toCharArray(), 52971L, -177356605);
      pk[38] = xL("ᜥ끓\uf7be\uebb6ꢾ".toCharArray(), 58750L, 1538848348);
      pk[(int)39L] = xL("䭜퉣줨舤α\ue765䎄\ud88eꪙ뱁\ue37e".toCharArray(), 24117L, 1009011249);
      pk[40] = xL("骃\uf0f5㠩⸘甩䖝끊뿒ꔸ턽".toCharArray(), 67633L, -1107277838);
      pk[41] = xL("᳕㟿倰顰聣㗵┒㛠\u18af㺳".toCharArray(), 7490L, (int)-635384893L);
      pk[42] = xL("둲鮞".toCharArray(), 15311L, (int)-58992404L);
      pk[(int)43L] = xL("\uf22b汧뭀줼藢퉷蹠鼧銆薌".toCharArray(), 52807L, -1737516842);
      pk[44] = xL("\ufbcb\uf3e4ż\uefe8⍡诹ᾖ༫쏢\ude6e失".toCharArray(), 9082L, 1710865046);
      pk[(int)45L] = xL("뗔ᨇ杋语膒\ueb75Ꙕ韜炎搬苪唕".toCharArray(), 81397L, 205157652);
      pk[(int)46L] = xL("ꖆ鮓㴶".toCharArray(), 19740L, -827534432);
      pk[(int)47L] = xL("으㼴꼯".toCharArray(), 68700L, (int)-564693921L);
      pk[48] = xL("\ue965ᵿ烞".toCharArray(), 53744L, (int)-1757897648L);
      pk[(int)49L] = xL("齰ﵜ\ud991".toCharArray(), 15104L, (int)815955975L);
      pk[(int)50L] = xL("蔾⳥틿".toCharArray(), 76202L, (int)2046307542L);
      pk[51] = xL("楐닚\uddab\ue913\ud9a5᪡䛖ය埂㡹㧯壝".toCharArray(), 41540L, (int)1886955489L);
      pk[(int)52L] = xL("\u16fc鶄모ꚇ戄唖헖\ue1c6\uefcfΎ".toCharArray(), 10998L, 1480216381);
      pk[(int)53L] = xL("䇏⓶팮秸\ue5d1".toCharArray(), 82175L, -749049847);
      pk[(int)54L] = xL("縞녪逡莓䢄䷜쒪\udb2f䁹飿".toCharArray(), 87223L, (int)-865915826L);
      pk[(int)55L] = xL("\ueee7欦겎묆担".toCharArray(), 96799L, -2109159108);
      pk[56] = xL("냐ꐸ\ue04dꘫ你꜕\ue504\uf16d慉磮鼱\uf58a腈".toCharArray(), 72545L, 625073426);
      pk[(int)57L] = xL("鿧䏌讑\ue3d3ᅼ\uf407⇍稆闭誆쁾ᠿ".toCharArray(), 82663L, -263221547);
      pk[58] = xL("᠓\uee07చ".toCharArray(), 80679L, (int)816858859L);
      pk[(int)59L] = xL("暨썌倠".toCharArray(), 99187L, (int)1494501292L);
      pk[(int)60L] = xL("熲ꉎ勹됿\uf489咅압瓗ᒱឩ﮾".toCharArray(), 15126L, (int)-570297010L);
      pk[61] = xL("斊䰼旿뽞".toCharArray(), 70092L, 1155803043);
      pk[(int)62L] = xL("\ue10d蒤\uf2d0".toCharArray(), 31758L, (int)285795896L);
      pk[(int)63L] = xL("ਗ਼叨㘅\uf017⢀ꞕྏ甃붜".toCharArray(), 13721L, (int)1928196616L);
      pk[(int)64L] = xL("櫷㌘\u0ef5".toCharArray(), 50377L, 1622293089);
      pk[65] = xL("┐僺\ue401춦덴ศ\u12b6".toCharArray(), 64006L, 150583522);
      pk[(int)66L] = xL("\uf4a4ᱼ᷸".toCharArray(), 53234L, 422409332);
      pk[(int)67L] = xL("軓졌痄섋镀辕좼".toCharArray(), 43988L, 1618958574);
      pk[(int)68L] = xL("盶\ud9be".toCharArray(), 3318L, (int)1667043997L);
      pk[(int)69L] = xL("ኴ厘˸".toCharArray(), 70569L, (int)2019884998L);
   }
}
