package com.tencent.cloud.ai.network.okhttp3.internal.http;

import com.google.common.net.HttpHeaders;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.k;
import com.tencent.cloud.ai.network.okhttp3.l;
import com.tencent.cloud.ai.network.okhttp3.o;
import com.tencent.cloud.ai.network.okhttp3.p;
import com.tencent.cloud.ai.network.okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class c {
    public static final ByteString ColorUtilsCompanion = ByteString.IsEnabledMessageCompanion("\"\\");
    public static final ByteString IsEnabledMessageCompanion = ByteString.IsEnabledMessageCompanion("\t ,=");

    public static void IsEnabledMessage(l lVar, p pVar, o oVar) {
        if (lVar == l.IsEnabledMessageCompanion || k.ColorUtils(pVar, oVar).isEmpty()) {
            return;
        }
    }

    public static int FlutterError(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int ColorUtilsCompanion(String str, int i) {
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

    public static long IsEnabledMessageCompanion(Response response) {
        String strColorUtils = response.Messages_gKt.ColorUtils(HttpHeaders.CONTENT_LENGTH);
        if (strColorUtils != null) {
            try {
                return Long.parseLong(strColorUtils);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    public static boolean ColorUtilsCompanion(Response response) {
        if (response.FlutterError.ColorUtilsCompanion.equals("HEAD")) {
            return false;
        }
        int i = response.ColorUtilsCompanion;
        if (((i >= 100 && i < 200) || i == 204 || i == 304) && IsEnabledMessageCompanion(response) == -1) {
            String strColorUtils = response.Messages_gKt.ColorUtils(HttpHeaders.TRANSFER_ENCODING);
            if (strColorUtils == null) {
                strColorUtils = null;
            }
            if (!"chunked".equalsIgnoreCase(strColorUtils)) {
                return false;
            }
        }
        return true;
    }
}
