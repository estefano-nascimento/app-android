package br.com.xpinc.stock.commons.extensions;

import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/util/Date;", "ColorUtils", "(Ljava/util/Date;)Ljava/util/Date;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DateExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static final Date ColorUtils(Date date) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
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
            Date time = calendar.getTime();
            int i4 = ColorUtilsCompanion + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return time;
        } catch (Exception unused) {
            return null;
        }
    }
}
