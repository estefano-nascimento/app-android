package br.com.xpinc.finance.navigations.model.directdebit.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000eJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitStatus;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/Status;", "status", "", "description", "", "icon", "iconColor", "<init>", "(Lbr/com/xpinc/finance/navigations/model/directdebit/model/Status;Ljava/lang/String;Ljava/lang/Integer;I)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/directdebit/model/Status;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Integer;", "component4", "()I", "copy", "(Lbr/com/xpinc/finance/navigations/model/directdebit/model/Status;Ljava/lang/String;Ljava/lang/Integer;I)Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitStatus;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/Status;", "getStatus", "Ljava/lang/String;", "getDescription", "Ljava/lang/Integer;", "getIcon", "I", "getIconColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DirectDebitStatus implements Parcelable {
    public static final Parcelable.Creator<DirectDebitStatus> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final Integer icon;
    private final int iconColor;
    private final Status status;

    public DirectDebitStatus(Status status, String str, Integer num, int i) {
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.status = status;
        this.description = str;
        this.icon = num;
        this.iconColor = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DirectDebitStatus(Status status, String str, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 4) != 0) {
            int i3 = ColorUtilsCompanion + 87;
            IsEnabledMessageCompanion = i3 % 128;
            num = Integer.valueOf(i3 % 2 == 0 ? 1 : 0);
            int i4 = 2 % 2;
        }
        this(status, str, num, i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.status.name());
        dest.writeString(this.description);
        Integer num = this.icon;
        if (num == null) {
            int i3 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            dest.writeInt(1);
            int iIntValue = num.intValue();
            int i5 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = iIntValue;
        }
        dest.writeInt(i);
        dest.writeInt(this.iconColor);
    }

    public final String toString() {
        int i = 2 % 2;
        Status status = this.status;
        String str = this.description;
        Integer num = this.icon;
        int i2 = this.iconColor;
        StringBuilder sb = new StringBuilder("DirectDebitStatus(status=");
        sb.append(status);
        sb.append(", description=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(num);
        sb.append(", iconColor=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.status.hashCode();
            this.description.hashCode();
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.status.hashCode();
        int iHashCode2 = this.description.hashCode();
        Integer num = this.icon;
        int iHashCode3 = (((((iHashCode * 31) + iHashCode2) * 31) + (num == null ? 0 : num.hashCode())) * 31) + this.iconColor;
        int i3 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode3;
        }
        throw null;
    }

    public final Status getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Status status = this.status;
        int i4 = i3 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return status;
        }
        obj.hashCode();
        throw null;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.iconColor;
        int i6 = i2 + 99;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final Integer getIcon() {
        Integer num;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            num = this.icon;
            int i4 = 63 / 0;
        } else {
            num = this.icon;
        }
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return num;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectDebitStatus)) {
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        DirectDebitStatus directDebitStatus = (DirectDebitStatus) other;
        if (this.status != directDebitStatus.status) {
            int i4 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 31 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.description, directDebitStatus.description)) {
            int i6 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.icon, directDebitStatus.icon)) {
            return this.iconColor == directDebitStatus.iconColor;
        }
        int i8 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return 0;
    }

    public final DirectDebitStatus copy(Status status, String description, Integer icon, int iconColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(description, "");
        DirectDebitStatus directDebitStatus = new DirectDebitStatus(status, description, icon, iconColor);
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return directDebitStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DirectDebitStatus> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitStatus[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 31;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static DirectDebitStatus[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            DirectDebitStatus[] directDebitStatusArr = new DirectDebitStatus[i];
            int i6 = i3 + 23;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return directDebitStatusArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitStatus createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            throw null;
        }

        private static DirectDebitStatus IsEnabledMessageCompanion(Parcel parcel) {
            Integer numValueOf;
            int i = 2 % 2;
            int i2 = FlutterError + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Status statusValueOf = Status.valueOf(parcel.readString());
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                int i4 = ColorUtilsCompanion + 7;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new DirectDebitStatus(statusValueOf, string, numValueOf, parcel.readInt());
        }
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.iconColor;
        int i6 = i3 + 95;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Status component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Status status = this.status;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return status;
    }

    public static /* synthetic */ DirectDebitStatus copy$default(DirectDebitStatus directDebitStatus, Status status, String str, Integer num, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            status = directDebitStatus.status;
            int i4 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i2 & 2) != 0) {
            str = directDebitStatus.description;
        }
        Object obj2 = null;
        if ((i2 & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Integer num2 = directDebitStatus.icon;
                obj2.hashCode();
                throw null;
            }
            num = directDebitStatus.icon;
        }
        if ((i2 & 8) != 0) {
            int i7 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = directDebitStatus.iconColor;
        }
        DirectDebitStatus directDebitStatusCopy = directDebitStatus.copy(status, str, num, i);
        int i9 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return directDebitStatusCopy;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 69;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
