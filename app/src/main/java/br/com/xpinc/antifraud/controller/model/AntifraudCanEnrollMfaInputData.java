package br.com.xpinc.antifraud.controller.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudCanEnrollMfaInputData;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;", "", "fingerprintSessionId", "", "mfaProductId", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xpinc/antifraud/controller/model/AntifraudCanEnrollMfaInputData;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getFingerprintSessionId", "I", "getMfaProductId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudCanEnrollMfaInputData implements AntifraudInputData {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String fingerprintSessionId;
    private final int mfaProductId;

    public AntifraudCanEnrollMfaInputData(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.fingerprintSessionId = str;
        this.mfaProductId = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fingerprintSessionId;
        int i2 = this.mfaProductId;
        StringBuilder sb = new StringBuilder("AntifraudCanEnrollMfaInputData(fingerprintSessionId=");
        sb.append(str);
        sb.append(", mfaProductId=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 23;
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
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.fingerprintSessionId.hashCode();
        return (i3 != 0 ? iHashCode << 6 : iHashCode * 31) + this.mfaProductId;
    }

    public final int getMfaProductId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.mfaProductId;
        if (i3 == 0) {
            int i5 = 22 / 0;
        }
        return i4;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 59 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(other instanceof AntifraudCanEnrollMfaInputData)) {
            int i6 = i2 + 69;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            throw null;
        }
        AntifraudCanEnrollMfaInputData antifraudCanEnrollMfaInputData = (AntifraudCanEnrollMfaInputData) other;
        if (!Intrinsics.areEqual(this.fingerprintSessionId, antifraudCanEnrollMfaInputData.fingerprintSessionId)) {
            return false;
        }
        if (this.mfaProductId == antifraudCanEnrollMfaInputData.mfaProductId) {
            return true;
        }
        int i7 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final AntifraudCanEnrollMfaInputData copy(String fingerprintSessionId, int mfaProductId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        AntifraudCanEnrollMfaInputData antifraudCanEnrollMfaInputData = new AntifraudCanEnrollMfaInputData(fingerprintSessionId, mfaProductId);
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudCanEnrollMfaInputData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.mfaProductId;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.fingerprintSessionId;
        }
        throw null;
    }

    public static /* synthetic */ AntifraudCanEnrollMfaInputData copy$default(AntifraudCanEnrollMfaInputData antifraudCanEnrollMfaInputData, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 93;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i5 + 57;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str = antifraudCanEnrollMfaInputData.fingerprintSessionId;
        }
        if ((i2 & 2) != 0) {
            int i9 = IsEnabledMessage + 39;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            i = antifraudCanEnrollMfaInputData.mfaProductId;
        }
        return antifraudCanEnrollMfaInputData.copy(str, i);
    }
}
