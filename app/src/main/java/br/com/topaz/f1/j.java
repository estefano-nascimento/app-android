package br.com.topaz.f1;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static LinkedHashMap<String, byte[]> a = new LinkedHashMap<>();

    public static boolean c(String str) {
        return a.containsKey(str);
    }

    public static byte[] b(String str) {
        return a.get(str);
    }

    public static void a(String str, byte[] bArr) {
        a.put(str, bArr);
    }

    public static void a(String str) {
        a.remove(str);
    }
}
