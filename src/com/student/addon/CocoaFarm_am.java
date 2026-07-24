package com.student.addon;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: renamed from: am, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CocoaFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:am.class */
public class CocoaFarm_am {
    final BlockPos zq;
    final Direction zW;

    CocoaFarm_am(BlockPos logPos, Direction face) {
        this.zq = logPos;
        this.zW = face;
    }

    BlockPos hX() {
        return this.zq.offset(this.zW);
    }
}
