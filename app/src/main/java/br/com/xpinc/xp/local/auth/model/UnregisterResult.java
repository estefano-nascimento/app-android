package br.com.xpinc.xp.local.auth.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/UnregisterResult;", "", "", FirebaseAnalytics.Param.SUCCESS, "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/xp/local/auth/model/UnregisterResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getSuccess"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UnregisterResult {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @SerializedName(FirebaseAnalytics.Param.SUCCESS)
    private final boolean success;

    public UnregisterResult(boolean z) {
        this.success = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        StringBuilder sb = new StringBuilder("UnregisterResult(success=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final int hashCode() {
        int i = 2 % 2;
        boolean z = this.success;
        boolean z2 = !z ? 1 : 0;
        ?? r1 = z;
        if (z2 == 0) {
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            r1 = 1;
        }
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return r1;
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.success;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i5 = i4 + 47;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 45 / 0;
            }
            return true;
        }
        if (!(other instanceof UnregisterResult)) {
            int i7 = i2 + 37;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.success == ((UnregisterResult) other).success) {
            return true;
        }
        int i9 = i2 + 97;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final UnregisterResult copy(boolean success) {
        int i = 2 % 2;
        UnregisterResult unregisterResult = new UnregisterResult(success);
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return unregisterResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.success;
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public static /* synthetic */ UnregisterResult copy$default(UnregisterResult unregisterResult, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            z = unregisterResult.success;
        }
        UnregisterResult unregisterResultCopy = unregisterResult.copy(z);
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unregisterResultCopy;
        }
        throw null;
    }
}
