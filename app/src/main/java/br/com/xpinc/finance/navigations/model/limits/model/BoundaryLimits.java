package br.com.xpinc.finance.navigations.model.limits.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;", "Landroid/os/Parcelable;", "", "minValueToTransfer", "maxValueToTransfer", "initialValueToTransfer", "", "productID", "<init>", "(DDDI)V", "component1", "()D", "component2", "component3", "component4", "()I", "copy", "(DDDI)Lbr/com/xpinc/finance/navigations/model/limits/model/BoundaryLimits;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getMinValueToTransfer", "getMaxValueToTransfer", "getInitialValueToTransfer", "I", "getProductID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BoundaryLimits implements Parcelable {
    public static final Parcelable.Creator<BoundaryLimits> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final double initialValueToTransfer;
    private final double maxValueToTransfer;
    private final double minValueToTransfer;
    private final int productID;

    public BoundaryLimits(double d, double d2, double d3, int i) {
        this.minValueToTransfer = d;
        this.maxValueToTransfer = d2;
        this.initialValueToTransfer = d3;
        this.productID = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeDouble(this.minValueToTransfer);
            dest.writeDouble(this.maxValueToTransfer);
            dest.writeDouble(this.initialValueToTransfer);
            dest.writeInt(this.productID);
            obj.hashCode();
            throw null;
        }
        dest.writeDouble(this.minValueToTransfer);
        dest.writeDouble(this.maxValueToTransfer);
        dest.writeDouble(this.initialValueToTransfer);
        dest.writeInt(this.productID);
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.minValueToTransfer;
        double d2 = this.maxValueToTransfer;
        double d3 = this.initialValueToTransfer;
        int i2 = this.productID;
        StringBuilder sb = new StringBuilder("BoundaryLimits(minValueToTransfer=");
        sb.append(d);
        sb.append(", maxValueToTransfer=");
        sb.append(d2);
        sb.append(", initialValueToTransfer=");
        sb.append(d3);
        sb.append(", productID=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 53;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 13 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 == 0 ? (((((UByte$$ExternalSyntheticBackport0.m(this.minValueToTransfer) / 42) + UByte$$ExternalSyntheticBackport0.m(this.maxValueToTransfer)) >> 56) >> UByte$$ExternalSyntheticBackport0.m(this.initialValueToTransfer)) / 64) >>> this.productID : (((((UByte$$ExternalSyntheticBackport0.m(this.minValueToTransfer) * 31) + UByte$$ExternalSyntheticBackport0.m(this.maxValueToTransfer)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.initialValueToTransfer)) * 31) + this.productID;
    }

    public final int getProductID() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.productID;
        int i6 = i3 + 107;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getMinValueToTransfer() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.minValueToTransfer;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getMaxValueToTransfer() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.maxValueToTransfer;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getInitialValueToTransfer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.initialValueToTransfer;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 23;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(other instanceof BoundaryLimits)) {
            int i6 = i2 + 1;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 17 / 0;
            }
            return false;
        }
        BoundaryLimits boundaryLimits = (BoundaryLimits) other;
        if (Double.compare(this.minValueToTransfer, boundaryLimits.minValueToTransfer) != 0 || Double.compare(this.maxValueToTransfer, boundaryLimits.maxValueToTransfer) != 0 || Double.compare(this.initialValueToTransfer, boundaryLimits.initialValueToTransfer) != 0) {
            return false;
        }
        if (this.productID == boundaryLimits.productID) {
            return true;
        }
        int i8 = IsEnabledMessage + 19;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final BoundaryLimits copy(double minValueToTransfer, double maxValueToTransfer, double initialValueToTransfer, int productID) {
        int i = 2 % 2;
        BoundaryLimits boundaryLimits = new BoundaryLimits(minValueToTransfer, maxValueToTransfer, initialValueToTransfer, productID);
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return boundaryLimits;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BoundaryLimits> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BoundaryLimits[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 33;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return ColorUtils(i);
            }
            ColorUtils(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static BoundaryLimits[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 73;
            ColorUtilsCompanion = i4 % 128;
            BoundaryLimits[] boundaryLimitsArr = new BoundaryLimits[i];
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = i3 + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return boundaryLimitsArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BoundaryLimits createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            BoundaryLimits boundaryLimitsColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = ColorUtilsCompanion + 45;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return boundaryLimitsColorUtilsCompanion;
            }
            throw null;
        }

        private static BoundaryLimits ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            BoundaryLimits boundaryLimits = new BoundaryLimits(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt());
            int i2 = FlutterError + 95;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return boundaryLimits;
            }
            throw null;
        }
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.productID;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final double component3() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.initialValueToTransfer;
            int i4 = 21 / 0;
        } else {
            d = this.initialValueToTransfer;
        }
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.maxValueToTransfer;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.minValueToTransfer;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return d;
    }

    public static /* synthetic */ BoundaryLimits copy$default(BoundaryLimits boundaryLimits, double d, double d2, double d3, int i, int i2, Object obj) {
        double d4;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 61;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        double d5 = (i2 & 1) != 0 ? boundaryLimits.minValueToTransfer : d;
        double d6 = (i2 & 2) != 0 ? boundaryLimits.maxValueToTransfer : d2;
        if ((i2 & 4) != 0) {
            int i7 = i5 + 61;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                double d7 = boundaryLimits.initialValueToTransfer;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d4 = boundaryLimits.initialValueToTransfer;
        } else {
            d4 = d3;
        }
        return boundaryLimits.copy(d5, d6, d4, (i2 & 8) != 0 ? boundaryLimits.productID : i);
    }

    static {
        int i = ColorUtils + 47;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
