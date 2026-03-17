package com.tencent.turingcam;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class arWPM {
    public static Context a;

    public static boolean a(Context context) {
        synchronized (arWPM.class) {
            if (a != null) {
                return true;
            }
            if (context == null) {
                return false;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                return false;
            }
            a = applicationContext;
            return true;
        }
    }

    public static Context a() {
        Context context;
        synchronized (arWPM.class) {
            context = a;
        }
        return context;
    }
}
