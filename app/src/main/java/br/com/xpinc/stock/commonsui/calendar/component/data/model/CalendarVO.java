package br.com.xpinc.stock.commonsui.calendar.component.data.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015Jl\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0013R2\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010(R2\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010("}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "", "", "month", "year", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "days", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ColorUtilsCompanion;", "daysSelected", "rangeSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Ljava/util/ArrayList;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/ArrayList;Ljava/util/ArrayList;)Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMonth", "getYear", "Ljava/util/List;", "getDays", "Ljava/util/ArrayList;", "getDaysSelected", "setDaysSelected", "(Ljava/util/ArrayList;)V", "getRangeSelected", "setRangeSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CalendarVO {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final List<DayVO> days;
    private ArrayList<Integer> daysSelected;
    private final String month;
    private ArrayList<Integer> rangeSelected;
    private final String year;

    public CalendarVO(String str, String str2, List<DayVO> list, ArrayList<Integer> arrayList, ArrayList<Integer> arrayList2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(arrayList2, "");
        this.month = str;
        this.year = str2;
        this.days = list;
        this.daysSelected = arrayList;
        this.rangeSelected = arrayList2;
    }

    public /* synthetic */ CalendarVO(String str, String str2, List list, ArrayList arrayList, ArrayList arrayList2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str = null;
        }
        String str3 = (i & 2) == 0 ? str2 : null;
        if ((i & 4) != 0) {
            int i3 = FlutterError + 53;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            list = CollectionsKt.emptyList();
            int i5 = 2 % 2;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            arrayList = new ArrayList();
            int i6 = ColorUtilsCompanion + 27;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        }
        this(str, str3, list2, arrayList, (i & 16) != 0 ? new ArrayList() : arrayList2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.month;
        String str2 = this.year;
        List<DayVO> list = this.days;
        ArrayList<Integer> arrayList = this.daysSelected;
        ArrayList<Integer> arrayList2 = this.rangeSelected;
        StringBuilder sb = new StringBuilder("CalendarVO(month=");
        sb.append(str);
        sb.append(", year=");
        sb.append(str2);
        sb.append(", days=");
        sb.append(list);
        sb.append(", daysSelected=");
        sb.append(arrayList);
        sb.append(", rangeSelected=");
        sb.append(arrayList2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 91 / 0;
        }
        return string;
    }

    public final void setRangeSelected(ArrayList<Integer> arrayList) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(arrayList, "");
        this.rangeSelected = arrayList;
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
        int i5 = ColorUtilsCompanion + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
    }

    public final void setDaysSelected(ArrayList<Integer> arrayList) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(arrayList, "");
        this.daysSelected = arrayList;
        int i4 = ColorUtilsCompanion + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.month;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 55;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.year;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
            int i4 = FlutterError + 35;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return (((((((iHashCode * 31) + iHashCode2) * 31) + this.days.hashCode()) * 31) + this.daysSelected.hashCode()) * 31) + this.rangeSelected.hashCode();
    }

    public final String getYear() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.year;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final ArrayList<Integer> getRangeSelected() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rangeSelected;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMonth() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.month;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final ArrayList<Integer> getDaysSelected() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        ArrayList<Integer> arrayList = this.daysSelected;
        int i4 = i2 + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    public final List<DayVO> getDays() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.days;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 19;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 0;
            }
            return true;
        }
        if (!(other instanceof CalendarVO)) {
            return false;
        }
        CalendarVO calendarVO = (CalendarVO) other;
        if (!Intrinsics.areEqual(this.month, calendarVO.month)) {
            int i6 = FlutterError + 49;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.year, calendarVO.year)) {
            int i8 = FlutterError + 47;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.days, calendarVO.days)) {
            return false;
        }
        if (Intrinsics.areEqual(this.daysSelected, calendarVO.daysSelected)) {
            return Intrinsics.areEqual(this.rangeSelected, calendarVO.rangeSelected);
        }
        int i10 = ColorUtilsCompanion + 89;
        FlutterError = i10 % 128;
        return i10 % 2 == 0;
    }

    public final CalendarVO copy(String month, String year, List<DayVO> days, ArrayList<Integer> daysSelected, ArrayList<Integer> rangeSelected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(days, "");
        Intrinsics.checkNotNullParameter(daysSelected, "");
        Intrinsics.checkNotNullParameter(rangeSelected, "");
        CalendarVO calendarVO = new CalendarVO(month, year, days, daysSelected, rangeSelected);
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return calendarVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ArrayList<Integer> component5() {
        ArrayList<Integer> arrayList;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            arrayList = this.rangeSelected;
            int i4 = 58 / 0;
        } else {
            arrayList = this.rangeSelected;
        }
        int i5 = i3 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return arrayList;
    }

    public final ArrayList<Integer> component4() {
        ArrayList<Integer> arrayList;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            arrayList = this.daysSelected;
            int i4 = 58 / 0;
        } else {
            arrayList = this.daysSelected;
        }
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return arrayList;
    }

    public final List<DayVO> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<DayVO> list = this.days;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.year;
        int i5 = i2 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.month;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalendarVO copy$default(CalendarVO calendarVO, String str, String str2, List list, ArrayList arrayList, ArrayList arrayList2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 95;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 17;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = calendarVO.month;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            str2 = calendarVO.year;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            int i8 = FlutterError + 9;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                List<DayVO> list2 = calendarVO.days;
                throw null;
            }
            list = calendarVO.days;
        }
        List list3 = list;
        if ((i & 8) != 0) {
            arrayList = calendarVO.daysSelected;
        }
        ArrayList arrayList3 = arrayList;
        if ((i & 16) != 0) {
            arrayList2 = calendarVO.rangeSelected;
            int i9 = ColorUtilsCompanion + 87;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        return calendarVO.copy(str3, str4, list3, arrayList3, arrayList2);
    }

    public CalendarVO() {
        this(null, null, null, null, null, 31, null);
    }
}
