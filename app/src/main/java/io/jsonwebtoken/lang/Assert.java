package io.jsonwebtoken.lang;

/* JADX INFO: loaded from: classes10.dex */
public final class Assert {
    private Assert() {
    }

    public static void IsEnabledMessageCompanion(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }
}
