package com.student.addon;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3d;

/* JADX INFO: renamed from: b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:b.class */
public final class Utils {
    private static CallSite n(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Error downloading file: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    public static Color b(int alpha, int offset) {
        return new Color(255, 255, 255, alpha);
    }

    public static File c() throws URISyntaxException {
        return new File(Utils.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath());
    }

    public static void d(String urlString, File targetFile) {
        try {
            URL e = new URL(urlString);
            HttpURLConnection f = (HttpURLConnection) e.openConnection();
            f.setRequestMethod("GET");
            f.setConnectTimeout(5000);
            f.setReadTimeout(10000);
            InputStream d = f.getInputStream();
            try {
                FileOutputStream c = new FileOutputStream(targetFile);
                try {
                    byte[] a = new byte[1024];
                    while (true) {
                        int b = d.read(a);
                        if (b == -1) {
                            break;
                        } else {
                            c.write(a, 0, b);
                        }
                    }
                    c.flush();
                    c.close();
                    if (d != null) {
                        d.close();
                    }
                    f.disconnect();
                } catch (Throwable th) {
                    try {
                        c.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } finally {
            }
        } catch (Exception g) {
            System.err.println((String) n(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(g.getMessage()) /* invoke-custom */);
            g.printStackTrace();
        }
    }

    public static void e(Vector3d destination, Vec3d source) {
        destination.x = source.x;
        destination.y = source.y;
        destination.z = source.z;
    }

    public static void f(Vector3d destination, Vector3d source) {
        destination.x = source.x;
        destination.y = source.y;
        destination.z = source.z;
    }

    public static Vector3d g(Vec3d vec3d) {
        return new Vector3d(vec3d.x, vec3d.y, vec3d.z);
    }

    public static Vec3d h(Vector3d vector3d) {
        return new Vec3d(vector3d.x, vector3d.y, vector3d.z);
    }

    public static double i(double start, double end, double progress) {
        return start + ((end - start) * progress);
    }

    public static Vector3d j(Vector3d start, Vector3d end, double progress) {
        return new Vector3d(i(start.x, end.x, progress), i(start.y, end.y, progress), i(start.z, end.z, progress));
    }

    public static double k(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    public static float l(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    public static int m(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
