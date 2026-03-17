package br.com.xpinc.xp.local.auth.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/IsRegisteredResult;", "", "", "registered", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/xp/local/auth/model/IsRegisteredResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getRegistered"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IsRegisteredResult {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @SerializedName("registered")
    private final boolean registered;

    public IsRegisteredResult(boolean z) {
        this.registered = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.registered;
        StringBuilder sb = new StringBuilder("IsRegisteredResult(registered=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.registered;
        if (!z) {
            return z ? 1 : 0;
        }
        int i4 = i3 + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return 1;
    }

    public final boolean getRegistered() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.registered;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof IsRegisteredResult)) {
            int i2 = ColorUtils + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.registered != ((IsRegisteredResult) other).registered) {
            return false;
        }
        int i4 = ColorUtilsCompanion + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return true;
    }

    public final IsRegisteredResult copy(boolean registered) {
        int i = 2 % 2;
        IsRegisteredResult isRegisteredResult = new IsRegisteredResult(registered);
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return isRegisteredResult;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.registered;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return z;
    }

    public static /* synthetic */ IsRegisteredResult copy$default(IsRegisteredResult isRegisteredResult, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 67;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i & 1;
        if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
            int i6 = i4 + 43;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                boolean z2 = isRegisteredResult.registered;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z = isRegisteredResult.registered;
        }
        IsRegisteredResult isRegisteredResultCopy = isRegisteredResult.copy(z);
        int i7 = ColorUtils + 39;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return isRegisteredResultCopy;
    }
}
