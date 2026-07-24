package com.student.addon;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.entity.EntityType;
import net.minecraft.util.math.BlockPos;

/* JADX INFO: compiled from: SpawnerESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerESP_bB.class */
public final class SpawnerESP_bB extends Record {
    private final BlockPos fi;
    private final String wW;
    private final double sU;
    private final EntityType<?> nx;
    private final boolean cK;

    public SpawnerESP_bB(BlockPos pos, String mobLabel, double distanceBlocks, EntityType<?> spawnedType, boolean isSMP) {
        this.fi = pos;
        this.wW = mobLabel;
        this.sU = distanceBlocks;
        this.nx = spawnedType;
        this.cK = isSMP;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, SpawnerESP_bB.class), SpawnerESP_bB.class, "pos;mobLabel;distanceBlocks;spawnedType;isSMP", "FIELD:LbB;->fi:Lnet/minecraft/BlockPos;", "FIELD:LbB;->wW:Ljava/lang/String;", "FIELD:LbB;->sU:D", "FIELD:LbB;->nx:Lnet/minecraft/EntityType;", "FIELD:LbB;->cK:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, SpawnerESP_bB.class), SpawnerESP_bB.class, "pos;mobLabel;distanceBlocks;spawnedType;isSMP", "FIELD:LbB;->fi:Lnet/minecraft/BlockPos;", "FIELD:LbB;->wW:Ljava/lang/String;", "FIELD:LbB;->sU:D", "FIELD:LbB;->nx:Lnet/minecraft/EntityType;", "FIELD:LbB;->cK:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, SpawnerESP_bB.class, Object.class), SpawnerESP_bB.class, "pos;mobLabel;distanceBlocks;spawnedType;isSMP", "FIELD:LbB;->fi:Lnet/minecraft/BlockPos;", "FIELD:LbB;->wW:Ljava/lang/String;", "FIELD:LbB;->sU:D", "FIELD:LbB;->nx:Lnet/minecraft/EntityType;", "FIELD:LbB;->cK:Z").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public BlockPos rY() {
        return this.fi;
    }

    public String rZ() {
        return this.wW;
    }

    public double sa() {
        return this.sU;
    }

    public EntityType<?> sb() {
        return this.nx;
    }

    public boolean sc() {
        return this.cK;
    }
}
