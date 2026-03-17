package androidx.appcompat.app;

import androidx.core.os.LocaleListCompat;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class LocaleOverlayHelper {
    private LocaleOverlayHelper() {
    }

    static LocaleListCompat IsEnabledMessage(LocaleListCompat localeListCompat, LocaleListCompat localeListCompat2) {
        Locale localeIsEnabledMessage;
        if (localeListCompat == null || localeListCompat.FlutterError()) {
            return LocaleListCompat.IsEnabledMessage();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < localeListCompat.ColorUtils() + localeListCompat2.ColorUtils(); i++) {
            if (i < localeListCompat.ColorUtils()) {
                localeIsEnabledMessage = localeListCompat.IsEnabledMessage(i);
            } else {
                localeIsEnabledMessage = localeListCompat2.IsEnabledMessage(i - localeListCompat.ColorUtils());
            }
            if (localeIsEnabledMessage != null) {
                linkedHashSet.add(localeIsEnabledMessage);
            }
        }
        return LocaleListCompat.IsEnabledMessage((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }
}
