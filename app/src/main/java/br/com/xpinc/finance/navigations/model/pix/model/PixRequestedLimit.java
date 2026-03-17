package br.com.xpinc.finance.navigations.model.pix.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\nJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/model/PixRequestedLimit;", "Landroid/os/Parcelable;", "", "applyTime", "requestedTime", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()D", "copy", "(Ljava/lang/String;Ljava/lang/String;D)Lbr/com/xpinc/finance/navigations/model/pix/model/PixRequestedLimit;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getApplyTime", "getRequestedTime", "D", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixRequestedLimit implements Parcelable {
    public static final Parcelable.Creator<PixRequestedLimit> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String applyTime;
    private final String requestedTime;
    private final double value;

    public PixRequestedLimit(String str, String str2, double d) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.applyTime = str;
        this.requestedTime = str2;
        this.value = d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeString(this.applyTime);
            dest.writeString(this.requestedTime);
            dest.writeDouble(this.value);
            throw null;
        }
        dest.writeString(this.applyTime);
        dest.writeString(this.requestedTime);
        dest.writeDouble(this.value);
        int i4 = IsEnabledMessageCompanion + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.applyTime;
        String str2 = this.requestedTime;
        double d = this.value;
        StringBuilder sb = new StringBuilder("PixRequestedLimit(applyTime=");
        sb.append(str);
        sb.append(", requestedTime=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.applyTime.hashCode() >>> 109) - this.requestedTime.hashCode()) + 87) / UByte$$ExternalSyntheticBackport0.m(this.value) : (((this.applyTime.hashCode() * 31) + this.requestedTime.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.value);
        int i3 = IsEnabledMessageCompanion + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 67 / 0;
        }
        return iHashCode;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.value;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getRequestedTime() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.requestedTime;
        }
        throw null;
    }

    public final String getApplyTime() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.applyTime;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 105;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 71 / 0;
            }
            return true;
        }
        if (!(other instanceof PixRequestedLimit)) {
            int i7 = i3 + 37;
            int i8 = i7 % 128;
            IsEnabledMessageCompanion = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 121;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        PixRequestedLimit pixRequestedLimit = (PixRequestedLimit) other;
        if (!Intrinsics.areEqual(this.applyTime, pixRequestedLimit.applyTime)) {
            return false;
        }
        if (Intrinsics.areEqual(this.requestedTime, pixRequestedLimit.requestedTime)) {
            return Double.compare(this.value, pixRequestedLimit.value) == 0;
        }
        int i12 = IsEnabledMessageCompanion + 115;
        FlutterError = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PixRequestedLimit> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixRequestedLimit[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 11;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            PixRequestedLimit[] pixRequestedLimitArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessageCompanion + 9;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return pixRequestedLimitArrFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static PixRequestedLimit[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 57;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            PixRequestedLimit[] pixRequestedLimitArr = new PixRequestedLimit[i];
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 43;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 17 / 0;
            }
            return pixRequestedLimitArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixRequestedLimit createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PixRequestedLimit pixRequestedLimitFlutterError = FlutterError(parcel);
            int i4 = IsEnabledMessageCompanion + 11;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return pixRequestedLimitFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static PixRequestedLimit FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PixRequestedLimit pixRequestedLimit = new PixRequestedLimit(parcel.readString(), parcel.readString(), parcel.readDouble());
            int i2 = ColorUtils + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return pixRequestedLimit;
        }
    }

    public final PixRequestedLimit copy(String applyTime, String requestedTime, double value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(applyTime, "");
        Intrinsics.checkNotNullParameter(requestedTime, "");
        PixRequestedLimit pixRequestedLimit = new PixRequestedLimit(applyTime, requestedTime, value);
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixRequestedLimit;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.value;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.requestedTime;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.applyTime;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixRequestedLimit copy$default(PixRequestedLimit pixRequestedLimit, String str, String str2, double d, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 95;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = pixRequestedLimit.applyTime;
                obj2.hashCode();
                throw null;
            }
            str = pixRequestedLimit.applyTime;
        }
        if ((i & 2) != 0) {
            str2 = pixRequestedLimit.requestedTime;
            int i4 = IsEnabledMessageCompanion + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 107;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                double d2 = pixRequestedLimit.value;
                obj2.hashCode();
                throw null;
            }
            d = pixRequestedLimit.value;
        }
        return pixRequestedLimit.copy(str, str2, d);
    }

    static {
        int i = IsEnabledMessage + 87;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
