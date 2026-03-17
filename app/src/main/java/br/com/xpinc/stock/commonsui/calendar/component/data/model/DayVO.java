package br.com.xpinc.stock.commonsui.calendar.component.data.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\"\u0010\u0006\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "", "", "text", "", "disclaimer", "enabled", "", "time", "<init>", "(Ljava/lang/String;ZZJ)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "()J", "copy", "(Ljava/lang/String;ZZJ)Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "Z", "getDisclaimer", "getEnabled", "setEnabled", "(Z)V", "J", "getTime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DayVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean disclaimer;
    private boolean enabled;
    private final String text;
    private final long time;

    public DayVO(String str, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
        this.disclaimer = z;
        this.enabled = z2;
        this.time = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DayVO(String str, boolean z, boolean z2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2;
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = 2 % 2;
            j2 = i2 % 2 != 0 ? 1L : 0L;
        } else {
            j2 = j;
        }
        this(str, z, z2, j2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        boolean z = this.disclaimer;
        boolean z2 = this.enabled;
        long j = this.time;
        StringBuilder sb = new StringBuilder("DayVO(text=");
        sb.append(str);
        sb.append(", disclaimer=");
        sb.append(z);
        sb.append(", enabled=");
        sb.append(z2);
        sb.append(", time=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.enabled = z;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.text.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.disclaimer)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.enabled)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.time);
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final long getTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.time;
        }
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        throw null;
    }

    public final boolean getEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.enabled;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getDisclaimer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.disclaimer;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayVO)) {
            return false;
        }
        DayVO dayVO = (DayVO) other;
        if (!Intrinsics.areEqual(this.text, dayVO.text)) {
            return false;
        }
        if (this.disclaimer != dayVO.disclaimer) {
            int i4 = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.enabled != dayVO.enabled) {
            return false;
        }
        if (this.time != dayVO.time) {
            int i6 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return true;
    }

    public final DayVO copy(String text, boolean disclaimer, boolean enabled, long time) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        DayVO dayVO = new DayVO(text, disclaimer, enabled, time);
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return dayVO;
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.time;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.enabled;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component2() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            z = this.disclaimer;
            int i4 = 11 / 0;
        } else {
            z = this.disclaimer;
        }
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DayVO copy$default(DayVO dayVO, String str, boolean z, boolean z2, long j, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            int i5 = i3 + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = dayVO.text;
        }
        String str2 = str;
        if ((i & 2) != 0) {
            z = dayVO.disclaimer;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = dayVO.enabled;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                long j2 = dayVO.time;
                throw null;
            }
            j = dayVO.time;
        }
        return dayVO.copy(str2, z3, z4, j);
    }
}
