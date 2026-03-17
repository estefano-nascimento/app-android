package br.com.xpinc.stock.commonsui.calendar.component.data;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/data/CalendarViewRepositoryImp;", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/CalendarViewRepository;", "<init>", "()V", "", "p0", "p1", "p2", "p3", "", "Ljava/util/Date;", "ColorUtils", "(IIII)Ljava/util/List;", "IsEnabledMessageCompanion", "(Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarViewRepositoryImp implements CalendarViewRepository {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Override // br.com.xpinc.stock.commonsui.calendar.component.data.CalendarViewRepository
    public final List<Date> ColorUtils(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.add(p3, p2);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(5, 1);
        calendar2.add(p1, p0);
        while (calendar.getTime().compareTo(calendar2.getTime()) > 0) {
            int i2 = ColorUtils + 9;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Date time = calendar2.getTime();
                Intrinsics.checkNotNullExpressionValue(time, "");
                arrayList.add(time);
                calendar2.add(3, 0);
            } else {
                Date time2 = calendar2.getTime();
                Intrinsics.checkNotNullExpressionValue(time2, "");
                arrayList.add(time2);
                calendar2.add(5, 1);
            }
        }
        int i3 = FlutterError + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.data.CalendarViewRepository
    public final List<Date> IsEnabledMessageCompanion(Date p0, Date p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.setTime(p0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(p1);
        calendar2.set(5, 1);
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 3;
        }
        while (calendar.getTime().compareTo(calendar2.getTime()) > 0) {
            int i4 = ColorUtils + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            Date time = calendar2.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "");
            arrayList.add(time);
            calendar2.add(5, 1);
        }
        return arrayList;
    }
}
