package com.tencent.turingcam;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;

/* JADX INFO: loaded from: classes10.dex */
public class FLlEM {
    public static int a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    public static boolean a() {
        Context context;
        int i = Build.VERSION.SDK_INT;
        synchronized (arWPM.class) {
            context = arWPM.a;
        }
        if (a(context, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            return false;
        }
        if (i >= 29) {
            return Environment.isExternalStorageLegacy();
        }
        return true;
    }
}
