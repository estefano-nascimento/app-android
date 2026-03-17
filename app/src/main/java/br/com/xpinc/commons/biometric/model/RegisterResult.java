package br.com.xpinc.commons.biometric.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/commons/biometric/model/RegisterResult;", "", "", FirebaseAnalytics.Param.SUCCESS, "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/commons/biometric/model/RegisterResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getSuccess"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RegisterResult {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final boolean success;

    public RegisterResult(@Json(name = FirebaseAnalytics.Param.SUCCESS) boolean z) {
        this.success = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        StringBuilder sb = new StringBuilder("RegisterResult(success=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 46 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.success);
        int i4 = FlutterError + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 77;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (other instanceof RegisterResult) {
            return this.success == ((RegisterResult) other).success;
        }
        int i3 = FlutterError + 25;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 27;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 93 / 0;
        }
        return false;
    }

    public final RegisterResult copy(@Json(name = FirebaseAnalytics.Param.SUCCESS) boolean success) {
        int i = 2 % 2;
        RegisterResult registerResult = new RegisterResult(success);
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return registerResult;
        }
        throw null;
    }

    public final boolean component1() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            z = this.success;
            int i4 = 67 / 0;
        } else {
            z = this.success;
        }
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ RegisterResult copy$default(RegisterResult registerResult, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            int i5 = i3 + 85;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            boolean z2 = registerResult.success;
            int i8 = i6 + 101;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            z = z2;
        }
        return registerResult.copy(z);
    }
}
