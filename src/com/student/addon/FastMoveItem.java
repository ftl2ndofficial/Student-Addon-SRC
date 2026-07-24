package com.student.addon;

import com.student.addon.mixin.ICreativeSlot;
import com.student.addon.mixin.IHandledScreen;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.meteor.MouseClickEvent;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.misc.input.KeyAction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import org.slf4j.Logger;

/* JADX INFO: compiled from: FastMoveItem.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:FastMoveItem.class */
public class FastMoveItem extends Module {
    private final SettingGroup qk;
    private final Setting<Keybind> mw;
    

    

    

    public FastMoveItem() {
        super(StudentAddon_o.ql, "Fast-Move-Item", "Giữ phím + click để move hết item cùng loại. Drag LMB để move hàng loạt.");
        this.qk = this.settings.getDefaultGroup();
        this.mw = this.qk.add(((KeybindSetting.Builder) ((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("hold-key")).description("Giữ phím này + click item để move hết cùng loại.")).defaultValue(Keybind.none())).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    private boolean mm() {
        return (InputUtil.isKeyPressed(this.mc.getWindow(), 340) || InputUtil.isKeyPressed(this.mc.getWindow(), 344)) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    @EventHandler
    private void mn(MouseClickEvent event) {
        if (this.mc.player != null && this.mc.interactionManager != null && (this.mc.currentScreen instanceof HandledScreen) && event.action == KeyAction.Press && event.button() == 0 && ((Keybind) this.mw.get()).isPressed()) {
            IHandledScreen d = this.mc.currentScreen;
            double e = (this.mc.mouse.getX() * ((double) this.mc.getWindow().getScaledWidth())) / ((double) this.mc.getWindow().getWidth());
            double f = (this.mc.mouse.getY() * ((double) this.mc.getWindow().getScaledHeight())) / ((double) this.mc.getWindow().getHeight());
            Slot g = d.invokeGetSlotAt(e, f);
            if (g == null || !g.hasStack()) {
                return;
            }
            Item h = g.getStack().getItem();
            int i = this.mc.player.currentScreenHandler.slots.size();
            int j = i - 36L;
            int i2 = g.id >= j ? 1: 0;
            for (Slot b : this.mc.player.currentScreenHandler.slots) {
                if (b.hasStack() && b.getStack().getItem() == h) {
                    if (this.mc.player.isInCreativeMode() && (this.mc.currentScreen instanceof CreativeInventoryScreen)) {
                        if (b.inventory == this.mc.player.getInventory()) {
                            mo(b, 1);
                        }
                    } else if ((b.id >= j ? 1: 0) == i2) {
                        mo(b, 1);
                    }
                }
            }
            event.cancel();
        }
    }

    private void mo(Slot slot, boolean shiftDown) {
        int i;
        if (this.mc.player.isInCreativeMode() && (this.mc.currentScreen instanceof CreativeInventoryScreen)) {
            if (slot.inventory == this.mc.player.getInventory() && shiftDown) {
                boolean a = slot instanceof ICreativeSlot;
                if (a) {
                    i = ((ICreativeSlot) slot).getInnerSlot().id;
                } else {
                    i = slot.id;
                }
                int b = i;
                Logger logger = MeteorClient.LOG;
                String str = "isCreativeSlot={} slot.id={} realId={}";
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(a);
                objArr[1] = Integer.valueOf(slot.id);
                objArr[2] = Integer.valueOf(b);
                logger.info(str, objArr);
                if (b < 0 || b >= this.mc.player.playerScreenHandler.slots.size()) {
                    return;
                }
                this.mc.player.playerScreenHandler.quickMove(this.mc.player, b);
                this.mc.player.playerScreenHandler.sendContentUpdates();
                return;
            }
            return;
        }
        SlotActionType c = shiftDown ? SlotActionType.QUICK_MOVE : SlotActionType.PICKUP;
        this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, slot.id, 0, c, this.mc.player);
    }
}
