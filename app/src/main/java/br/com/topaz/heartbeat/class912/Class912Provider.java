package br.com.topaz.heartbeat.class912;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public final class Class912Provider {
    private static Class912 instance;

    public static Class912 getInstance(Context context) {
        Class912 class912;
        synchronized (Class912Provider.class) {
            if (context == null) {
                throw new IllegalArgumentException("context == null");
            }
            if (instance == null) {
                instance = new Class912Impl(context.getApplicationContext());
            }
            class912 = instance;
        }
        return class912;
    }

    private Class912Provider() {
    }
}
