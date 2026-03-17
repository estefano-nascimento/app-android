package com.tencent.turingcam;

import android.content.Context;
import android.os.Process;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class o4LU5 {
    public static final String a = IJMwu.a(IJMwu.A0);
    public static final String b = IJMwu.a(IJMwu.B0);
    public static boolean c = false;

    public static void a(Context context, sUvea suvea) {
        try {
            if (c) {
                return;
            }
            c = true;
            long jA = suvea.a(context, "502");
            int iMyUid = Process.myUid();
            if (jA == 0 || iMyUid == 0 || iMyUid == jA) {
                return;
            }
            suvea.a(context, "101", "", true);
            suvea.b(context, 0L);
            HashMap map = new HashMap();
            map.put("901", "");
            sUvea.a(context, map);
            new File(a(context)).delete();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String a(Context context) {
        File dir = context.getDir(a, 0);
        if (dir == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dir.getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("1");
        File file = new File(sb.toString());
        if (!file.exists() && !file.mkdirs()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getAbsolutePath());
        sb2.append(str);
        sb2.append(b);
        return sb2.toString();
    }
}
