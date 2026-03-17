package br.com.xpinc.mobile.commons.extensions;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0011\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/Date;", "", "p0", "IsEnabledMessage", "(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "Ljava/text/SimpleDateFormat;", "ColorUtils", "Ljava/text/SimpleDateFormat;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CalendarExtKt {
    private static final SimpleDateFormat ColorUtils;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        simpleDateFormat.setLenient(false);
        ColorUtils = simpleDateFormat;
        int i = ColorUtilsCompanion + 45;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static final String IsEnabledMessage(Date date, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(str, "");
        String str2 = new SimpleDateFormat(str, Locale.getDefault()).format(Long.valueOf(date.getTime()));
        Intrinsics.checkNotNull(str2);
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return str2;
    }
}
