package br.com.xpinc.mobile.commons.session.auth.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/auth/data/model/AccessToken;", "", "", "accessToken", "idToken", "refreshToken", "uniqueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/session/auth/data/model/AccessToken;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccessToken", "getIdToken", "getRefreshToken", "getUniqueId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccessToken {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String accessToken;
    private final String idToken;
    private final String refreshToken;
    private final String uniqueId;

    public AccessToken(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.accessToken = str;
        this.idToken = str2;
        this.refreshToken = str3;
        this.uniqueId = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.accessToken;
        String str2 = this.idToken;
        String str3 = this.refreshToken;
        String str4 = this.uniqueId;
        StringBuilder sb = new StringBuilder("AccessToken(accessToken=");
        sb.append(str);
        sb.append(", idToken=");
        sb.append(str2);
        sb.append(", refreshToken=");
        sb.append(str3);
        sb.append(", uniqueId=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        return i2 % 2 != 0 ? (((((this.accessToken.hashCode() >> 89) >>> this.idToken.hashCode()) + 6) % this.refreshToken.hashCode()) >>> 2) * this.uniqueId.hashCode() : (((((this.accessToken.hashCode() * 31) + this.idToken.hashCode()) * 31) + this.refreshToken.hashCode()) * 31) + this.uniqueId.hashCode();
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
        return str;
    }

    public final String getRefreshToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.refreshToken;
        }
        throw null;
    }

    public final String getIdToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.idToken;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccessToken() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.accessToken;
            int i4 = 53 / 0;
        } else {
            str = this.accessToken;
        }
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) other;
        if (!Intrinsics.areEqual(this.accessToken, accessToken.accessToken)) {
            int i3 = ColorUtils + 117;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 57;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.idToken, accessToken.idToken)) {
            if (Intrinsics.areEqual(this.refreshToken, accessToken.refreshToken)) {
                return Intrinsics.areEqual(this.uniqueId, accessToken.uniqueId);
            }
            int i7 = IsEnabledMessageCompanion + 79;
            ColorUtils = i7 % 128;
            return i7 % 2 != 0;
        }
        int i8 = ColorUtils + 57;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 2 / 0;
        }
        return false;
    }

    public final AccessToken copy(String accessToken, String idToken, String refreshToken, String uniqueId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accessToken, "");
        Intrinsics.checkNotNullParameter(idToken, "");
        Intrinsics.checkNotNullParameter(refreshToken, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        AccessToken accessToken2 = new AccessToken(accessToken, idToken, refreshToken, uniqueId);
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return accessToken2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.uniqueId;
        }
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.refreshToken;
            int i4 = 38 / 0;
        } else {
            str = this.refreshToken;
        }
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 94 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.idToken;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accessToken;
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AccessToken copy$default(AccessToken accessToken, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 37;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 7;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = accessToken.accessToken;
            if (i7 == 0) {
                int i8 = 44 / 0;
            }
        }
        if ((i & 2) != 0) {
            str2 = accessToken.idToken;
        }
        if ((i & 4) != 0) {
            str3 = accessToken.refreshToken;
            int i9 = IsEnabledMessageCompanion + 19;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        }
        if ((i & 8) != 0) {
            int i11 = IsEnabledMessageCompanion + 5;
            ColorUtils = i11 % 128;
            if (i11 % 2 != 0) {
                String str5 = accessToken.uniqueId;
                throw null;
            }
            str4 = accessToken.uniqueId;
        }
        return accessToken.copy(str, str2, str3, str4);
    }
}
