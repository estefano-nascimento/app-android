package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Calendar;", "", "Ljava/util/Date;", "minDate", "selectedDate", "maxDate", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;)V", "component1", "()Ljava/util/Date;", "component2", "component3", "copy", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Calendar;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/Date;", "getMinDate", "getSelectedDate", "getMaxDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Calendar {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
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
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 1;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = i2 + 101;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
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
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.minDate.hashCode();
        int iHashCode3 = this.selectedDate.hashCode();
        Date date = this.maxDate;
        if (date == null) {
            int i4 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = date.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final Date getSelectedDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.selectedDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date getMinDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Date date = this.minDate;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return date;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date getMaxDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Date date = this.maxDate;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return date;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Calendar)) {
            int i5 = i3 + 61;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        Calendar calendar = (Calendar) other;
        if (Intrinsics.areEqual(this.minDate, calendar.minDate)) {
            return Intrinsics.areEqual(this.selectedDate, calendar.selectedDate) && Intrinsics.areEqual(this.maxDate, calendar.maxDate);
        }
        int i7 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final Calendar copy(Date minDate, Date selectedDate, Date maxDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(minDate, "");
        Intrinsics.checkNotNullParameter(selectedDate, "");
        Calendar calendar = new Calendar(minDate, selectedDate, maxDate);
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return calendar;
    }

    public final Date component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.maxDate;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return date;
    }

    public final Date component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Date date = this.selectedDate;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return date;
    }

    public final Date component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.minDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Calendar copy$default(Calendar calendar, Date date, Date date2, Date date3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 91;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            date = calendar.minDate;
        }
        if ((i & 2) != 0) {
            date2 = calendar.selectedDate;
            int i5 = i4 + 113;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            date3 = calendar.maxDate;
        }
        return calendar.copy(date, date2, date3);
    }
}
