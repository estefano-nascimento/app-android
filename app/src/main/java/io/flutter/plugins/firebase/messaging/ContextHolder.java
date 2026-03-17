package io.flutter.plugins.firebase.messaging;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class ContextHolder {
    private static Context applicationContext;

    public static void setApplicationContext(Context context) {
        applicationContext = context;
    }

    public static Context getApplicationContext() {
        return applicationContext;
    }
}
