package br.com.xpinc.financecomponenents.patterns;

import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import java.util.Calendar;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/DateHelper;", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "<init>", "()V", "Ljava/util/Date;", "ColorUtilsCompanion", "()Ljava/util/Date;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/Date;)Z", "", "p1", "IsEnabledMessage", "(Ljava/util/Date;)Ljava/util/Date;", "ColorUtils", "(Ljava/util/Date;I)Ljava/util/Date;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DateHelper implements IDateHelper {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public DateHelper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IDateHelper
    public final Date ColorUtilsCompanion() {
        int i = 2 % 2;
        Date date = new Date();
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return date;
        }
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IDateHelper
    public final boolean IsEnabledMessageCompanion(Date p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean zIsEnabledMessage = FinanceDateExtKt.IsEnabledMessage(p0);
        int i4 = FlutterError + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IDateHelper
    public final Date IsEnabledMessage(Date date) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Date dateColorUtils = ColorUtils(date, 1);
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return dateColorUtils;
        }
        throw null;
    }

    private static Date ColorUtils(Date p0, int p1) {
        Calendar calendar;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            calendar = Calendar.getInstance();
            calendar.setTime(p0);
            calendar.add(5, 1);
        } else {
            calendar = Calendar.getInstance();
            calendar.setTime(p0);
            calendar.add(5, 1);
        }
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "");
        return time;
    }
}
