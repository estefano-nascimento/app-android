package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\r"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/MaximalPosition;", "Landroid/os/Parcelable;", "", "investmentAvailable", "maxPosition", "", "msgPosition", "<init>", "(DDLjava/lang/String;)V", "component1", "()D", "component2", "component3", "()Ljava/lang/String;", "copy", "(DDLjava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/MaximalPosition;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getInvestmentAvailable", "getMaxPosition", "Ljava/lang/String;", "getMsgPosition"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MaximalPosition implements Parcelable {
    public static final Parcelable.Creator<MaximalPosition> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final double investmentAvailable;
    private final double maxPosition;
    private final String msgPosition;

    public MaximalPosition(double d, double d2, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.investmentAvailable = d;
        this.maxPosition = d2;
        this.msgPosition = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeDouble(this.investmentAvailable);
        dest.writeDouble(this.maxPosition);
        dest.writeString(this.msgPosition);
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.investmentAvailable;
        double d2 = this.maxPosition;
        String str = this.msgPosition;
        StringBuilder sb = new StringBuilder("MaximalPosition(investmentAvailable=");
        sb.append(d);
        sb.append(", maxPosition=");
        sb.append(d2);
        sb.append(", msgPosition=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((ResponseStatus$$ExternalSyntheticBackport0.m(this.investmentAvailable) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.maxPosition)) * 31) + this.msgPosition.hashCode();
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        throw null;
    }

    public final String getMsgPosition() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.msgPosition;
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getMaxPosition() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxPosition;
        }
        throw null;
    }

    public final double getInvestmentAvailable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.investmentAvailable;
        int i5 = i2 + 27;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaximalPosition)) {
            int i2 = IsEnabledMessage + 101;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        MaximalPosition maximalPosition = (MaximalPosition) other;
        if (Double.compare(this.investmentAvailable, maximalPosition.investmentAvailable) != 0) {
            return false;
        }
        if (Double.compare(this.maxPosition, maximalPosition.maxPosition) != 0) {
            int i3 = FlutterError + 11;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.msgPosition, maximalPosition.msgPosition))) {
            return true;
        }
        int i5 = IsEnabledMessage + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MaximalPosition> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MaximalPosition[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 69;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                ColorUtilsCompanion(i);
                obj.hashCode();
                throw null;
            }
            MaximalPosition[] maximalPositionArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i4 = IsEnabledMessage + 13;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return maximalPositionArrColorUtilsCompanion;
            }
            obj.hashCode();
            throw null;
        }

        private static MaximalPosition[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 15;
            IsEnabledMessage = i3 % 128;
            MaximalPosition[] maximalPositionArr = new MaximalPosition[i];
            if (i3 % 2 == 0) {
                int i4 = 18 / 0;
            }
            return maximalPositionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MaximalPosition createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 51;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            MaximalPosition maximalPositionColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = ColorUtils + 33;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return maximalPositionColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static MaximalPosition ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            MaximalPosition maximalPosition = new MaximalPosition(parcel.readDouble(), parcel.readDouble(), parcel.readString());
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return maximalPosition;
            }
            throw null;
        }
    }

    public final MaximalPosition copy(double investmentAvailable, double maxPosition, String msgPosition) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(msgPosition, "");
        MaximalPosition maximalPosition = new MaximalPosition(investmentAvailable, maxPosition, msgPosition);
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return maximalPosition;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.msgPosition;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.maxPosition;
        int i4 = i3 + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.investmentAvailable;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public static /* synthetic */ MaximalPosition copy$default(MaximalPosition maximalPosition, double d, double d2, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 111;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            d = maximalPosition.investmentAvailable;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            int i5 = i4 + 47;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            d2 = maximalPosition.maxPosition;
            if (i6 == 0) {
                int i7 = 71 / 0;
            }
        }
        double d4 = d2;
        if ((i & 4) != 0) {
            str = maximalPosition.msgPosition;
        }
        return maximalPosition.copy(d3, d4, str);
    }

    static {
        int i = ColorUtils + 83;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
