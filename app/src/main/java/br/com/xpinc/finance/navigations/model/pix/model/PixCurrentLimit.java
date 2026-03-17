package br.com.xpinc.finance.navigations.model.pix.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/model/PixCurrentLimit;", "Landroid/os/Parcelable;", "", "value", "minLimit", "maxLimit", "<init>", "(DDLjava/lang/Double;)V", "component1", "()D", "component2", "component3", "()Ljava/lang/Double;", "copy", "(DDLjava/lang/Double;)Lbr/com/xpinc/finance/navigations/model/pix/model/PixCurrentLimit;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getValue", "getMinLimit", "Ljava/lang/Double;", "getMaxLimit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixCurrentLimit implements Parcelable {
    public static final Parcelable.Creator<PixCurrentLimit> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final Double maxLimit;
    private final double minLimit;
    private final double value;

    public PixCurrentLimit(double d, double d2, Double d3) {
        this.value = d;
        this.minLimit = d2;
        this.maxLimit = d3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeDouble(this.value);
        dest.writeDouble(this.minLimit);
        Double d = this.maxLimit;
        if (d == null) {
            int i2 = ColorUtils + 97;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeDouble(d.doubleValue());
        int i4 = ColorUtils + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.value;
        double d2 = this.minLimit;
        Double d3 = this.maxLimit;
        StringBuilder sb = new StringBuilder("PixCurrentLimit(value=");
        sb.append(d);
        sb.append(", minLimit=");
        sb.append(d2);
        sb.append(", maxLimit=");
        sb.append(d3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            UByte$$ExternalSyntheticBackport0.m(this.value);
            UByte$$ExternalSyntheticBackport0.m(this.minLimit);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.value);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.minLimit);
        Double d = this.maxLimit;
        if (d == null) {
            int i4 = IsEnabledMessage + 79;
            ColorUtils = i4 % 128;
            i = i4 % 2 != 0 ? 1 : 0;
        } else {
            int iHashCode = d.hashCode();
            int i5 = IsEnabledMessage + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode;
        }
        return (((iM * 31) + iM2) * 31) + i;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        int i3 = 72 / 0;
        return this.value;
    }

    public final double getMinLimit() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.minLimit;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getMaxLimit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.maxLimit;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixCurrentLimit)) {
            int i5 = i2 + 19;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        PixCurrentLimit pixCurrentLimit = (PixCurrentLimit) other;
        if (Double.compare(this.value, pixCurrentLimit.value) != 0) {
            return false;
        }
        if (Double.compare(this.minLimit, pixCurrentLimit.minLimit) == 0) {
            return !(Intrinsics.areEqual((Object) this.maxLimit, (Object) pixCurrentLimit.maxLimit) ^ true);
        }
        int i6 = IsEnabledMessage + 95;
        ColorUtils = i6 % 128;
        return i6 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PixCurrentLimit> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixCurrentLimit[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            PixCurrentLimit[] pixCurrentLimitArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessageCompanion + 113;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return pixCurrentLimitArrColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static PixCurrentLimit[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 87;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            PixCurrentLimit[] pixCurrentLimitArr = new PixCurrentLimit[i];
            int i6 = i4 + 15;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return pixCurrentLimitArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixCurrentLimit createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessage(parcel);
            }
            IsEnabledMessage(parcel);
            throw null;
        }

        private static PixCurrentLimit IsEnabledMessage(Parcel parcel) {
            Double dValueOf;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 97;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            double d = parcel.readDouble();
            double d2 = parcel.readDouble();
            if (parcel.readInt() == 0) {
                int i4 = ColorUtilsCompanion + 85;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            return new PixCurrentLimit(d, d2, dValueOf);
        }
    }

    public final PixCurrentLimit copy(double value, double minLimit, Double maxLimit) {
        int i = 2 % 2;
        PixCurrentLimit pixCurrentLimit = new PixCurrentLimit(value, minLimit, maxLimit);
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return pixCurrentLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.maxLimit;
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.minLimit;
        }
        int i3 = 92 / 0;
        return this.minLimit;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixCurrentLimit copy$default(PixCurrentLimit pixCurrentLimit, double d, double d2, Double d3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 101;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 25;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                double d4 = pixCurrentLimit.value;
                throw null;
            }
            d = pixCurrentLimit.value;
        }
        double d5 = d;
        if ((i & 2) != 0) {
            d2 = pixCurrentLimit.minLimit;
        }
        double d6 = d2;
        if ((i & 4) != 0) {
            d3 = pixCurrentLimit.maxLimit;
        }
        return pixCurrentLimit.copy(d5, d6, d3);
    }

    static {
        int i = IsEnabledMessageCompanion + 107;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
