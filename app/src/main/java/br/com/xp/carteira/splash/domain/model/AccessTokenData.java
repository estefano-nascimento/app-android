package br.com.xp.carteira.splash.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.android.gms.common.Scopes;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b#\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/AccessTokenData;", "", "", "legacyToken", "loginProfileType", "Lbr/com/xp/carteira/splash/domain/model/UserProfile;", Scopes.PROFILE, "hashIdentifier", "", "expiration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/carteira/splash/domain/model/UserProfile;Ljava/lang/String;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xp/carteira/splash/domain/model/UserProfile;", "component4", "component5", "()Ljava/lang/Long;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/carteira/splash/domain/model/UserProfile;Ljava/lang/String;Ljava/lang/Long;)Lbr/com/xp/carteira/splash/domain/model/AccessTokenData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLegacyToken", "getLoginProfileType", "Lbr/com/xp/carteira/splash/domain/model/UserProfile;", "getProfile", "getHashIdentifier", "Ljava/lang/Long;", "getExpiration"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccessTokenData {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Long expiration;
    private final String hashIdentifier;
    private final String legacyToken;
    private final String loginProfileType;
    private final UserProfile profile;

    public AccessTokenData(@Json(name = "https://xpi:com:br/continuation_token") String str, @Json(name = "https://xpi:com:br/loginprofile") String str2, @Json(name = "https://xpi:com:br/profile") UserProfile userProfile, @Json(name = "https://xpi:com:br/id_hash") String str3, @Json(name = "exp") Long l) {
        this.legacyToken = str;
        this.loginProfileType = str2;
        this.profile = userProfile;
        this.hashIdentifier = str3;
        this.expiration = l;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AccessTokenData(String str, String str2, UserProfile userProfile, String str3, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 71;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str2 = null;
        }
        this(str, str2, userProfile, str3, l);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.legacyToken;
        String str2 = this.loginProfileType;
        UserProfile userProfile = this.profile;
        String str3 = this.hashIdentifier;
        Long l = this.expiration;
        StringBuilder sb = new StringBuilder("AccessTokenData(legacyToken=");
        sb.append(str);
        sb.append(", loginProfileType=");
        sb.append(str2);
        sb.append(", profile=");
        sb.append(userProfile);
        sb.append(", hashIdentifier=");
        sb.append(str3);
        sb.append(", expiration=");
        sb.append(l);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.legacyToken;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.loginProfileType;
        if (str2 == null) {
            int i2 = ColorUtilsCompanion + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        UserProfile userProfile = this.profile;
        if (userProfile == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = userProfile.hashCode();
            int i4 = ColorUtilsCompanion + 103;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        String str3 = this.hashIdentifier;
        if (str3 == null) {
            int i6 = ColorUtilsCompanion + 3;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        Long l = this.expiration;
        return (((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (l != null ? l.hashCode() : 0);
    }

    public final UserProfile getProfile() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        UserProfile userProfile = this.profile;
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        return userProfile;
    }

    public final String getLoginProfileType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.loginProfileType;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getLegacyToken() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.legacyToken;
        }
        throw null;
    }

    public final String getHashIdentifier() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.hashIdentifier;
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return str;
    }

    public final Long getExpiration() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.expiration;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessTokenData)) {
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 59 / 0;
            }
            return false;
        }
        AccessTokenData accessTokenData = (AccessTokenData) other;
        if (!Intrinsics.areEqual(this.legacyToken, accessTokenData.legacyToken) || !Intrinsics.areEqual(this.loginProfileType, accessTokenData.loginProfileType)) {
            return false;
        }
        if (Intrinsics.areEqual(this.profile, accessTokenData.profile)) {
            return Intrinsics.areEqual(this.hashIdentifier, accessTokenData.hashIdentifier) && Intrinsics.areEqual(this.expiration, accessTokenData.expiration);
        }
        int i4 = ColorUtilsCompanion + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final AccessTokenData copy(@Json(name = "https://xpi:com:br/continuation_token") String legacyToken, @Json(name = "https://xpi:com:br/loginprofile") String loginProfileType, @Json(name = "https://xpi:com:br/profile") UserProfile profile, @Json(name = "https://xpi:com:br/id_hash") String hashIdentifier, @Json(name = "exp") Long expiration) {
        int i = 2 % 2;
        AccessTokenData accessTokenData = new AccessTokenData(legacyToken, loginProfileType, profile, hashIdentifier, expiration);
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return accessTokenData;
    }

    public final Long component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Long l = this.expiration;
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
        return l;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.hashIdentifier;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final UserProfile component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        UserProfile userProfile = this.profile;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
        return userProfile;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.loginProfileType;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.legacyToken;
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AccessTokenData copy$default(AccessTokenData accessTokenData, String str, String str2, UserProfile userProfile, String str3, Long l, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = accessTokenData.legacyToken;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = accessTokenData.loginProfileType;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            userProfile = accessTokenData.profile;
        }
        UserProfile userProfile2 = userProfile;
        if ((i & 8) != 0) {
            str3 = accessTokenData.hashIdentifier;
            int i7 = FlutterError + 115;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            int i9 = FlutterError + 25;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            l = accessTokenData.expiration;
            if (i10 == 0) {
                int i11 = 16 / 0;
            }
        }
        return accessTokenData.copy(str4, str5, userProfile2, str6, l);
    }
}
