package br.com.xpinc.login.tokenlegacy.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenActivationRequest;", "", "", "otpCode", "stamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenActivationRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOtpCode", "getStamp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TokenActivationRequest {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String otpCode;
    private final String stamp;

    public TokenActivationRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.otpCode = str;
        this.stamp = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.otpCode;
        String str2 = this.stamp;
        StringBuilder sb = new StringBuilder("TokenActivationRequest(otpCode=");
        sb.append(str);
        sb.append(", stamp=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.otpCode.hashCode();
        String str = this.stamp;
        int iHashCode2 = (iHashCode * 31) + (str == null ? 0 : str.hashCode());
        int i4 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode2;
    }

    public final String getStamp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.stamp;
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOtpCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otpCode;
        int i5 = i2 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenActivationRequest)) {
            int i2 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i2 % 128;
            return !(i2 % 2 == 0);
        }
        TokenActivationRequest tokenActivationRequest = (TokenActivationRequest) other;
        if (!Intrinsics.areEqual(this.otpCode, tokenActivationRequest.otpCode)) {
            return false;
        }
        if (Intrinsics.areEqual(this.stamp, tokenActivationRequest.stamp)) {
            return true;
        }
        int i3 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 40 / 0;
        }
        return false;
    }

    public final TokenActivationRequest copy(String otpCode, String stamp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otpCode, "");
        TokenActivationRequest tokenActivationRequest = new TokenActivationRequest(otpCode, stamp);
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return tokenActivationRequest;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.stamp;
            int i4 = 53 / 0;
        } else {
            str = this.stamp;
        }
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.otpCode;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TokenActivationRequest copy$default(TokenActivationRequest tokenActivationRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = tokenActivationRequest.otpCode;
                int i4 = 43 / 0;
            } else {
                str = tokenActivationRequest.otpCode;
            }
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = tokenActivationRequest.stamp;
        }
        return tokenActivationRequest.copy(str, str2);
    }
}
