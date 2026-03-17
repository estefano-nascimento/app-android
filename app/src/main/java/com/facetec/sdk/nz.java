package com.facetec.sdk;

import com.google.common.net.HttpHeaders;

/* JADX INFO: loaded from: classes4.dex */
public final class nz {
    static {
        pq.d("\"\\");
        pq.d("\t ,=");
    }

    public static long e(mw mwVar) {
        return c(mwVar.c().c(HttpHeaders.CONTENT_LENGTH));
    }

    private static long c(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static void a(mi miVar, mv mvVar, mm mmVar) {
        if (miVar == mi.a) {
            return;
        }
        ml.b(mvVar, mmVar).isEmpty();
    }

    public static boolean a(mw mwVar) {
        if (mwVar.d().a().equals("HEAD")) {
            return false;
        }
        int iE = mwVar.e();
        return (((iE >= 100 && iE < 200) || iE == 204 || iE == 304) && e(mwVar) == -1 && !"chunked".equalsIgnoreCase(mwVar.b(HttpHeaders.TRANSFER_ENCODING))) ? false : true;
    }

    public static int e(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int b(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static int c(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
