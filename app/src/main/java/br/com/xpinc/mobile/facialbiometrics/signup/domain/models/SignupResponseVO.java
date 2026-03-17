package br.com.xpinc.mobile.facialbiometrics.signup.domain.models;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/SignupResponseVO;", "", "", FirebaseAnalytics.Param.SUCCESS, "", "scanResultBlob", "wasProcessed", "<init>", "(ZLjava/lang/String;Z)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "copy", "(ZLjava/lang/String;Z)Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/SignupResponseVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "getSuccess", "Ljava/lang/String;", "getScanResultBlob", "getWasProcessed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SignupResponseVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String scanResultBlob;
    private final boolean success;
    private final boolean wasProcessed;

    public SignupResponseVO(boolean z, String str, boolean z2) {
        this.success = z;
        this.scanResultBlob = str;
        this.wasProcessed = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        String str = this.scanResultBlob;
        boolean z2 = this.wasProcessed;
        StringBuilder sb = new StringBuilder("SignupResponseVO(success=");
        sb.append(z);
        sb.append(", scanResultBlob=");
        sb.append(str);
        sb.append(", wasProcessed=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.success);
        String str = this.scanResultBlob;
        if (str == null) {
            i = 0;
        } else {
            int iHashCode = str.hashCode();
            int i5 = ColorUtilsCompanion + 103;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode;
        }
        return (((iM * 31) + i) * 31) + UByte$$ExternalSyntheticBackport0.m(this.wasProcessed);
    }

    public final boolean getWasProcessed() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.wasProcessed;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.success;
        int i4 = i3 + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String getScanResultBlob() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.scanResultBlob;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 81;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            boolean z = i2 % 2 != 0;
            int i4 = i3 + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!(other instanceof SignupResponseVO)) {
            int i6 = ColorUtilsCompanion + 7;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        SignupResponseVO signupResponseVO = (SignupResponseVO) other;
        if (this.success != signupResponseVO.success) {
            int i8 = ColorUtilsCompanion + 33;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.scanResultBlob, signupResponseVO.scanResultBlob) || this.wasProcessed != signupResponseVO.wasProcessed) {
            return false;
        }
        int i10 = ColorUtilsCompanion + 3;
        FlutterError = i10 % 128;
        if (i10 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SignupResponseVO copy(boolean success, String scanResultBlob, boolean wasProcessed) {
        int i = 2 % 2;
        SignupResponseVO signupResponseVO = new SignupResponseVO(success, scanResultBlob, wasProcessed);
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return signupResponseVO;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.wasProcessed;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.scanResultBlob;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return str;
    }

    public final boolean component1() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.success;
            int i4 = 78 / 0;
        } else {
            z = this.success;
        }
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public static /* synthetic */ SignupResponseVO copy$default(SignupResponseVO signupResponseVO, boolean z, String str, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 87;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            z = signupResponseVO.success;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 53;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = signupResponseVO.scanResultBlob;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 115;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                z2 = signupResponseVO.wasProcessed;
                int i8 = 67 / 0;
            } else {
                z2 = signupResponseVO.wasProcessed;
            }
        }
        return signupResponseVO.copy(z, str, z2);
    }
}
