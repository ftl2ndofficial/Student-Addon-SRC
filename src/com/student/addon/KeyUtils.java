package com.student.addon;

import meteordevelopment.meteorclient.MeteorClient;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.glfw.GLFW;

/* JADX INFO: compiled from: KeyUtils.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:KeyUtils.class */
public final class KeyUtils {
    

    

    

    public static CharSequence xI(int key) {
        switch (key) {
            case -1:
                return EncryptedString.xx("Unknown");
            case 0:
                return EncryptedString.xx("LMB");
            case 1:
                return EncryptedString.xx("RMB");
            case 2:
                return EncryptedString.xx("MMB");
            case 32:
                return EncryptedString.xx("Space");
            case 39:
                return EncryptedString.xx("Apostrophe");
            case 44:
                return EncryptedString.xx("Comma");
            case 59:
                return EncryptedString.xx("Semicolon");
            case 61:
                return EncryptedString.xx("Equals");
            case 91:
                return EncryptedString.xx("Left Bracket");
            case 92:
                return EncryptedString.xx("Backslash");
            case 93:
                return EncryptedString.xx("Right Bracket");
            case 96:
                return EncryptedString.xx("Grave Accent");
            case 161:
                return EncryptedString.xx("World 1");
            case 162:
                return EncryptedString.xx("World 2");
            case 256:
                return EncryptedString.xx("Esc");
            case 257:
                return EncryptedString.xx("Enter");
            case 258:
                return EncryptedString.xx("Tab");
            case 259:
                return EncryptedString.xx("Backspace");
            case 260:
                return EncryptedString.xx("Insert");
            case 261:
                return EncryptedString.xx("Delete");
            case 262:
                return EncryptedString.xx("Arrow Right");
            case 263:
                return EncryptedString.xx("Arrow Left");
            case 264:
                return EncryptedString.xx("Arrow Down");
            case 265:
                return EncryptedString.xx("Arrow Up");
            case 266:
                return EncryptedString.xx("Page Up");
            case 267:
                return EncryptedString.xx("Page Down");
            case 268:
                return EncryptedString.xx("Home");
            case 269:
                return EncryptedString.xx("End");
            case 280:
                return EncryptedString.xx("Caps Lock");
            case 281:
                return EncryptedString.xx("Scroll Lock");
            case 282:
                return EncryptedString.xx("Num Lock");
            case 283:
                return EncryptedString.xx("Print Screen");
            case 284:
                return EncryptedString.xx("Pause");
            case 290:
                return EncryptedString.xx("F1");
            case 291:
                return EncryptedString.xx("F2");
            case 292:
                return EncryptedString.xx("F3");
            case 293:
                return EncryptedString.xx("F4");
            case 294:
                return EncryptedString.xx("F5");
            case 295:
                return EncryptedString.xx("F6");
            case 296:
                return EncryptedString.xx("F7");
            case 297:
                return EncryptedString.xx("F8");
            case 298:
                return EncryptedString.xx("F9");
            case 299:
                return EncryptedString.xx("F10");
            case 300:
                return EncryptedString.xx("F11");
            case 301:
                return EncryptedString.xx("F12");
            case 302:
                return EncryptedString.xx("F13");
            case 303:
                return EncryptedString.xx("F14");
            case 304:
                return EncryptedString.xx("F15");
            case 305:
                return EncryptedString.xx("F16");
            case 306:
                return EncryptedString.xx("F17");
            case 307:
                return EncryptedString.xx("F18");
            case 308:
                return EncryptedString.xx("F19");
            case 309:
                return EncryptedString.xx("F20");
            case 310:
                return EncryptedString.xx("F21");
            case 311:
                return EncryptedString.xx("F22");
            case 312:
                return EncryptedString.xx("F23");
            case 313:
                return EncryptedString.xx("F24");
            case 314:
                return EncryptedString.xx("F25");
            case 335:
                return EncryptedString.xx("Numpad Enter");
            case 340:
                return EncryptedString.xx("Left Shift");
            case 341:
                return EncryptedString.xx("Left Control");
            case 342:
                return EncryptedString.xx("Left Alt");
            case 343:
                return EncryptedString.xx("Left Super");
            case 344:
                return EncryptedString.xx("Right Shift");
            case 345:
                return EncryptedString.xx("Right Control");
            case 346:
                return EncryptedString.xx("Right Alt");
            case 347:
                return EncryptedString.xx("Right Super");
            case 348:
                return EncryptedString.xx("Menu");
            default:
                String b = GLFW.glfwGetKeyName(key, 0);
                if (b == null) {
                    return EncryptedString.xx("None");
                }
                return StringUtils.capitalize(b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public static boolean xJ(int n) {
        return n <= 8L? GLFW.glfwGetMouseButton(MeteorClient.mc.getWindow().getHandle(), n) == 1L? 1: 0: GLFW.glfwGetKey(MeteorClient.mc.getWindow().getHandle(), n) == 1? 1: 0;
    }
}
