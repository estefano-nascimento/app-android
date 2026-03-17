package br.com.xpinc.stock.exchange.domain.extension;

import com.google.firebase.dynamiclinks.DynamicLink;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/util/Date;", "IsEnabledMessage", "(Ljava/util/Date;)Ljava/util/Date;", "", "ColorUtils", "(Ljava/util/Date;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DateExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final Date IsEnabledMessage(Date date) {
        Date time;
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.setLenient(false);
            calendar.setTime(date);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            time = calendar.getTime();
        } catch (Exception unused) {
            time = null;
        }
        int i4 = FlutterError + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return time;
        }
        throw null;
    }

    public static final String ColorUtils(Date date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        String str = new SimpleDateFormat("dd MMM yyyy - HH:mm", new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR")).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
