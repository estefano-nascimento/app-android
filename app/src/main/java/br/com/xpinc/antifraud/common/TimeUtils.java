package br.com.xpinc.antifraud.common;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\nJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/common/TimeUtils;", "", "<init>", "()V", "Ljava/util/Calendar;", "IsEnabledMessageCompanion", "()Ljava/util/Calendar;", "p0", "p1", "", "(Ljava/util/Calendar;Ljava/util/Calendar;)Z", "", "(J)Ljava/util/Calendar;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TimeUtils {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    public static Calendar IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "");
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return calendar;
    }

    public static boolean IsEnabledMessageCompanion(Calendar p0, Calendar p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        boolean zEquals = simpleDateFormat.format(p0.getTime()).equals(simpleDateFormat.format(p1.getTime()));
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return zEquals;
        }
        throw null;
    }

    public static Calendar IsEnabledMessageCompanion(long p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(p0);
            Intrinsics.checkNotNullExpressionValue(calendar, "");
            int i3 = FlutterError + 25;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return calendar;
            }
            obj.hashCode();
            throw null;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(p0);
        Intrinsics.checkNotNullExpressionValue(calendar2, "");
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/common/TimeUtils$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 43;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
