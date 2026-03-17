package br.com.xpinc.login.tokenlegacy.visualization.data.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/ValidPersistedData;", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/PersistedOtpData;", "", "otp", "", "remainingTime", "<init>", "(Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()J", "copy", "(Ljava/lang/String;J)Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/ValidPersistedData;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOtp", "J", "getRemainingTime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ValidPersistedData extends PersistedOtpData {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String otp;
    private final long remainingTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidPersistedData(String str, long j) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "");
        this.otp = str;
        this.remainingTime = j;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.otp;
        long j = this.remainingTime;
        StringBuilder sb = new StringBuilder("ValidPersistedData(otp=");
        sb.append(str);
        sb.append(", remainingTime=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.otp.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.remainingTime);
        int i4 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return iHashCode;
    }

    public final long getRemainingTime() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.remainingTime;
        }
        int i3 = 49 / 0;
        return this.remainingTime;
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.otp;
        int i4 = i3 + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidPersistedData)) {
            return false;
        }
        ValidPersistedData validPersistedData = (ValidPersistedData) other;
        if (!Intrinsics.areEqual(this.otp, validPersistedData.otp)) {
            int i3 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.remainingTime == validPersistedData.remainingTime) {
            return true;
        }
        int i5 = IsEnabledMessage;
        int i6 = i5 + 51;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        int i8 = i5 + 31;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final ValidPersistedData copy(String otp, long remainingTime) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otp, "");
        ValidPersistedData validPersistedData = new ValidPersistedData(otp, remainingTime);
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return validPersistedData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.remainingTime;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otp;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 78 / 0;
        }
        return str;
    }

    public static /* synthetic */ ValidPersistedData copy$default(ValidPersistedData validPersistedData, String str, long j, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 63;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str2 = validPersistedData.otp;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = validPersistedData.otp;
        }
        if ((i & 2) != 0) {
            j = validPersistedData.remainingTime;
        }
        ValidPersistedData validPersistedDataCopy = validPersistedData.copy(str, j);
        int i6 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return validPersistedDataCopy;
    }
}
