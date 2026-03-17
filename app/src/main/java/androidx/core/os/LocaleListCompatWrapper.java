package androidx.core.os;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class LocaleListCompatWrapper implements LocaleListInterface {
    private final Locale[] ColorUtilsCompanion;
    private final String WakelockPlusApiCompanion;
    private static final Locale[] IsEnabledMessageCompanion = new Locale[0];
    private static final Locale FlutterError = new Locale("en", "XA");
    private static final Locale IsEnabledMessage = new Locale("ar", "XB");
    private static final Locale ColorUtils = LocaleListCompat.IsEnabledMessage("en-Latn");

    @Override // androidx.core.os.LocaleListInterface
    public final Object FlutterError() {
        return null;
    }

    @Override // androidx.core.os.LocaleListInterface
    public final Locale IsEnabledMessage(int i) {
        if (i >= 0) {
            Locale[] localeArr = this.ColorUtilsCompanion;
            if (i < localeArr.length) {
                return localeArr[i];
            }
        }
        return null;
    }

    @Override // androidx.core.os.LocaleListInterface
    public final boolean IsEnabledMessage() {
        return this.ColorUtilsCompanion.length == 0;
    }

    @Override // androidx.core.os.LocaleListInterface
    public final int ColorUtilsCompanion() {
        return this.ColorUtilsCompanion.length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocaleListCompatWrapper)) {
            return false;
        }
        Locale[] localeArr = ((LocaleListCompatWrapper) obj).ColorUtilsCompanion;
        if (this.ColorUtilsCompanion.length != localeArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Locale[] localeArr2 = this.ColorUtilsCompanion;
            if (i >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i].equals(localeArr[i])) {
                return false;
            }
            i++;
        }
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.ColorUtilsCompanion) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int i = 0;
        while (true) {
            Locale[] localeArr = this.ColorUtilsCompanion;
            if (i < localeArr.length) {
                sb.append(localeArr[i]);
                if (i < this.ColorUtilsCompanion.length - 1) {
                    sb.append(',');
                }
                i++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }

    LocaleListCompatWrapper(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.ColorUtilsCompanion = IsEnabledMessageCompanion;
            this.WakelockPlusApiCompanion = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < localeArr.length; i++) {
            Locale locale = localeArr[i];
            if (locale == null) {
                StringBuilder sb2 = new StringBuilder("list[");
                sb2.append(i);
                sb2.append("] is null");
                throw new NullPointerException(sb2.toString());
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                ColorUtils(sb, locale2);
                if (i < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.ColorUtilsCompanion = (Locale[]) arrayList.toArray(new Locale[0]);
        this.WakelockPlusApiCompanion = sb.toString();
    }

    static void ColorUtils(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb.append('-');
        sb.append(locale.getCountry());
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api21Impl {
        private Api21Impl() {
        }
    }

    @Override // androidx.core.os.LocaleListInterface
    public final String ColorUtils() {
        return this.WakelockPlusApiCompanion;
    }
}
