package br.com.xpinc.antifraud;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/CanEnrollMfaResult;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus;", "status", "<init>", "(Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus;", "getStatus", "()Lbr/com/xpinc/antifraud/CanEnrollMfaResultStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CanEnrollMfaResult implements Parcelable {
    public static final Parcelable.Creator<CanEnrollMfaResult> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CanEnrollMfaResultStatus status;

    public CanEnrollMfaResult(CanEnrollMfaResultStatus canEnrollMfaResultStatus) {
        Intrinsics.checkNotNullParameter(canEnrollMfaResultStatus, "");
        this.status = canEnrollMfaResultStatus;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeParcelable(this.status, p1);
        int i4 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CanEnrollMfaResult> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CanEnrollMfaResult[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 101;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            CanEnrollMfaResult[] canEnrollMfaResultArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtils + 7;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return canEnrollMfaResultArrIsEnabledMessageCompanion;
        }

        private static CanEnrollMfaResult[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 91;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            CanEnrollMfaResult[] canEnrollMfaResultArr = new CanEnrollMfaResult[i];
            int i6 = i4 + 47;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return canEnrollMfaResultArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CanEnrollMfaResult createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 43;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion(parcel);
                throw null;
            }
            CanEnrollMfaResult canEnrollMfaResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i3 = ColorUtils + 65;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return canEnrollMfaResultIsEnabledMessageCompanion;
        }

        private static CanEnrollMfaResult IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CanEnrollMfaResult canEnrollMfaResult = new CanEnrollMfaResult((CanEnrollMfaResultStatus) parcel.readParcelable(CanEnrollMfaResult.class.getClassLoader()));
            int i2 = ColorUtils + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return canEnrollMfaResult;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        CanEnrollMfaResultStatus canEnrollMfaResultStatus = this.status;
        StringBuilder sb = new StringBuilder("CanEnrollMfaResult(status=");
        sb.append(canEnrollMfaResultStatus);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.status.hashCode();
            throw null;
        }
        int iHashCode = this.status.hashCode();
        int i3 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final CanEnrollMfaResultStatus getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        CanEnrollMfaResultStatus canEnrollMfaResultStatus = this.status;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return canEnrollMfaResultStatus;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (this == p0) {
            int i4 = i2 + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(p0 instanceof CanEnrollMfaResult)) {
            return false;
        }
        if (Intrinsics.areEqual(this.status, ((CanEnrollMfaResult) p0).status)) {
            return true;
        }
        int i6 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    static {
        int i = ColorUtils + 83;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 39 / 0;
        }
    }
}
