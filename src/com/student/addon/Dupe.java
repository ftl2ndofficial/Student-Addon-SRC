package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Formatting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.registry.Registries;

/* JADX INFO: compiled from: Dupe.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:Dupe.class */
public class Dupe extends Module {
    public static final ThreadLocal<Boolean> eK;
    private Identifier pD;
    private Text mP;
    private List<Text> pk;
    private int xl;
    private int zX;
    private long dH;
    private int Bq;
    public String jq;
    public boolean Di;
    private static CallSite lh(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "§e[INFO] §fDetected item: §b";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite li(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "§e[SCAN] §fScanning vulnerabilities";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite lj(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "§e[INFO] §fServer: §c";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    @EventHandler
    private void kU(Render2DEvent event) {
        if (this.jq == null) {
            return;
        }
        int b = this.mc.getWindow().getScaledWidth();
        int c = this.mc.getWindow().getScaledHeight();
        MutableText class_5250VarMethod_43470 = Text.literal(this.jq);
        event.drawContext.getMatrices().pushMatrix();
        event.drawContext.getMatrices().scale(2.5f, 2.5f);
        event.drawContext.drawCenteredTextWithShadow(this.mc.textRenderer, class_5250VarMethod_43470, (int) ((b / 2) / 2.5f), (int) ((c / 2) / 2.5f), 16777215);
        event.drawContext.getMatrices().popMatrix();
    }

    static {
        eK = ThreadLocal.withInitial(() -> {
            return Boolean.valueOf(0);
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Dupe() {
        super(StudentAddon_o.ql, "Dupe", "Dupe item safe");
        this.pD = null;
        this.mP = null;
        this.pk = null;
        this.xl = -1;
        this.zX = 0;
        this.dH = 0L;
        this.Bq = 0;
        this.jq = null;
        this.Di = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        int iIntValue;
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null) {
            return;
        }
        ItemStack c = this.mc.player.getMainHandStack();
        Set<Item> d = new HashSet<>();
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty()) {
                d.add(a.getItem());
            }
        }
        if (c.isEmpty()) {
            toggle();
            return;
        }
        this.pD = Registries.ITEM.getId(c.getItem());
        this.mP = c.getName();
        Formatting e = c.getRarity().getFormatting();
        if (e.getColorValue() != null) {
            iIntValue = e.getColorValue().intValue();
        } else {
            iIntValue = 16777215;
        }
        this.xl = iIntValue;
        List<Text> f = c.getTooltip(Item.class_9635.DEFAULT, this.mc.player, TooltipType.BASIC);
        this.pk = f.size() > 1L? f.subList(1, f.size()) : null;
        this.Di = 0;
        this.zX = 1;
        this.dH = System.currentTimeMillis();
        String g = this.mc.getCurrentServerEntry() != null ? this.mc.getCurrentServerEntry().address : "localhost";
        this.jq = "§e[Loading] §fConnecting...";
        new Thread(() -> {
            try {
                this.jq = (String) lh(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(this.mP.getString()) /* invoke-custom */;
                Thread.sleep(5000L);
                this.jq = (String) lj(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(g) /* invoke-custom */;
                Thread.sleep(1000L);
                this.Bq = ((Integer) this.mc.options.getMaxFps().getValue()).intValue();
                this.mc.execute(() -> {
                    this.mc.options.getMaxFps().setValue(Integer.valueOf(5));
                    this.mc.getInactivityFpsLimiter().setMaxFps(5);
                    this.mc.options.write();
                });
                String[] b2 = new String[3];
                b2[0] = ".";
                b2[1] = "..";
                b2[2] = "...";
                for (int a2 = 0; a2 < 20L; a2++) {
                    this.jq = (String) li(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(b2[a2 % 3L]) /* invoke-custom */;
                    Thread.sleep(500L);
                }
                this.mc.execute(() -> {
                    this.mc.options.getMaxFps().setValue(Integer.valueOf(this.Bq));
                    this.mc.getInactivityFpsLimiter().setMaxFps(this.Bq);
                    this.mc.options.write();
                });
                if ((Math.random() > 0.0d ? 1: 0) != 0) {
                    this.jq = "§a[SUCCESS] §fDupe complete!";
                    this.mc.execute(() -> {
                        this.mc.player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
                    });
                    this.Di = 1;
                    Thread.sleep(1500L);
                    this.jq = null;
                    return;
                }
                this.jq = "§c[FAILED] §fAnti-cheat detected!";
                this.mc.execute(() -> {
                    this.mc.player.playSound(SoundEvents.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                });
                this.Di = 0;
                Thread.sleep(1500L);
                this.jq = null;
                this.mc.execute(() -> {
                    toggle();
                });
            } catch (InterruptedException e2) {
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        this.pD = null;
        this.mP = null;
        this.pk = null;
        this.xl = -1;
        this.Di = 0;
        this.jq = null;
        this.zX = 0;
        if (this.Bq > 0) {
            this.mc.execute(() -> {
                this.mc.options.getMaxFps().setValue(Integer.valueOf(this.Bq));
                this.mc.getInactivityFpsLimiter().setMaxFps(this.Bq);
                this.mc.options.write();
            });
        }
    }

    public Identifier kV() {
        if (this.Di) {
            return this.pD;
        }
        return null;
    }

    public Text kW() {
        if (this.Di) {
            return this.mP;
        }
        return null;
    }

    public List<Text> kX() {
        if (this.Di) {
            return this.pk;
        }
        return null;
    }

    public int kY() {
        return this.Di ? this.xl : 16777215;
    }
}
