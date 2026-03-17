package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import androidx.core.os.LocaleListCompat;

/* JADX INFO: loaded from: classes6.dex */
public final class LocaleManagerCompat {
    private LocaleManagerCompat() {
    }

    public static LocaleListCompat IsEnabledMessageCompanion(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objIsEnabledMessage = IsEnabledMessage(context);
            if (objIsEnabledMessage != null) {
                return LocaleListCompat.iF_(Api33Impl.gA_(objIsEnabledMessage));
            }
            return LocaleListCompat.IsEnabledMessage();
        }
        return LocaleListCompat.FlutterError(AppLocalesStorageHelper.IsEnabledMessageCompanion(context));
    }

    private static Object IsEnabledMessage(Context context) {
        return context.getSystemService("locale");
    }

    static class Api21Impl {
        private Api21Impl() {
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static LocaleList gA_(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }
    }
}
