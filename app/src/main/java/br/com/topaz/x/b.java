package br.com.topaz.x;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static long a = 0;
    private static boolean b = true;

    public static boolean b() {
        return b;
    }

    public static void a() {
        if (a == 0) {
            a = System.currentTimeMillis();
        } else {
            b = false;
        }
    }
}
