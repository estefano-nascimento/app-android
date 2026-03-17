package br.com.xpinc.stock.commonsui.calendar.view.data;

import java.util.Calendar;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/data/CalendarRepositoryImp;", "Lbr/com/xpinc/stock/commonsui/calendar/view/data/CalendarRepository;", "<init>", "()V", "", "p0", "p1", "p2", "p3", "", "p4", "Lkotlin/Pair;", "Ljava/util/Date;", "IsEnabledMessageCompanion", "(IIZ)Lkotlin/Pair;", "p5", "(IIIIZZ)Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarRepositoryImp implements CalendarRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public CalendarRepositoryImp() {
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepository
    public final Pair<Date, Date> IsEnabledMessageCompanion(int i, int i2, boolean z) {
        int i3 = 2 % 2;
        int i4 = FlutterError + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        Calendar calendar = Calendar.getInstance();
        calendar.add(i2, i);
        calendar.set(2, calendar.getActualMaximum(2));
        calendar.set(5, calendar.getActualMaximum(5));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(i2, i);
        if (!z) {
            int i6 = IsEnabledMessageCompanion + 59;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                calendar2.set(2, calendar2.getActualMinimum(2));
                calendar2.set(4, calendar2.getActualMinimum(3));
            } else {
                calendar2.set(2, calendar2.getActualMinimum(2));
                calendar2.set(5, calendar2.getActualMinimum(5));
            }
        }
        return new Pair<>(calendar2.getTime(), calendar.getTime());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d A[PHI: r7 r10
      0x004d: PHI (r7v5 java.util.Calendar) = (r7v4 java.util.Calendar), (r7v12 java.util.Calendar) binds: [B:8:0x004a, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r10v6 java.util.Calendar) = (r10v5 java.util.Calendar), (r10v8 java.util.Calendar) binds: [B:8:0x004a, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Pair<java.util.Date, java.util.Date> IsEnabledMessageCompanion(int r5, int r6, int r7, int r8, boolean r9, boolean r10) {
        /*
            r4 = this;
            r8 = 2
            int r10 = r8 % r8
            int r10 = br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepositoryImp.IsEnabledMessageCompanion
            int r10 = r10 + 107
            int r0 = r10 % 128
            br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepositoryImp.FlutterError = r0
            int r10 = r10 % r8
            r0 = 4
            r1 = 1
            r2 = 5
            if (r10 != 0) goto L2f
            java.util.Calendar r10 = java.util.Calendar.getInstance()
            r3 = 3
            r10.add(r3, r7)
            int r7 = r10.get(r2)
            int r7 = r7 << r1
            r10.set(r0, r7)
            int r7 = r10.getActualMaximum(r8)
            r10.set(r2, r7)
            java.util.Calendar r7 = java.util.Calendar.getInstance()
            if (r9 == 0) goto L60
            goto L4d
        L2f:
            java.util.Calendar r10 = java.util.Calendar.getInstance()
            r10.add(r8, r7)
            int r7 = r10.get(r8)
            int r7 = r7 - r1
            r10.set(r8, r7)
            int r7 = r10.getActualMaximum(r2)
            r10.set(r2, r7)
            java.util.Calendar r7 = java.util.Calendar.getInstance()
            r9 = r9 ^ r1
            if (r9 == 0) goto L4d
            goto L60
        L4d:
            int r9 = br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepositoryImp.FlutterError
            int r9 = r9 + 73
            int r3 = r9 % 128
            br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepositoryImp.IsEnabledMessageCompanion = r3
            int r9 = r9 % r8
            if (r9 == 0) goto L5d
            r9 = 0
            r7.set(r0, r9)
            goto L60
        L5d:
            r7.set(r2, r1)
        L60:
            r7.add(r6, r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.util.Date r6 = r7.getTime()
            java.util.Date r7 = r10.getTime()
            r5.<init>(r6, r7)
            int r6 = br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepositoryImp.IsEnabledMessageCompanion
            int r6 = r6 + 87
            int r7 = r6 % 128
            br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepositoryImp.FlutterError = r7
            int r6 = r6 % r8
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepositoryImp.IsEnabledMessageCompanion(int, int, int, int, boolean, boolean):kotlin.Pair");
    }
}
