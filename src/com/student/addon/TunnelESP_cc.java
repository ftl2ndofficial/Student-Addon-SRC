package com.student.addon;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.util.math.Box;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: compiled from: TunnelESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TunnelESP_cc.class */
public final class TunnelESP_cc extends Record {
    private final Box hY;
    private final TunnelESP_cd rD;

    /* JADX INFO: Access modifiers changed from: private */
    TunnelESP_cc(Box box, TunnelESP_cd type) {
        this.hY = box;
        this.rD = type;
    }

    @Override // java.lang.Record
    public final String toString() {
        return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, TunnelESP_cc.class), TunnelESP_cc.class, "box;type", "FIELD:Lcc;->hY:Lnet/minecraft/Box;", "FIELD:Lcc;->rD:Lcd;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final int hashCode() {
        return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, TunnelESP_cc.class), TunnelESP_cc.class, "box;type", "FIELD:Lcc;->hY:Lnet/minecraft/Box;", "FIELD:Lcc;->rD:Lcd;").dynamicInvoker().invoke(this) /* invoke-custom */;
    }

    @Override // java.lang.Record
    public final boolean equals(Object o) {
        return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, TunnelESP_cc.class, Object.class), TunnelESP_cc.class, "box;type", "FIELD:Lcc;->hY:Lnet/minecraft/Box;", "FIELD:Lcc;->rD:Lcd;").dynamicInvoker().invoke(this, o) /* invoke-custom */;
    }

    public Box wC() {
        return this.hY;
    }

    public TunnelESP_cd wD() {
        return this.rD;
    }
}
