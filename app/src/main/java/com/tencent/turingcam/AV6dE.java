package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public class AV6dE {
    public static void a(StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append(",");
        }
        sb.append("T:");
        long j = ljcUp.a;
        sb.append(j);
        sb.append(",");
        sb.append("LT:");
        sb.append(System.currentTimeMillis() - j);
    }
}
