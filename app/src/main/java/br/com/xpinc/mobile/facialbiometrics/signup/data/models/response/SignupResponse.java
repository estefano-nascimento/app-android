package br.com.xpinc.mobile.facialbiometrics.signup.data.models.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/response/SignupResponse;", "", "", FirebaseAnalytics.Param.SUCCESS, "", "scanResultBlob", "wasProcessed", "<init>", "(ZLjava/lang/String;Z)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "copy", "(ZLjava/lang/String;Z)Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/response/SignupResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "getSuccess", "Ljava/lang/String;", "getScanResultBlob", "getWasProcessed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SignupResponse {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String scanResultBlob;
    private final boolean success;
    private final boolean wasProcessed;

    public SignupResponse(boolean z, String str, boolean z2) {
        this.success = z;
        this.scanResultBlob = str;
        this.wasProcessed = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        String str = this.scanResultBlob;
        boolean z2 = this.wasProcessed;
        StringBuilder sb = new StringBuilder("SignupResponse(success=");
        sb.append(z);
        sb.append(", scanResultBlob=");
        sb.append(str);
        sb.append(", wasProcessed=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.success);
        String str = this.scanResultBlob;
        if (str == null) {
            int i4 = ColorUtilsCompanion + 43;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iM * 31) + iHashCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.wasProcessed);
    }

    public final boolean getWasProcessed() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.wasProcessed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getSuccess() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.success;
            int i4 = 50 / 0;
        } else {
            z = this.success;
        }
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
        return z;
    }

    public final String getScanResultBlob() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.scanResultBlob;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 17;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SignupResponse)) {
            int i4 = FlutterError + 75;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        SignupResponse signupResponse = (SignupResponse) other;
        if (this.success != signupResponse.success) {
            return false;
        }
        if (!Intrinsics.areEqual(this.scanResultBlob, signupResponse.scanResultBlob)) {
            int i5 = FlutterError + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.wasProcessed == signupResponse.wasProcessed) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 17;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final SignupResponse copy(boolean success, String scanResultBlob, boolean wasProcessed) {
        int i = 2 % 2;
        SignupResponse signupResponse = new SignupResponse(success, scanResultBlob, wasProcessed);
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return signupResponse;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.wasProcessed;
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.scanResultBlob;
        int i4 = i3 + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        int i5 = i2 + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return z;
    }

    public static /* synthetic */ SignupResponse copy$default(SignupResponse signupResponse, boolean z, String str, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            z = signupResponse.success;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = signupResponse.scanResultBlob;
        }
        if ((i & 4) != 0) {
            z2 = signupResponse.wasProcessed;
        }
        return signupResponse.copy(z, str, z2);
    }
}
