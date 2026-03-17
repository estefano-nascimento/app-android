package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class Android {
    private static final Class<?> ColorUtilsCompanion = IsEnabledMessageCompanion("libcore.io.Memory");
    private static final boolean IsEnabledMessage;

    Android() {
    }

    static {
        IsEnabledMessage = IsEnabledMessageCompanion("org.robolectric.Robolectric") != null;
    }

    private static <T> Class<T> IsEnabledMessageCompanion(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean ColorUtilsCompanion() {
        return (ColorUtilsCompanion == null || IsEnabledMessage) ? false : true;
    }

    static Class<?> IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
