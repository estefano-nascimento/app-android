package com.adobe.marketing.mobile.util;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\rJ'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001d"}, d2 = {"Lcom/adobe/marketing/mobile/util/TimeUtils;", "", "<init>", "()V", "Ljava/util/Date;", "date", "", "pattern", "Ljava/util/TimeZone;", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "getFormattedDate", "(Ljava/util/Date;Ljava/lang/String;Ljava/util/TimeZone;)Ljava/lang/String;", "getISO8601Date", "(Ljava/util/Date;)Ljava/lang/String;", "getISO8601DateNoColon", "getISO8601FullDate", "getISO8601UTCDateWithMilliseconds", "", "epoch", "Ljava/util/Locale;", "locale", "getRFC2822Date", "(JLjava/util/TimeZone;Ljava/util/Locale;)Ljava/lang/String;", "getUnixTimeInSeconds", "()J", "rfc2822Date", "parseRFC2822Date", "(Ljava/lang/String;Ljava/util/TimeZone;Ljava/util/Locale;)Ljava/util/Date;", "ISO8601_FULL_DATE", "Ljava/lang/String;", "ISO8601_TIMEZONE_ISO8601_2X_PRECISION_SECOND", "ISO8601_TIMEZONE_ISO8601_3X_PRECISION_SECOND", "ISO8601_TIMEZONE_ISO8601_UTCZ_PRECISION_MILLISECOND", "MILLISECONDS_PER_SECOND", "J", "RFC2822_DATE_PATTERN"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TimeUtils {
    public static final int $stable = 0;
    public static final TimeUtils INSTANCE = new TimeUtils();
    private static final String ISO8601_FULL_DATE = "yyyy-MM-dd";
    private static final String ISO8601_TIMEZONE_ISO8601_2X_PRECISION_SECOND = "yyyy-MM-dd'T'HH:mm:ssXX";
    private static final String ISO8601_TIMEZONE_ISO8601_3X_PRECISION_SECOND = "yyyy-MM-dd'T'HH:mm:ssXXX";
    private static final String ISO8601_TIMEZONE_ISO8601_UTCZ_PRECISION_MILLISECOND = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
    private static final long MILLISECONDS_PER_SECOND = 1000;
    private static final String RFC2822_DATE_PATTERN = "EEE, dd MMM yyyy HH:mm:ss z";

    private TimeUtils() {
    }

    @JvmStatic
    public static final long getUnixTimeInSeconds() {
        return System.currentTimeMillis() / 1000;
    }

    public static /* synthetic */ String getISO8601Date$default(Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return getISO8601Date(date);
    }

    @JvmStatic
    public static final String getISO8601Date(Date date) {
        Intrinsics.checkNotNullParameter(date, "");
        String formattedDate$default = getFormattedDate$default(INSTANCE, date, ISO8601_TIMEZONE_ISO8601_3X_PRECISION_SECOND, null, 4, null);
        return formattedDate$default == null ? "" : formattedDate$default;
    }

    public static /* synthetic */ String getISO8601DateNoColon$default(Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return getISO8601DateNoColon(date);
    }

    @JvmStatic
    public static final String getISO8601DateNoColon(Date date) {
        Intrinsics.checkNotNullParameter(date, "");
        String formattedDate$default = getFormattedDate$default(INSTANCE, date, ISO8601_TIMEZONE_ISO8601_2X_PRECISION_SECOND, null, 4, null);
        return formattedDate$default == null ? "" : formattedDate$default;
    }

    public static /* synthetic */ String getISO8601UTCDateWithMilliseconds$default(Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return getISO8601UTCDateWithMilliseconds(date);
    }

    @JvmStatic
    public static final String getISO8601UTCDateWithMilliseconds(Date date) {
        Intrinsics.checkNotNullParameter(date, "");
        String formattedDate = INSTANCE.getFormattedDate(date, ISO8601_TIMEZONE_ISO8601_UTCZ_PRECISION_MILLISECOND, TimeZone.getTimeZone("GMT"));
        return formattedDate == null ? "" : formattedDate;
    }

    public static /* synthetic */ String getISO8601FullDate$default(Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return getISO8601FullDate(date);
    }

    @JvmStatic
    public static final String getISO8601FullDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "");
        String formattedDate$default = getFormattedDate$default(INSTANCE, date, ISO8601_FULL_DATE, null, 4, null);
        return formattedDate$default == null ? "" : formattedDate$default;
    }

    @JvmStatic
    public static final Date parseRFC2822Date(String rfc2822Date, TimeZone timeZone, Locale locale) {
        Intrinsics.checkNotNullParameter(timeZone, "");
        Intrinsics.checkNotNullParameter(locale, "");
        if (rfc2822Date == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RFC2822_DATE_PATTERN, locale);
        simpleDateFormat.setTimeZone(timeZone);
        try {
            Date date = simpleDateFormat.parse(rfc2822Date);
            return date == null ? new Date() : date;
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    public static final String getRFC2822Date(long epoch, TimeZone timeZone, Locale locale) {
        Intrinsics.checkNotNullParameter(timeZone, "");
        Intrinsics.checkNotNullParameter(locale, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RFC2822_DATE_PATTERN, locale);
        simpleDateFormat.setTimeZone(timeZone);
        String str = simpleDateFormat.format(Long.valueOf(epoch));
        Intrinsics.checkNotNullExpressionValue(str, "");
        return str;
    }

    static /* synthetic */ String getFormattedDate$default(TimeUtils timeUtils, Date date, String str, TimeZone timeZone, int i, Object obj) {
        if ((i & 4) != 0) {
            timeZone = null;
        }
        return timeUtils.getFormattedDate(date, str, timeZone);
    }

    private final String getFormattedDate(Date date, String pattern, TimeZone timeZone) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, new Locale(Locale.US.getLanguage(), Locale.US.getCountry(), "POSIX"));
        if (timeZone != null) {
            simpleDateFormat.setTimeZone(timeZone);
        }
        return simpleDateFormat.format(date);
    }

    @JvmStatic
    public static final String getISO8601UTCDateWithMilliseconds() {
        return getISO8601UTCDateWithMilliseconds$default(null, 1, null);
    }

    @JvmStatic
    public static final String getISO8601FullDate() {
        return getISO8601FullDate$default(null, 1, null);
    }

    @JvmStatic
    public static final String getISO8601DateNoColon() {
        return getISO8601DateNoColon$default(null, 1, null);
    }

    @JvmStatic
    public static final String getISO8601Date() {
        return getISO8601Date$default(null, 1, null);
    }
}
