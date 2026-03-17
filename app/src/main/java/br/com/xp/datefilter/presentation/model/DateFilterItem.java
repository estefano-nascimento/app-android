package br.com.xp.datefilter.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0010J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0010J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010&R\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010&R\"\u0010\u0006\u001a\u00020\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010,R\"\u0010\u0007\u001a\u00020\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010,R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b\t\u0010\u0013"}, d2 = {"Lbr/com/xp/datefilter/presentation/model/DateFilterItem;", "Landroid/os/Parcelable;", "", "startDate", "endDate", "", "orderBy", "dateInt", "", "isPeriodicOption", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;IIZ)Lbr/com/xp/datefilter/presentation/model/DateFilterItem;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getStartDate", "setStartDate", "(Ljava/lang/String;)V", "getEndDate", "setEndDate", "I", "getOrderBy", "setOrderBy", "(I)V", "getDateInt", "setDateInt", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DateFilterItem implements Parcelable {
    public static final Parcelable.Creator<DateFilterItem> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private int dateInt;
    private String endDate;
    private final boolean isPeriodicOption;
    private int orderBy;
    private String startDate;

    public DateFilterItem(String str, String str2, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.startDate = str;
        this.endDate = str2;
        this.orderBy = i;
        this.dateInt = i2;
        this.isPeriodicOption = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DateFilterItem(String str, String str2, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 16) != 0) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 107;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 69;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            z = false;
        }
        this(str, str2, i, i2, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.startDate);
        dest.writeString(this.endDate);
        dest.writeInt(this.orderBy);
        dest.writeInt(this.dateInt);
        dest.writeInt(this.isPeriodicOption ? 1 : 0);
        int i4 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.startDate;
        String str2 = this.endDate;
        int i2 = this.orderBy;
        int i3 = this.dateInt;
        boolean z = this.isPeriodicOption;
        StringBuilder sb = new StringBuilder("DateFilterItem(startDate=");
        sb.append(str);
        sb.append(", endDate=");
        sb.append(str2);
        sb.append(", orderBy=");
        sb.append(i2);
        sb.append(", dateInt=");
        sb.append(i3);
        sb.append(", isPeriodicOption=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final void setStartDate(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.startDate = str;
        int i4 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOrderBy(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.orderBy = i;
        if (i4 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setEndDate(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.endDate = str;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDateInt(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 67;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        this.dateInt = i;
        if (i5 != 0) {
            int i6 = 6 / 0;
        }
        int i7 = i4 + 99;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isPeriodicOption() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isPeriodicOption;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.orderBy) * 31) + this.dateInt) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.isPeriodicOption);
        int i4 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getStartDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.startDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getOrderBy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.orderBy;
        }
        throw null;
    }

    public final String getEndDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.endDate;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getDateInt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.dateInt;
        int i6 = i2 + 21;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateFilterItem)) {
            int i2 = IsEnabledMessageCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        DateFilterItem dateFilterItem = (DateFilterItem) other;
        if (!Intrinsics.areEqual(this.startDate, dateFilterItem.startDate)) {
            int i4 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.endDate, dateFilterItem.endDate)) {
            int i6 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 != 0;
        }
        if (this.orderBy == dateFilterItem.orderBy) {
            return this.dateInt == dateFilterItem.dateInt && this.isPeriodicOption == dateFilterItem.isPeriodicOption;
        }
        int i7 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final DateFilterItem copy(String startDate, String endDate, int orderBy, int dateInt, boolean isPeriodicOption) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(startDate, "");
        Intrinsics.checkNotNullParameter(endDate, "");
        DateFilterItem dateFilterItem = new DateFilterItem(startDate, endDate, orderBy, dateInt, isPeriodicOption);
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 64 / 0;
        }
        return dateFilterItem;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isPeriodicOption;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DateFilterItem> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DateFilterItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 13;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            DateFilterItem[] dateFilterItemArrColorUtils = ColorUtils(i);
            int i5 = FlutterError + 39;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return dateFilterItemArrColorUtils;
        }

        private static DateFilterItem[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 105;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            DateFilterItem[] dateFilterItemArr = new DateFilterItem[i];
            int i6 = i3 + 51;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return dateFilterItemArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DateFilterItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            DateFilterItem dateFilterItemIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = IsEnabledMessageCompanion + 53;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return dateFilterItemIsEnabledMessage;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xp.datefilter.presentation.model.DateFilterItem IsEnabledMessage(android.os.Parcel r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.datefilter.presentation.model.DateFilterItem.Creator.FlutterError
                int r1 = r1 + 95
                int r2 = r1 % 128
                br.com.xp.datefilter.presentation.model.DateFilterItem.Creator.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
                java.lang.String r3 = r8.readString()
                java.lang.String r4 = r8.readString()
                int r5 = r8.readInt()
                int r6 = r8.readInt()
                int r8 = r8.readInt()
                r1 = 0
                if (r8 == 0) goto L37
                int r8 = br.com.xp.datefilter.presentation.model.DateFilterItem.Creator.FlutterError
                int r8 = r8 + 67
                int r2 = r8 % 128
                br.com.xp.datefilter.presentation.model.DateFilterItem.Creator.IsEnabledMessageCompanion = r2
                int r8 = r8 % r0
                if (r8 == 0) goto L34
                goto L37
            L34:
                r8 = 1
                r7 = r8
                goto L38
            L37:
                r7 = r1
            L38:
                br.com.xp.datefilter.presentation.model.DateFilterItem r8 = new br.com.xp.datefilter.presentation.model.DateFilterItem
                r2 = r8
                r2.<init>(r3, r4, r5, r6, r7)
                int r1 = br.com.xp.datefilter.presentation.model.DateFilterItem.Creator.IsEnabledMessageCompanion
                int r1 = r1 + 31
                int r2 = r1 % 128
                br.com.xp.datefilter.presentation.model.DateFilterItem.Creator.FlutterError = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L4a
                return r8
            L4a:
                r8 = 0
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.datefilter.presentation.model.DateFilterItem.Creator.IsEnabledMessage(android.os.Parcel):br.com.xp.datefilter.presentation.model.DateFilterItem");
        }
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.dateInt;
        int i6 = i2 + 9;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.orderBy;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.endDate;
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.startDate;
        int i4 = i3 + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return str;
    }

    public static /* synthetic */ DateFilterItem copy$default(DateFilterItem dateFilterItem, String str, String str2, int i, int i2, boolean z, int i3, Object obj) {
        int i4;
        int i5 = 2 % 2;
        int i6 = IsEnabledMessage + 105;
        int i7 = i6 % 128;
        IsEnabledMessageCompanion = i7;
        if (i6 % 2 != 0 ? (i3 & 1) != 0 : (i3 & 1) != 0) {
            int i8 = i7 + 91;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str = dateFilterItem.startDate;
        }
        String str3 = str;
        if ((i3 & 2) != 0) {
            str2 = dateFilterItem.endDate;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            int i10 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                i4 = dateFilterItem.orderBy;
                int i11 = 64 / 0;
            } else {
                i4 = dateFilterItem.orderBy;
            }
            i = i4;
        }
        int i12 = i;
        if ((i3 & 8) != 0) {
            i2 = dateFilterItem.dateInt;
        }
        int i13 = i2;
        if ((i3 & 16) != 0) {
            int i14 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
            z = dateFilterItem.isPeriodicOption;
        }
        return dateFilterItem.copy(str3, str4, i12, i13, z);
    }

    static {
        int i = ColorUtilsCompanion + 101;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
