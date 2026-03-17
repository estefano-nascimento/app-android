package androidx.core.os;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;

/* JADX INFO: loaded from: classes2.dex */
public final class ConfigurationCompat {
    private ConfigurationCompat() {
    }

    public static LocaleListCompat IsEnabledMessageCompanion(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? LocaleListCompat.iF_(Api24Impl.iE_(configuration)) : LocaleListCompat.IsEnabledMessage(configuration.locale);
    }

    public static void FlutterError(Configuration configuration, LocaleListCompat localeListCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.FlutterError(configuration, localeListCompat);
        } else {
            if (localeListCompat.FlutterError()) {
                return;
            }
            configuration.setLocale(localeListCompat.IsEnabledMessage(0));
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static LocaleList iE_(Configuration configuration) {
            return configuration.getLocales();
        }

        static void FlutterError(Configuration configuration, LocaleListCompat localeListCompat) {
            configuration.setLocales((LocaleList) localeListCompat.IsEnabledMessageCompanion());
        }
    }
}
