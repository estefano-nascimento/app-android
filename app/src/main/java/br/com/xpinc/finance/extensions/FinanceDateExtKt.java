package br.com.xpinc.finance.extensions;

import android.text.format.DateUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\u001a(\u0010\u0003\u001a\u00020\u0004*\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\t\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\u0004\u001a\u001e\u0010\f\u001a\u00020\u0004*\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0001\u001a<\u0010\r\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t\u001a(\u0010\u0011\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\t\u001a\u001e\u0010\u0013\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0001\u001a\u001e\u0010\u0014\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\t\u001a\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"FULL_DATE_FORMAT", "", "DATE_FORMAT", "parseToDate", "Ljava/util/Date;", "locale", "Ljava/util/Locale;", "format", "enterTimeZone", "Ljava/util/TimeZone;", "isToday", "", "parseToDateWithUTCTimeZone", "formatStringDateTo", "enterFormat", "outFormat", "outTimeZone", "formatDateTo", "timezone", "formatDateToWithSPTimeZone", "toDateFormatRequest", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "getDateByDaysBefore", "value", "", "extensions_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FinanceDateExtKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static /* synthetic */ Date ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Date dateFlutterError = FlutterError(str, Locale.getDefault(), str2, TimeZone.getDefault());
        int i4 = FlutterError + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dateFlutterError;
    }

    private static Date FlutterError(String str, Locale locale, String str2, TimeZone timeZone) {
        Date date;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(timeZone, "");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, locale);
            simpleDateFormat.setTimeZone(timeZone);
            date = simpleDateFormat.parse(str);
            Intrinsics.checkNotNull(date);
        } catch (Exception unused) {
            date = new Date();
        }
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return date;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final boolean IsEnabledMessage(Date date) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        boolean zIsToday = DateUtils.isToday(date.getTime());
        int i4 = FlutterError + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsToday;
    }

    public static /* synthetic */ Date ColorUtils(String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(str, Locale.getDefault(), str2);
        }
        FlutterError(str, Locale.getDefault(), str2);
        throw null;
    }

    private static Date FlutterError(String str, Locale locale, String str2) {
        Date dateFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(locale, "");
            Intrinsics.checkNotNullParameter(str2, "");
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            Intrinsics.checkNotNullExpressionValue(timeZone, "");
            dateFlutterError = FlutterError(str, locale, str2, timeZone);
            int i3 = 15 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(locale, "");
            Intrinsics.checkNotNullParameter(str2, "");
            TimeZone timeZone2 = TimeZone.getTimeZone("UTC");
            Intrinsics.checkNotNullExpressionValue(timeZone2, "");
            dateFlutterError = FlutterError(str, locale, str2, timeZone2);
        }
        int i4 = ColorUtilsCompanion + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dateFlutterError;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(String str, Locale locale, String str2, String str3, TimeZone timeZone, TimeZone timeZone2, int i) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            locale = Locale.getDefault();
        }
        Locale locale2 = locale;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 11;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str2 = "yyyy-MM-dd'T'HH:mm:ss'Z'";
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = "dd/MM/yyyy";
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            int i5 = FlutterError + 51;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            timeZone = TimeZone.getDefault();
            int i7 = ColorUtilsCompanion + 33;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        TimeZone timeZone3 = timeZone;
        if ((i & 16) != 0) {
            int i9 = ColorUtilsCompanion + 23;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            timeZone2 = TimeZone.getDefault();
        }
        return ColorUtils(str, locale2, str4, str5, timeZone3, timeZone2);
    }

    private static String ColorUtils(String str, Locale locale, String str2, String str3, TimeZone timeZone, TimeZone timeZone2) {
        String string = "";
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(timeZone, "");
        Intrinsics.checkNotNullParameter(timeZone2, "");
        try {
            Date dateFlutterError = FlutterError(str, locale, str2, timeZone);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str3, locale);
            simpleDateFormat.setTimeZone(timeZone2);
            string = simpleDateFormat.format(dateFlutterError).toString();
            int i2 = FlutterError + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
        }
        return string;
    }

    public static /* synthetic */ String ColorUtilsCompanion(Date date, Locale locale, String str, TimeZone timeZone, int i) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            locale = Locale.getDefault();
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 9;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = "dd/MM/yyyy";
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtilsCompanion + 7;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                TimeZone.getDefault();
                throw null;
            }
            timeZone = TimeZone.getDefault();
        }
        String strColorUtilsCompanion = ColorUtilsCompanion(date, locale, str, timeZone);
        int i9 = ColorUtilsCompanion + 51;
        FlutterError = i9 % 128;
        if (i9 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }

    private static String ColorUtilsCompanion(Date date, Locale locale, String str, TimeZone timeZone) {
        String string = "";
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(timeZone, "");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
            simpleDateFormat.setTimeZone(timeZone);
            string = simpleDateFormat.format(date).toString();
        } catch (Exception unused) {
        }
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }
}
