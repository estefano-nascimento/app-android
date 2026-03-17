package br.com.xpinc.finance.navigations.model.limits;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/IncreaseLimitValueVO;", "Landroid/os/Parcelable;", "", "newLimt", "applyTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/limits/IncreaseLimitValueVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getNewLimt", "getApplyTime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IncreaseLimitValueVO implements Parcelable {
    public static final Parcelable.Creator<IncreaseLimitValueVO> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String applyTime;
    private final String newLimt;

    public IncreaseLimitValueVO(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.newLimt = str;
        this.applyTime = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeString(this.newLimt);
            dest.writeString(this.applyTime);
            int i4 = 47 / 0;
        } else {
            dest.writeString(this.newLimt);
            dest.writeString(this.applyTime);
        }
        int i5 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.newLimt;
        String str2 = this.applyTime;
        StringBuilder sb = new StringBuilder("IncreaseLimitValueVO(newLimt=");
        sb.append(str);
        sb.append(", applyTime=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        String str;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.newLimt.hashCode();
        if (i4 == 0) {
            i = iHashCode / 49;
            str = this.applyTime;
        } else {
            i = iHashCode * 31;
            str = this.applyTime;
        }
        return i + str.hashCode();
    }

    public final String getNewLimt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.newLimt;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getApplyTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.applyTime;
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 69;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 29;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return true;
        }
        if (!(other instanceof IncreaseLimitValueVO)) {
            return false;
        }
        IncreaseLimitValueVO increaseLimitValueVO = (IncreaseLimitValueVO) other;
        if (!(!Intrinsics.areEqual(this.newLimt, increaseLimitValueVO.newLimt))) {
            return Intrinsics.areEqual(this.applyTime, increaseLimitValueVO.applyTime);
        }
        int i10 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<IncreaseLimitValueVO> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IncreaseLimitValueVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 51;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            IncreaseLimitValueVO[] increaseLimitValueVOArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = FlutterError + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return increaseLimitValueVOArrIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static IncreaseLimitValueVO[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 39;
            ColorUtilsCompanion = i3 % 128;
            IncreaseLimitValueVO[] increaseLimitValueVOArr = new IncreaseLimitValueVO[i];
            if (i3 % 2 != 0) {
                return increaseLimitValueVOArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IncreaseLimitValueVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessage(parcel);
            }
            IsEnabledMessage(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static IncreaseLimitValueVO IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            IncreaseLimitValueVO increaseLimitValueVO = new IncreaseLimitValueVO(parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 95;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 81 / 0;
            }
            return increaseLimitValueVO;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final IncreaseLimitValueVO copy(String newLimt, String applyTime) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newLimt, "");
        Intrinsics.checkNotNullParameter(applyTime, "");
        IncreaseLimitValueVO increaseLimitValueVO = new IncreaseLimitValueVO(newLimt, applyTime);
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return increaseLimitValueVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.applyTime;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.newLimt;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return str;
    }

    public static /* synthetic */ IncreaseLimitValueVO copy$default(IncreaseLimitValueVO increaseLimitValueVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 21;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = increaseLimitValueVO.newLimt;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 79;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str3 = increaseLimitValueVO.applyTime;
                throw null;
            }
            str2 = increaseLimitValueVO.applyTime;
        }
        return increaseLimitValueVO.copy(str, str2);
    }

    static {
        int i = ColorUtilsCompanion + 101;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 90 / 0;
        }
    }
}
