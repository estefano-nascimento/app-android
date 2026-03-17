package br.com.xpinc.stock.commonsui.calendar.view.presentation;

import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/QuickChoicesVO;", "", "", "text", "Ljava/util/Date;", "startDate", "endDate", "", "selected", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Date;", "component3", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Z)Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/QuickChoicesVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "Ljava/util/Date;", "getStartDate", "getEndDate", "Z", "getSelected", "setSelected", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuickChoicesVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Date endDate;
    private boolean selected;
    private final Date startDate;
    private final String text;

    public QuickChoicesVO(String str, Date date, Date date2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(date2, "");
        this.text = str;
        this.startDate = date;
        this.endDate = date2;
        this.selected = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuickChoicesVO(String str, Date date, Date date2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessageCompanion + 89;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 47;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 % 4;
            } else {
                int i7 = 2 % 2;
            }
            z = false;
        }
        this(str, date, date2, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        Date date = this.startDate;
        Date date2 = this.endDate;
        boolean z = this.selected;
        StringBuilder sb = new StringBuilder("QuickChoicesVO(text=");
        sb.append(str);
        sb.append(", startDate=");
        sb.append(date);
        sb.append(", endDate=");
        sb.append(date2);
        sb.append(", selected=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.selected = z;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.text.hashCode();
        return i3 == 0 ? (((((iHashCode % 54) * this.startDate.hashCode()) + 31) + this.endDate.hashCode()) / 25) / UByte$$ExternalSyntheticBackport0.m(this.selected) : (((((iHashCode * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.selected);
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.text;
        int i4 = i3 + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Date getStartDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.startDate;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return date;
        }
        throw null;
    }

    public final boolean getSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.selected;
        int i4 = i3 + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final Date getEndDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Date date = this.endDate;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return date;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickChoicesVO)) {
            return false;
        }
        QuickChoicesVO quickChoicesVO = (QuickChoicesVO) other;
        if (!Intrinsics.areEqual(this.text, quickChoicesVO.text)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.startDate, quickChoicesVO.startDate)) {
            int i4 = ColorUtils + 97;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!(!Intrinsics.areEqual(this.endDate, quickChoicesVO.endDate))) {
            return this.selected == quickChoicesVO.selected;
        }
        int i5 = IsEnabledMessageCompanion + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final QuickChoicesVO copy(String text, Date startDate, Date endDate, boolean selected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(startDate, "");
        Intrinsics.checkNotNullParameter(endDate, "");
        QuickChoicesVO quickChoicesVO = new QuickChoicesVO(text, startDate, endDate, selected);
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quickChoicesVO;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.selected;
        int i4 = i2 + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final Date component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Date date = this.endDate;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return date;
    }

    public final Date component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.startDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.text;
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        return str;
    }

    public static /* synthetic */ QuickChoicesVO copy$default(QuickChoicesVO quickChoicesVO, String str, Date date, Date date2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = quickChoicesVO.text;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 35;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                date = quickChoicesVO.startDate;
                int i4 = 27 / 0;
            } else {
                date = quickChoicesVO.startDate;
            }
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 97;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            date2 = quickChoicesVO.endDate;
            int i8 = i6 + 37;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 8) != 0) {
            z = quickChoicesVO.selected;
        }
        return quickChoicesVO.copy(str, date, date2, z);
    }
}
