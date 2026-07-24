package com.student.addon;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.client.network.ClientPlayerEntity;

/* JADX INFO: renamed from: p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VersionUtil.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:p.class */
public class VersionUtil {
    public static ItemStack av(ClientPlayerEntity player, int slot) {
        return player.getInventory().getStack(slot);
    }

    public static ItemStack aw(ClientPlayerEntity player, int armorType) {
        return player.getInventory().getStack(armorType);
    }

    public static int ax(ClientPlayerEntity player) {
        return player.getInventory().getSelectedSlot();
    }

    public static void ay(ClientPlayerEntity player, int slot) {
        player.getInventory().setSelectedSlot(slot);
    }

    public static double az(Entity entity) {
        return entity.lastRenderX;
    }

    public static double aA(Entity entity) {
        return entity.lastRenderY;
    }

    public static double aB(Entity entity) {
        return entity.lastRenderZ;
    }

    public static DefaultedList<ItemStack> aC(ClientPlayerEntity player) {
        return null;
    }
}
