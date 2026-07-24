package com.student.addon;

/* JADX INFO: compiled from: Timer.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:Timer.class */
public class Timer {
    private long ll;

    public Timer() {
        xR();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean xM(double s) {
        return xS(System.nanoTime() - this.ll) >= ((long) (s * 1000.0d)) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean xN(long ms) {
        return xS(System.nanoTime() - this.ll) >= ms ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean xO(long ms) {
        boolean z = xS(System.nanoTime() - this.ll) >= ms ? 1: 0;
        if (z != 0) {
            xR();
        }
        return z;
    }

    public void xP(long ms) {
        this.ll = System.nanoTime() - (ms * 1000000L);
    }

    public long xQ() {
        return xS(System.nanoTime() - this.ll);
    }

    public void xR() {
        this.ll = System.nanoTime();
    }

    public long xS(long time) {
        return time / 1000000L;
    }

    public long xT() {
        return xS(System.nanoTime() - this.ll);
    }
}
