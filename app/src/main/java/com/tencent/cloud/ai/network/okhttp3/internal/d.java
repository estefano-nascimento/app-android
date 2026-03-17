package com.tencent.cloud.ai.network.okhttp3.internal;

import com.tencent.cloud.ai.network.okhttp3.p;

/* JADX INFO: loaded from: classes10.dex */
public final class d {
    public static boolean FlutterError(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static String IsEnabledMessageCompanion(p pVar) {
        String strColorUtilsCompanion = pVar.ColorUtilsCompanion();
        String strIsEnabledMessageCompanion = pVar.IsEnabledMessageCompanion();
        if (strIsEnabledMessageCompanion == null) {
            return strColorUtilsCompanion;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtilsCompanion);
        sb.append('?');
        sb.append(strIsEnabledMessageCompanion);
        return sb.toString();
    }
}
