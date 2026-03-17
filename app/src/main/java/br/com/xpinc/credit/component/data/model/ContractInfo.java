package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/ContractInfo;", "Landroid/os/Parcelable;", "", "title", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/component/data/model/ContractInfo;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContractInfo implements Parcelable {
    public static final Parcelable.Creator<ContractInfo> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String title;
    private final String value;

    public ContractInfo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.value = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.value);
        if (i3 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("ContractInfo(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.value.hashCode();
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 98 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContractInfo)) {
            int i5 = i3 + 121;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.title, ((ContractInfo) other).title)) {
            if (!(!Intrinsics.areEqual(this.value, r6.value))) {
                int i6 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            int i8 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        int i10 = ColorUtilsCompanion;
        int i11 = i10 + 17;
        IsEnabledMessageCompanion = i11 % 128;
        int i12 = i11 % 2;
        int i13 = i10 + 61;
        IsEnabledMessageCompanion = i13 % 128;
        if (i13 % 2 == 0) {
            return false;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ContractInfo> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ContractInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ContractInfo[] contractInfoArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 == 0) {
                int i5 = 52 / 0;
            }
            int i6 = FlutterError + 111;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return contractInfoArrColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ContractInfo[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 103;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            ContractInfo[] contractInfoArr = new ContractInfo[i];
            int i6 = i3 + 85;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return contractInfoArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ContractInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ContractInfo contractInfoIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = FlutterError + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return contractInfoIsEnabledMessage;
        }

        private static ContractInfo IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ContractInfo contractInfo = new ContractInfo(parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return contractInfo;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final ContractInfo copy(String title, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        ContractInfo contractInfo = new ContractInfo(title, value);
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return contractInfo;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public static /* synthetic */ ContractInfo copy$default(ContractInfo contractInfo, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = contractInfo.title;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 65;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 != 0) {
                String str3 = contractInfo.value;
                throw null;
            }
            str2 = contractInfo.value;
            int i5 = i4 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return contractInfo.copy(str, str2);
    }

    static {
        int i = ColorUtils + 7;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
    }
}
