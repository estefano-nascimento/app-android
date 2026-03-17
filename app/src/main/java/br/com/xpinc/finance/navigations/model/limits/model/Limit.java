package br.com.xpinc.finance.navigations.model.limits.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0013¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/Limit;", "Landroid/os/Parcelable;", "", "actualLimit", "minLimit", "maxLimit", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitConsumed;", "consumed", "<init>", "(DDLjava/lang/Double;Lbr/com/xpinc/finance/navigations/model/limits/model/LimitConsumed;)V", "component1", "()D", "component2", "component3", "()Ljava/lang/Double;", "component4", "()Lbr/com/xpinc/finance/navigations/model/limits/model/LimitConsumed;", "copy", "(DDLjava/lang/Double;Lbr/com/xpinc/finance/navigations/model/limits/model/LimitConsumed;)Lbr/com/xpinc/finance/navigations/model/limits/model/Limit;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getActualLimit", "getMinLimit", "Ljava/lang/Double;", "getMaxLimit", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitConsumed;", "getConsumed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Limit implements Parcelable {
    public static final Parcelable.Creator<Limit> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final double actualLimit;
    private final LimitConsumed consumed;
    private final Double maxLimit;
    private final double minLimit;

    public Limit(double d, double d2, Double d3, LimitConsumed limitConsumed) {
        Intrinsics.checkNotNullParameter(limitConsumed, "");
        this.actualLimit = d;
        this.minLimit = d2;
        this.maxLimit = d3;
        this.consumed = limitConsumed;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeDouble(this.actualLimit);
        dest.writeDouble(this.minLimit);
        Double d = this.maxLimit;
        if (d == null) {
            int i4 = IsEnabledMessageCompanion + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
            int i6 = FlutterError + 69;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 % 2;
            }
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        this.consumed.writeToParcel(dest, flags);
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.actualLimit;
        double d2 = this.minLimit;
        Double d3 = this.maxLimit;
        LimitConsumed limitConsumed = this.consumed;
        StringBuilder sb = new StringBuilder("Limit(actualLimit=");
        sb.append(d);
        sb.append(", minLimit=");
        sb.append(d2);
        sb.append(", maxLimit=");
        sb.append(d3);
        sb.append(", consumed=");
        sb.append(limitConsumed);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            UByte$$ExternalSyntheticBackport0.m(this.actualLimit);
            UByte$$ExternalSyntheticBackport0.m(this.minLimit);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.actualLimit);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.minLimit);
        Double d = this.maxLimit;
        if (d == null) {
            int i3 = FlutterError + 9;
            IsEnabledMessageCompanion = i3 % 128;
            iHashCode = i3 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = d.hashCode();
        }
        return (((((iM * 31) + iM2) * 31) + iHashCode) * 31) + this.consumed.hashCode();
    }

    public final double getMinLimit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.minLimit;
        if (i4 == 0) {
            int i5 = 59 / 0;
        }
        int i6 = i3 + 49;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final Double getMaxLimit() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.maxLimit;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final LimitConsumed getConsumed() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        LimitConsumed limitConsumed = this.consumed;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return limitConsumed;
    }

    public final double getActualLimit() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.actualLimit;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Limit)) {
            return false;
        }
        Limit limit = (Limit) other;
        if (Double.compare(this.actualLimit, limit.actualLimit) == 0) {
            return Double.compare(this.minLimit, limit.minLimit) == 0 && Intrinsics.areEqual((Object) this.maxLimit, (Object) limit.maxLimit) && Intrinsics.areEqual(this.consumed, limit.consumed);
        }
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        return i4 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        return 1 ^ (i2 % 2 != 0 ? 0 : 1);
    }

    public final Limit copy(double actualLimit, double minLimit, Double maxLimit, LimitConsumed consumed) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(consumed, "");
        Limit limit = new Limit(actualLimit, minLimit, maxLimit, consumed);
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return limit;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Limit> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Limit[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 41;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            throw null;
        }

        private static Limit[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 107;
            IsEnabledMessage = i4 % 128;
            Object obj = null;
            Limit[] limitArr = new Limit[i];
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 11;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return limitArr;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Limit createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Limit limitColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = IsEnabledMessage + 45;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return limitColorUtilsCompanion;
            }
            throw null;
        }

        private static Limit ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Double dValueOf = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                parcel.readDouble();
                parcel.readDouble();
                parcel.readInt();
                throw null;
            }
            double d = parcel.readDouble();
            double d2 = parcel.readDouble();
            if (parcel.readInt() == 0) {
                int i4 = IsEnabledMessage + 41;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            return new Limit(d, d2, dValueOf, LimitConsumed.CREATOR.createFromParcel(parcel));
        }
    }

    public final LimitConsumed component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        LimitConsumed limitConsumed = this.consumed;
        int i4 = i2 + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return limitConsumed;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.maxLimit;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.minLimit;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.actualLimit;
        }
        int i3 = 84 / 0;
        return this.actualLimit;
    }

    public static /* synthetic */ Limit copy$default(Limit limit, double d, double d2, Double d3, LimitConsumed limitConsumed, int i, Object obj) {
        double d4;
        LimitConsumed limitConsumed2;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        double d5 = (i4 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? d : limit.actualLimit;
        if ((i & 2) != 0) {
            int i5 = i3 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                double d6 = limit.minLimit;
                throw null;
            }
            d4 = limit.minLimit;
        } else {
            d4 = d2;
        }
        Double d7 = (i & 4) != 0 ? limit.maxLimit : d3;
        if ((i & 8) != 0) {
            int i6 = i3 + 1;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            limitConsumed2 = limit.consumed;
        } else {
            limitConsumed2 = limitConsumed;
        }
        Limit limitCopy = limit.copy(d5, d4, d7, limitConsumed2);
        int i8 = IsEnabledMessageCompanion + 27;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 52 / 0;
        }
        return limitCopy;
    }

    static {
        int i = IsEnabledMessage + 77;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
