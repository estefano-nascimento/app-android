package br.com.xpinc.login.tokenlegacy.visualization.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "", "", "otp", "", "expirationTime", "<init>", "(Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()J", "copy", "(Ljava/lang/String;J)Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOtp", "J", "getExpirationTime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomerOtp {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final long expirationTime;
    private final String otp;

    public CustomerOtp(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        this.otp = str;
        this.expirationTime = j;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.otp;
        long j = this.expirationTime;
        StringBuilder sb = new StringBuilder("CustomerOtp(otp=");
        sb.append(str);
        sb.append(", expirationTime=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.otp.hashCode();
        return i3 != 0 ? (iHashCode >>> 62) / UByte$$ExternalSyntheticBackport0.m(this.expirationTime) : (iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.expirationTime);
    }

    public final String getOtp() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.otp;
            int i4 = 49 / 0;
        } else {
            str = this.otp;
        }
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return str;
    }

    public final long getExpirationTime() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.expirationTime;
        }
        int i3 = 33 / 0;
        return this.expirationTime;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 65;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof CustomerOtp)) {
            return false;
        }
        CustomerOtp customerOtp = (CustomerOtp) other;
        if (!Intrinsics.areEqual(this.otp, customerOtp.otp)) {
            return false;
        }
        if (this.expirationTime == customerOtp.expirationTime) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 107;
        FlutterError = i7 % 128;
        return i7 % 2 != 0;
    }

    public final CustomerOtp copy(String otp, long expirationTime) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otp, "");
        CustomerOtp customerOtp = new CustomerOtp(otp, expirationTime);
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return customerOtp;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        long j = this.expirationTime;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 48 / 0;
        }
        return j;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.otp;
        }
        throw null;
    }

    public static /* synthetic */ CustomerOtp copy$default(CustomerOtp customerOtp, String str, long j, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 33;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            String str2 = customerOtp.otp;
            int i6 = i3 + 59;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = str2;
        }
        if ((i & 2) != 0) {
            j = customerOtp.expirationTime;
        }
        return customerOtp.copy(str, j);
    }
}
