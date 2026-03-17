package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class ba {
    public static void a(Object obj, Class cls) {
        if (obj == null) {
            throw new IllegalStateException(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
        }
    }
}
