package com.tencent.could.component.common.ai.eventreport.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("?FaceIdToken=");
        sb.append(str2);
        return sb.toString();
    }
}
