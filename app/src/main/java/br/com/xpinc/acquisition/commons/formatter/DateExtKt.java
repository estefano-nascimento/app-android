package br.com.xpinc.acquisition.commons.formatter;

import com.google.firebase.dynamiclinks.DynamicLink;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004"}, d2 = {"", "p0", "", "IsEnabledMessage", "(J)Ljava/lang/String;", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DateExtKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final String IsEnabledMessage(long j) {
        int i = 2 % 2;
        try {
            String str = new SimpleDateFormat("dd/MM/yyyy", new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR")).format(Long.valueOf(j));
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        String str2 = "";
        Intrinsics.checkNotNullParameter(str, "");
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ss", Locale.ENGLISH).parse(str);
            if (date != null) {
                String str3 = new SimpleDateFormat("dd/MM/yyyy", new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR")).format(date);
                if (str3 == null) {
                    int i2 = FlutterError + 53;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                } else {
                    str2 = str3;
                }
            }
        } catch (Exception unused) {
        }
        int i4 = FlutterError + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str2;
        }
        throw null;
    }

    public static final String ColorUtilsCompanion(long j) {
        String str;
        int i = 2 % 2;
        try {
            str = new SimpleDateFormat("yyyy-MM-dd", new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR")).format(new Date(j));
        } catch (Exception unused) {
            str = "";
        }
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
