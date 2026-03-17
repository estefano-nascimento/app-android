package br.com.xpinc.commons.biometric.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u0014\b\u0003\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/biometric/model/AuthenticateResult;", "", "", FirebaseAnalytics.Param.SUCCESS, "", "", "restored", "<init>", "(ZLjava/util/Map;)V", "component1", "()Z", "component2", "()Ljava/util/Map;", "copy", "(ZLjava/util/Map;)Lbr/com/xpinc/commons/biometric/model/AuthenticateResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Z", "getSuccess", "Ljava/util/Map;", "getRestored"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AuthenticateResult {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Map<String, String> restored;
    private final boolean success;

    public AuthenticateResult(@Json(name = FirebaseAnalytics.Param.SUCCESS) boolean z, @Json(name = "restored") Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.success = z;
        this.restored = map;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        Map<String, String> map = this.restored;
        StringBuilder sb = new StringBuilder("AuthenticateResult(success=");
        sb.append(z);
        sb.append(", restored=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.success) * 31) + this.restored.hashCode();
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return iM;
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.success;
        int i4 = i3 + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final Map<String, String> getRestored() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Map<String, String> map = this.restored;
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return map;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 125;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof AuthenticateResult)) {
            return false;
        }
        AuthenticateResult authenticateResult = (AuthenticateResult) other;
        if (this.success != authenticateResult.success) {
            int i6 = i3 + 93;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.restored, authenticateResult.restored)) {
            return true;
        }
        int i7 = IsEnabledMessage;
        int i8 = i7 + 83;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i7 + 63;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final AuthenticateResult copy(@Json(name = FirebaseAnalytics.Param.SUCCESS) boolean success, @Json(name = "restored") Map<String, String> restored) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(restored, "");
        AuthenticateResult authenticateResult = new AuthenticateResult(success, restored);
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return authenticateResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Map<String, String> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.restored;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthenticateResult copy$default(AuthenticateResult authenticateResult, boolean z, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            boolean z2 = authenticateResult.success;
            int i6 = i3 + 91;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            z = z2;
        }
        if ((i & 2) != 0) {
            map = authenticateResult.restored;
        }
        AuthenticateResult authenticateResultCopy = authenticateResult.copy(z, map);
        int i8 = FlutterError + 79;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return authenticateResultCopy;
    }
}
