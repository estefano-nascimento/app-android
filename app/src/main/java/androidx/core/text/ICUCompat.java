package androidx.core.text;

import android.os.Build;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class ICUCompat {
    private static Method IsEnabledMessage;

    static {
        if (Build.VERSION.SDK_INT < 24) {
            try {
                IsEnabledMessage = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private ICUCompat() {
    }

    static class Api24Impl {
        private Api24Impl() {
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }
    }
}
