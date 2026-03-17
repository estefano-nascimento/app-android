package br.com.xpinc.commons.biometric.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/commons/biometric/model/UnregisterResult;", "", "", FirebaseAnalytics.Param.SUCCESS, "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/commons/biometric/model/UnregisterResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getSuccess"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UnregisterResult {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final boolean success;

    public UnregisterResult(@Json(name = FirebaseAnalytics.Param.SUCCESS) boolean z) {
        this.success = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        StringBuilder sb = new StringBuilder("UnregisterResult(success=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.success);
        int i4 = FlutterError + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return iM;
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.success;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof UnregisterResult)) {
            return false;
        }
        if (this.success == ((UnregisterResult) other).success) {
            return true;
        }
        int i4 = IsEnabledMessage + 13;
        FlutterError = i4 % 128;
        return i4 % 2 == 0;
    }

    public final UnregisterResult copy(@Json(name = FirebaseAnalytics.Param.SUCCESS) boolean success) {
        int i = 2 % 2;
        UnregisterResult unregisterResult = new UnregisterResult(success);
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return unregisterResult;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.success;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ UnregisterResult copy$default(UnregisterResult unregisterResult, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 29;
        FlutterError = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
            z = unregisterResult.success;
            int i6 = i3 + 101;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return unregisterResult.copy(z);
    }
}
