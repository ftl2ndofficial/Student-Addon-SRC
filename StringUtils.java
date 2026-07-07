public class StringUtils {
   public static String a(String text) {
      StringBuilder c = new StringBuilder();
      char[] var2 = b.toCharArray();
      int var3 = var2.length;

      for (int var4 = (int)0L; var4 < var3; var4++) {
         char a = var2[var4];
         switch (a) {
            case 'x':
            case 'Χ':
            case 'χ':
            case 'Х':
            case 'х':
            case 'Ｘ':
            case 'ｘ':
               c.append((char)((int)120L));
               break;
            case 'ǫ':
            case 'ꞯ':
            case 'Ｑ':
            case 'ｑ':
               c.append('q');
               break;
            case 'ɢ':
            case 'Ｇ':
            case 'ｇ':
               c.append((char)((int)103L));
               break;
            case 'ɪ':
            case 'Ι':
            case 'І':
            case 'і':
            case 'Ｉ':
            case 'ｉ':
               c.append('i');
               break;
            case 'ɴ':
            case 'Ν':
            case 'η':
            case 'П':
            case 'п':
            case 'Ｎ':
            case 'ｎ':
               c.append('n');
               break;
            case 'ʀ':
            case 'Ｒ':
            case 'ｒ':
               c.append((char)((int)114L));
               break;
            case 'ʏ':
            case 'Υ':
            case 'У':
            case 'у':
            case 'Ｙ':
            case 'ｙ':
               c.append('y');
               break;
            case 'ʙ':
            case 'Β':
            case 'β':
            case 'В':
            case 'в':
            case 'Ｂ':
            case 'ｂ':
               c.append((char)((int)98L));
               break;
            case 'ʜ':
            case 'Η':
            case 'Н':
            case 'н':
            case 'Ｈ':
            case 'ｈ':
               c.append((char)((int)104L));
               break;
            case 'ʟ':
            case 'Ｌ':
            case 'ｌ':
               c.append((char)((int)108L));
               break;
            case 'Α':
            case 'α':
            case 'А':
            case 'а':
            case 'ᴀ':
            case 'Ａ':
            case 'ａ':
               c.append((char)((int)97L));
               break;
            case 'Ε':
            case 'ε':
            case 'Е':
            case 'е':
            case 'ᴇ':
            case 'Ｅ':
            case 'ｅ':
               c.append('e');
               break;
            case 'Ζ':
            case 'ᴢ':
            case 'Ｚ':
            case 'ｚ':
               c.append('z');
               break;
            case 'Κ':
            case 'κ':
            case 'К':
            case 'к':
            case 'ᴋ':
            case 'Ｋ':
            case 'ｋ':
               c.append('k');
               break;
            case 'Μ':
            case 'М':
            case 'м':
            case 'ᴍ':
            case 'Ｍ':
            case 'ｍ':
               c.append('m');
               break;
            case 'Ο':
            case 'ο':
            case 'О':
            case 'о':
            case 'ᴏ':
            case 'Ｏ':
            case 'ｏ':
               c.append((char)((int)111L));
               break;
            case 'Ρ':
            case 'ρ':
            case 'Р':
            case 'р':
            case 'ᴘ':
            case 'Ｐ':
            case 'ｐ':
               c.append((char)((int)112L));
               break;
            case 'Τ':
            case 'τ':
            case 'Т':
            case 'т':
            case 'ᴛ':
            case 'Ｔ':
            case 'ｔ':
               c.append((char)((int)116L));
               break;
            case 'ν':
            case 'ᴠ':
            case 'Ｖ':
            case 'ｖ':
               c.append('v');
               break;
            case 'υ':
            case 'ᴜ':
            case 'Ｕ':
            case 'ｕ':
               c.append((char)((int)117L));
               break;
            case 'ω':
            case 'ᴡ':
            case 'Ｗ':
            case 'ｗ':
               c.append((char)((int)119L));
               break;
            case 'Ѕ':
            case 'ѕ':
            case 'ꜱ':
            case 'Ｓ':
            case 'ｓ':
               c.append((char)((int)115L));
               break;
            case 'Ј':
            case 'ј':
            case 'ᴊ':
            case 'Ｊ':
            case 'ｊ':
               c.append((char)((int)106L));
               break;
            case 'С':
            case 'с':
            case 'ᴄ':
            case 'Ｃ':
            case 'ｃ':
               c.append((char)((int)99L));
               break;
            case 'ᴅ':
            case 'Ｄ':
            case 'ｄ':
               c.append((char)((int)100L));
               break;
            case '″':
               c.append('"');
               break;
            case '　':
               c.append((char)((int)32L));
               break;
            case 'ꜰ':
            case 'Ｆ':
            case 'ｆ':
               c.append((char)((int)102L));
               break;
            case '！':
               c.append('!');
               break;
            case '＃':
               c.append('#');
               break;
            case '＄':
               c.append((char)((int)36L));
               break;
            case '％':
               c.append('%');
               break;
            case '＆':
               c.append('&');
               break;
            case '＇':
               c.append((char)((int)39L));
               break;
            case '（':
               c.append((char)((int)40L));
               break;
            case '）':
               c.append(')');
               break;
            case '＊':
               c.append('*');
               break;
            case '＋':
               c.append((char)((int)43L));
               break;
            case '，':
               c.append((char)((int)44L));
               break;
            case '－':
               c.append('-');
               break;
            case '．':
               c.append('.');
               break;
            case '／':
               c.append((char)((int)47L));
               break;
            case '０':
               c.append((char)((int)48L));
               break;
            case '１':
               c.append('1');
               break;
            case '２':
               c.append((char)((int)50L));
               break;
            case '３':
               c.append((char)((int)51L));
               break;
            case '４':
               c.append('4');
               break;
            case '５':
               c.append('5');
               break;
            case '６':
               c.append((char)((int)54L));
               break;
            case '７':
               c.append('7');
               break;
            case '８':
               c.append((char)((int)56L));
               break;
            case '９':
               c.append((char)((int)57L));
               break;
            case '：':
               c.append((char)((int)58L));
               break;
            case '；':
               c.append(';');
               break;
            case '＜':
               c.append('<');
               break;
            case '＝':
               c.append('=');
               break;
            case '＞':
               c.append((char)((int)62L));
               break;
            case '？':
               c.append((char)((int)63L));
               break;
            case '＠':
               c.append((char)((int)64L));
               break;
            case '［':
               c.append((char)((int)91L));
               break;
            case '＼':
               c.append((char)((int)92L));
               break;
            case '］':
               c.append(']');
               break;
            case '＾':
               c.append('^');
               break;
            case '＿':
               c.append((char)((int)95L));
               break;
            case '｀':
               c.append((char)((int)96L));
               break;
            case '｛':
               c.append((char)((int)123L));
               break;
            case '｜':
               c.append((char)((int)124L));
               break;
            case '｝':
               c.append((char)((int)125L));
               break;
            case '～':
               c.append((char)((int)126L));
               break;
            default:
               c.append(Character.toLowerCase(a));
         }
      }

      return c.toString().toLowerCase();
   }
}
