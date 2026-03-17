package br.com.xpinc.commons.shared.sse;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/shared/sse/SseLinkResponse;", "", "", "token", "expiration", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/shared/sse/SseLinkResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getToken", "getExpiration"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SseLinkResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String expiration;
    private final String token;

    public SseLinkResponse(@Json(name = "token") String str, @Json(name = "expiration") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.token = str;
        this.expiration = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.token;
        String str2 = this.expiration;
        StringBuilder sb = new StringBuilder("SseLinkResponse(token=");
        sb.append(str);
        sb.append(", expiration=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.token.hashCode() * 31) + this.expiration.hashCode();
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return iHashCode;
    }

    public final String getToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.token;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getExpiration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.expiration;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 109;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (other instanceof SseLinkResponse) {
            SseLinkResponse sseLinkResponse = (SseLinkResponse) other;
            return Intrinsics.areEqual(this.token, sseLinkResponse.token) && !(Intrinsics.areEqual(this.expiration, sseLinkResponse.expiration) ^ true);
        }
        int i6 = i2 + 59;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final SseLinkResponse copy(@Json(name = "token") String token, @Json(name = "expiration") String expiration) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(token, "");
        Intrinsics.checkNotNullParameter(expiration, "");
        SseLinkResponse sseLinkResponse = new SseLinkResponse(token, expiration);
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return sseLinkResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.expiration;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.token;
        }
        throw null;
    }

    public static /* synthetic */ SseLinkResponse copy$default(SseLinkResponse sseLinkResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = sseLinkResponse.token;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 41;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = sseLinkResponse.expiration;
        }
        return sseLinkResponse.copy(str, str2);
    }
}
