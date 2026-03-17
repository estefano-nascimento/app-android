package br.com.xpinc.xp.local.auth.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/AuthenticateResult;", "", "", FirebaseAnalytics.Param.SUCCESS, "", "", "restored", "<init>", "(ZLjava/util/Map;)V", "component1", "()Z", "component2", "()Ljava/util/Map;", "copy", "(ZLjava/util/Map;)Lbr/com/xpinc/xp/local/auth/model/AuthenticateResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getRestored", "Z", "getSuccess"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AuthenticateResult {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @SerializedName("restored")
    private final Map<String, String> restored;

    @SerializedName(FirebaseAnalytics.Param.SUCCESS)
    private final boolean success;

    public AuthenticateResult(boolean z, Map<String, String> map) {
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
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.success;
        ?? r1 = z;
        if (z) {
            int i5 = i3 + 59;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            r1 = 1;
        }
        return (r1 * 31) + this.restored.hashCode();
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.success;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Map<String, String> getRestored() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.restored;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (other instanceof AuthenticateResult) {
            AuthenticateResult authenticateResult = (AuthenticateResult) other;
            return this.success == authenticateResult.success && Intrinsics.areEqual(this.restored, authenticateResult.restored);
        }
        int i4 = i3 + 45;
        FlutterError = i4 % 128;
        return i4 % 2 == 0;
    }

    public final AuthenticateResult copy(boolean success, Map<String, String> restored) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(restored, "");
        AuthenticateResult authenticateResult = new AuthenticateResult(success, restored);
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return authenticateResult;
    }

    public final Map<String, String> component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Map<String, String> map = this.restored;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthenticateResult copy$default(AuthenticateResult authenticateResult, boolean z, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            z = authenticateResult.success;
            int i5 = i3 + 123;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = FlutterError + 113;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            map = authenticateResult.restored;
        }
        return authenticateResult.copy(z, map);
    }
}
