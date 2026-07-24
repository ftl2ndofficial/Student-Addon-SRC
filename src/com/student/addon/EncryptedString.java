package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.nio.CharBuffer;
import java.security.SecureRandom;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: EncryptedString.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:EncryptedString.class */
public class EncryptedString implements AutoCloseable, CharSequence {
    private final char[] gN;
    private final char[] eg;
    private final int qT;
    private static final SecureRandom BG;
    private boolean aC;
    private static CallSite xE(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Index: ";
        objArr[1] = ", Length: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite xF(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = "Invalid subsequence range: ";
        objArr[1] = " to ";
        objArr[2] = " (length: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public EncryptedString(String string) {
        this.aC = 0;
        if (string == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        this.qT = string.length();
        this.gN = xz(Math.min(this.qT, 128));
        this.eg = new char[this.qT];
        string.getChars(0, this.qT, this.eg, 0);
        xA(this.eg, this.gN, 0, this.qT);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public EncryptedString(char[] original, char[] original2) {
        this.aC = 0;
        if (original == null || original2 == null) {
            throw new IllegalArgumentException("Neither encrypted value nor key can be null");
        }
        if (original2.length == 0) {
            throw new IllegalArgumentException("Encryption key cannot be empty");
        }
        this.qT = original.length;
        this.eg = Arrays.copyOf(original, original.length);
        this.gN = Arrays.copyOf(original2, original2.length);
    }

    public static EncryptedString xx(String s) {
        return new EncryptedString(s);
    }

    public static EncryptedString xy(String s, String s2) {
        if (s == null || s2 == null) {
            throw new IllegalArgumentException("Neither encrypted data nor key can be null");
        }
        return new EncryptedString(s.toCharArray(), s2.toCharArray());
    }

    private static char[] xz(int n) {
        char[] c = new char[n];
        for (int a = 0; a < n; a++) {
            c[a] = (char) BG.nextInt(65536);
        }
        return c;
    }

    private static void xA(char[] array, char[] array2, int n, int n2) {
        for (int b = 0; b < n2; b++) {
            int a = n + b;
            array[a] = (char) (array[a] ^ array2[b % array2.length]);
        }
    }

    @Override // java.lang.CharSequence
    public int length() {
        xD();
        return this.qT;
    }

    @Override // java.lang.CharSequence
    public char charAt(int n) {
        xD();
        if (n < 0 || n >= this.qT) {
            throw new IndexOutOfBoundsException((String) xE(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(n, this.qT) /* invoke-custom */);
        }
        return (char) (this.eg[n] ^ this.gN[n % this.gN.length]);
    }

    @Override // java.lang.CharSequence
    @NotNull
    public CharSequence subSequence(int n, int n2) {
        xD();
        if (n < 0 || n2 > this.qT || n > n2) {
            throw new IndexOutOfBoundsException((String) xF(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(n, n2, this.qT) /* invoke-custom */);
        }
        int d = n2 - n;
        char[] e = new char[d];
        System.arraycopy(this.eg, n, e, 0, d);
        char[] f = new char[d];
        for (int a = 0; a < d; a++) {
            f[a] = this.gN[(n + a) % this.gN.length];
        }
        xA(e, this.gN, 0, d);
        xA(e, f, 0, d);
        return new EncryptedString(e, f);
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        xD();
        char[] cArr = new char[this.qT];
        for (int i = 0; i < this.qT; i++) {
            cArr[i] = charAt(i);
        }
        String str = new String(cArr);
        Arrays.fill(cArr, 0== true ? (char) 1 : (char) 0);
        return str;
    }

    @NotNull
    public String xB() {
        xD();
        return toString();
    }

    public CharBuffer xC() {
        xD();
        CharBuffer b = CharBuffer.allocate(this.qT);
        for (int a = 0; a < this.qT; a++) {
            b.put(a, charAt(a));
        }
        b.flip();
        return b.asReadOnlyBuffer();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [char, int] */
    @Override // java.lang.AutoCloseable
    public void close() {
        if (!this.aC) {
            Arrays.fill(this.eg, 0== true ? (char) 1 : (char) 0);
            Arrays.fill(this.gN, 0L);
            this.aC = 1;
        }
    }

    private void xD() {
        if (this.aC) {
            throw new IllegalStateException("This EncryptedString has been closed and cannot be used");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean, int] */
    public boolean equals(Object o) {
        xD();
        if (this == o) {
            return 1;
        }
        if (!(o instanceof CharSequence)) {
            return 0;
        }
        if (this.qT != ((CharSequence) o).length()) {
            return 0;
        }
        for (int a = 0; a < this.qT; a++) {
            if (charAt(a) != ((CharSequence) o).charAt(a)) {
                return 0;
            }
        }
        return 1;
    }

    public int hashCode() {
        xD();
        int b = 0;
        for (int a = 0; a < this.qT; a++) {
            b = ((31) * b) + charAt(a);
        }
        return b;
    }

    static {
        BG = new SecureRandom();
    }
}
