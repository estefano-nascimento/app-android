package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
public final class nv {
    public static int a;
    public static int d;

    public static boolean d(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public static boolean e(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static int b() {
        int i = a;
        a = i + 1;
        if (i % 6475074 != 0) {
            return d;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        d = iFreeMemory;
        return iFreeMemory;
    }
}
