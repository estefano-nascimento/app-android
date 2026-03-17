package br.com.xpinc.xp.local.auth.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/RegisterResult;", "", "", FirebaseAnalytics.Param.SUCCESS, "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/xp/local/auth/model/RegisterResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getSuccess"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RegisterResult {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @SerializedName(FirebaseAnalytics.Param.SUCCESS)
    private final boolean success;

    public RegisterResult(boolean z) {
        this.success = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        StringBuilder sb = new StringBuilder("RegisterResult(success=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        boolean z2 = !z ? 1 : 0;
        ?? r2 = z;
        if (z2 != 1) {
            int i5 = i2 + 31;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            r2 = 1;
        }
        int i7 = ColorUtils + 69;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            return r2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 33;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof RegisterResult)) {
            return false;
        }
        if (this.success == ((RegisterResult) other).success) {
            return true;
        }
        int i8 = i2 + 47;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final RegisterResult copy(boolean success) {
        int i = 2 % 2;
        RegisterResult registerResult = new RegisterResult(success);
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return registerResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ RegisterResult copy$default(RegisterResult registerResult, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 67;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 115;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            z = registerResult.success;
        }
        return registerResult.copy(z);
    }
}
