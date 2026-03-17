package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/Calendar;", "", "Ljava/util/Date;", "minDate", "selectedDate", "maxDate", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;)V", "component1", "()Ljava/util/Date;", "component2", "component3", "copy", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/Calendar;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/Date;", "getMinDate", "getSelectedDate", "getMaxDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Calendar {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Date maxDate;
    private final Date minDate;
    private final Date selectedDate;

    public Calendar(Date date, Date date2, Date date3) {
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(date2, "");
        this.minDate = date;
        this.selectedDate = date2;
        this.maxDate = date3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Calendar(Date date, Date date2, Date date3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 105;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                int i4 = 19 / 0;
            }
            int i5 = i3 + 79;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            date3 = null;
        }
        this(date, date2, date3);
    }

    public final String toString() {
        int i = 2 % 2;
        Date date = this.minDate;
        Date date2 = this.selectedDate;
        Date date3 = this.maxDate;
        StringBuilder sb = new StringBuilder("Calendar(minDate=");
        sb.append(date);
        sb.append(", selectedDate=");
        sb.append(date2);
        sb.append(", maxDate=");
        sb.append(date3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[PHI: r1 r3 r4
      0x0040: PHI (r1v12 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r3v5 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r4v4 java.util.Date) = (r4v0 java.util.Date), (r4v5 java.util.Date) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[PHI: r1 r3
      0x0033: PHI (r1v6 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r3v2 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar.FlutterError
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L23
            java.util.Date r1 = r6.minDate
            int r1 = r1.hashCode()
            java.util.Date r3 = r6.selectedDate
            int r3 = r3.hashCode()
            java.util.Date r4 = r6.maxDate
            r5 = 89
            int r5 = r5 / r2
            if (r4 != 0) goto L40
            goto L33
        L23:
            java.util.Date r1 = r6.minDate
            int r1 = r1.hashCode()
            java.util.Date r3 = r6.selectedDate
            int r3 = r3.hashCode()
            java.util.Date r4 = r6.maxDate
            if (r4 != 0) goto L40
        L33:
            int r4 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar.FlutterError
            int r4 = r4 + 97
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L44
            r2 = 1
            goto L44
        L40:
            int r2 = r4.hashCode()
        L44:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r2 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar.IsEnabledMessageCompanion
            int r2 = r2 + 19
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar.FlutterError = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar.hashCode():int");
    }

    public final Date getSelectedDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Date date = this.selectedDate;
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return date;
    }

    public final Date getMinDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Date date = this.minDate;
        int i5 = i3 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return date;
    }

    public final Date getMaxDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.maxDate;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return date;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Calendar)) {
            return false;
        }
        Calendar calendar = (Calendar) other;
        if (!Intrinsics.areEqual(this.minDate, calendar.minDate) || !Intrinsics.areEqual(this.selectedDate, calendar.selectedDate)) {
            return false;
        }
        if (Intrinsics.areEqual(this.maxDate, calendar.maxDate)) {
            int i2 = FlutterError + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = FlutterError + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final Calendar copy(Date minDate, Date selectedDate, Date maxDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(minDate, "");
        Intrinsics.checkNotNullParameter(selectedDate, "");
        Calendar calendar = new Calendar(minDate, selectedDate, maxDate);
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return calendar;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxDate;
        }
        throw null;
    }

    public final Date component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Date date = this.selectedDate;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return date;
    }

    public final Date component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Date date = this.minDate;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return date;
    }

    public static /* synthetic */ Calendar copy$default(Calendar calendar, Date date, Date date2, Date date3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            date = calendar.minDate;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 31;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                date2 = calendar.selectedDate;
                int i6 = 52 / 0;
            } else {
                date2 = calendar.selectedDate;
            }
        }
        if ((i & 4) != 0) {
            date3 = calendar.maxDate;
            int i7 = FlutterError + 37;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return calendar.copy(date, date2, date3);
    }
}
