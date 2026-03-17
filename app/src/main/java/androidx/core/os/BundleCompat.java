package androidx.core.os;

import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class BundleCompat {
    private BundleCompat() {
    }

    public static <T> T IsEnabledMessageCompanion(Bundle bundle, String str, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) Api33Impl.IsEnabledMessage(bundle, str, cls);
        }
        T t = (T) bundle.getParcelable(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static <T> T IsEnabledMessage(Bundle bundle, String str, Class<T> cls) {
            return (T) bundle.getParcelable(str, cls);
        }
    }
}
