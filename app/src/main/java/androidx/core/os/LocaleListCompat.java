package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import com.dynatrace.android.agent.Global;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class LocaleListCompat {
    private static final LocaleListCompat ColorUtilsCompanion = IsEnabledMessage(new Locale[0]);
    private final LocaleListInterface IsEnabledMessageCompanion;

    private LocaleListCompat(LocaleListInterface localeListInterface) {
        this.IsEnabledMessageCompanion = localeListInterface;
    }

    public static LocaleListCompat iF_(LocaleList localeList) {
        return new LocaleListCompat(new LocaleListPlatformWrapper(localeList));
    }

    public final Object IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion.FlutterError();
    }

    public static LocaleListCompat IsEnabledMessage(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return iF_(Api24Impl.iG_(localeArr));
        }
        return new LocaleListCompat(new LocaleListCompatWrapper(localeArr));
    }

    public final Locale IsEnabledMessage(int i) {
        return this.IsEnabledMessageCompanion.IsEnabledMessage(i);
    }

    public final boolean FlutterError() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    public final int ColorUtils() {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
    }

    public final String ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion.ColorUtils();
    }

    public static LocaleListCompat FlutterError(String str) {
        if (str == null || str.isEmpty()) {
            return IsEnabledMessage();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Api21Impl.ColorUtils(strArrSplit[i]);
        }
        return IsEnabledMessage(localeArr);
    }

    static Locale IsEnabledMessage(String str) {
        if (str.contains(Global.HYPHEN)) {
            String[] strArrSplit = str.split(Global.HYPHEN, -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else if (str.contains(Global.UNDERSCORE)) {
            String[] strArrSplit2 = str.split(Global.UNDERSCORE, -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        } else {
            return new Locale(str);
        }
        StringBuilder sb = new StringBuilder("Can not parse language tag: [");
        sb.append(str);
        sb.append("]");
        throw new IllegalArgumentException(sb.toString());
    }

    static class Api21Impl {
        private static final Locale[] ColorUtilsCompanion = {new Locale("en", "XA"), new Locale("ar", "XB")};

        private Api21Impl() {
        }

        static Locale ColorUtils(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LocaleListCompat) && this.IsEnabledMessageCompanion.equals(((LocaleListCompat) obj).IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    public final String toString() {
        return this.IsEnabledMessageCompanion.toString();
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static LocaleList iG_(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    public static LocaleListCompat IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
