package br.com.xpinc.antifraud.controller.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/GetMfaEnrollmentStatusInputData;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;", "", "mfaProductId", "", "fingerprintSessionId", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/antifraud/controller/model/GetMfaEnrollmentStatusInputData;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getMfaProductId", "Ljava/lang/String;", "getFingerprintSessionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GetMfaEnrollmentStatusInputData implements AntifraudInputData {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String fingerprintSessionId;
    private final int mfaProductId;

    public GetMfaEnrollmentStatusInputData(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.mfaProductId = i;
        this.fingerprintSessionId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.mfaProductId;
        String str = this.fingerprintSessionId;
        StringBuilder sb = new StringBuilder("GetMfaEnrollmentStatusInputData(mfaProductId=");
        sb.append(i2);
        sb.append(", fingerprintSessionId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.mfaProductId + 125) >>> this.fingerprintSessionId.hashCode() : (this.mfaProductId * 31) + this.fingerprintSessionId.hashCode();
        int i3 = IsEnabledMessageCompanion + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final int getMfaProductId() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 39;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.mfaProductId;
            int i5 = 30 / 0;
        } else {
            i = this.mfaProductId;
        }
        int i6 = i4 + 21;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        throw null;
    }

    public final String getFingerprintSessionId() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.fingerprintSessionId;
            int i4 = 54 / 0;
        } else {
            str = this.fingerprintSessionId;
        }
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetMfaEnrollmentStatusInputData)) {
            int i5 = i4 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData = (GetMfaEnrollmentStatusInputData) other;
        if (this.mfaProductId != getMfaEnrollmentStatusInputData.mfaProductId) {
            int i7 = i2 + 99;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.fingerprintSessionId, getMfaEnrollmentStatusInputData.fingerprintSessionId)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 55;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final GetMfaEnrollmentStatusInputData copy(int mfaProductId, String fingerprintSessionId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData = new GetMfaEnrollmentStatusInputData(mfaProductId, fingerprintSessionId);
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return getMfaEnrollmentStatusInputData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 76 / 0;
        }
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.mfaProductId;
        int i6 = i3 + 21;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 51 / 0;
        }
        return i5;
    }

    public static /* synthetic */ GetMfaEnrollmentStatusInputData copy$default(GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError;
        int i5 = i4 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            i = getMfaEnrollmentStatusInputData.mfaProductId;
            int i7 = i4 + 59;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i2 & 2) != 0) {
            str = getMfaEnrollmentStatusInputData.fingerprintSessionId;
            int i9 = i4 + 51;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 5 / 2;
            }
        }
        return getMfaEnrollmentStatusInputData.copy(i, str);
    }
}
