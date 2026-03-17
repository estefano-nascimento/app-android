package com.tencent.turingcam;

import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes10.dex */
public class ORjG3 {
    public static String a(String str) {
        int iIndexOf;
        String[] strArrSplit = str.split(" ", 3);
        if (strArrSplit.length <= 2 || !"rwxp".equals(strArrSplit[1]) || (iIndexOf = strArrSplit[2].indexOf(47)) == -1) {
            return null;
        }
        String strTrim = strArrSplit[2].substring(iIndexOf).trim();
        if (strTrim.startsWith("/data/")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strArrSplit[1]);
        sb.append(Global.SEMICOLON);
        sb.append(strTrim);
        return sb.toString();
    }
}
