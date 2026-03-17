package br.com.xp.carteira.splash.domain.model;

import android.util.Base64;
import br.com.xp.carteira.splash.data.utils.TokenUtils;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import com.dynatrace.android.agent.Global;
import com.squareup.moshi.Moshi;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015JF\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0015"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/LoginResponse;", "", "", "accessToken", "idToken", "refreshToken", "seed", "uniqueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/squareup/moshi/Moshi;", "moshi", "Lbr/com/xpinc/mobile/commons/flavor/Flavor;", "flavor", "Lbr/com/xp/carteira/splash/domain/model/IdTokenData;", "getIdTokenData", "(Lcom/squareup/moshi/Moshi;Lbr/com/xpinc/mobile/commons/flavor/Flavor;)Lbr/com/xp/carteira/splash/domain/model/IdTokenData;", "Lbr/com/xp/carteira/splash/domain/model/AccessTokenData;", "getAccessTokenData", "(Lcom/squareup/moshi/Moshi;)Lbr/com/xp/carteira/splash/domain/model/AccessTokenData;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/carteira/splash/domain/model/LoginResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccessToken", "getIdToken", "getRefreshToken", "getSeed", "getUniqueId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LoginResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String accessToken;
    private final String idToken;
    private final String refreshToken;
    private final String seed;
    private final String uniqueId;

    public LoginResponse(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.accessToken = str;
        this.idToken = str2;
        this.refreshToken = str3;
        this.seed = str4;
        this.uniqueId = str5;
    }

    public final IdTokenData getIdTokenData(Moshi moshi, Flavor flavor) {
        IdTokenData idTokenData;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(flavor, "");
        Object objFromJson = null;
        if (flavor == Flavor.WakelockPlusApi) {
            int i2 = IsEnabledMessageCompanion + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            TokenUtils tokenUtils = TokenUtils.INSTANCE;
            List listSplit$default = StringsKt.split$default((CharSequence) this.idToken, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 1) {
                byte[] bArrDecode = Base64.decode(StringsKt.replace$default(StringsKt.replace$default((String) listSplit$default.get(1), Global.HYPHEN, "+", false, 4, (Object) null), Global.UNDERSCORE, "/", false, 4, (Object) null), 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
                objFromJson = moshi.adapter(PjTokenData.class).fromJson(new String(bArrDecode, Charsets.UTF_8));
            }
            idTokenData = (IdTokenData) objFromJson;
        } else {
            TokenUtils tokenUtils2 = TokenUtils.INSTANCE;
            List listSplit$default2 = StringsKt.split$default((CharSequence) this.idToken, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() > 1) {
                byte[] bArrDecode2 = Base64.decode(StringsKt.replace$default(StringsKt.replace$default((String) listSplit$default2.get(1), Global.HYPHEN, "+", false, 4, (Object) null), Global.UNDERSCORE, "/", false, 4, (Object) null), 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode2, "");
                objFromJson = moshi.adapter(PfTokenData.class).fromJson(new String(bArrDecode2, Charsets.UTF_8));
            }
            idTokenData = (IdTokenData) objFromJson;
        }
        int i4 = FlutterError + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return idTokenData;
    }

    public final AccessTokenData getAccessTokenData(Moshi moshi) throws IOException {
        Object objFromJson;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(moshi, "");
        TokenUtils tokenUtils = TokenUtils.INSTANCE;
        List listSplit$default = StringsKt.split$default((CharSequence) this.accessToken, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() > 1) {
            byte[] bArrDecode = Base64.decode(StringsKt.replace$default(StringsKt.replace$default((String) listSplit$default.get(1), Global.HYPHEN, "+", false, 4, (Object) null), Global.UNDERSCORE, "/", false, 4, (Object) null), 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
            objFromJson = moshi.adapter(AccessTokenData.class).fromJson(new String(bArrDecode, Charsets.UTF_8));
            int i2 = FlutterError + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        } else {
            objFromJson = null;
        }
        AccessTokenData accessTokenData = (AccessTokenData) objFromJson;
        int i4 = IsEnabledMessageCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return accessTokenData;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.accessToken;
        String str2 = this.idToken;
        String str3 = this.refreshToken;
        String str4 = this.seed;
        String str5 = this.uniqueId;
        StringBuilder sb = new StringBuilder("LoginResponse(accessToken=");
        sb.append(str);
        sb.append(", idToken=");
        sb.append(str2);
        sb.append(", refreshToken=");
        sb.append(str3);
        sb.append(", seed=");
        sb.append(str4);
        sb.append(", uniqueId=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r1 r3 r4 r5
      0x003e: PHI (r1v16 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[PHI: r1 r3 r4
      0x003c: PHI (r1v6 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.splash.domain.model.LoginResponse.FlutterError
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xp.carteira.splash.domain.model.LoginResponse.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L26
            java.lang.String r1 = r8.accessToken
            int r1 = r1.hashCode()
            java.lang.String r3 = r8.idToken
            int r3 = r3.hashCode()
            java.lang.String r4 = r8.refreshToken
            int r4 = r4.hashCode()
            java.lang.String r5 = r8.seed
            if (r5 != 0) goto L3e
            goto L3c
        L26:
            java.lang.String r1 = r8.accessToken
            int r1 = r1.hashCode()
            java.lang.String r3 = r8.idToken
            int r3 = r3.hashCode()
            java.lang.String r4 = r8.refreshToken
            int r4 = r4.hashCode()
            java.lang.String r5 = r8.seed
            if (r5 != 0) goto L3e
        L3c:
            r5 = r2
            goto L42
        L3e:
            int r5 = r5.hashCode()
        L42:
            java.lang.String r6 = r8.uniqueId
            if (r6 == 0) goto L53
            int r2 = r6.hashCode()
            int r6 = br.com.xp.carteira.splash.domain.model.LoginResponse.FlutterError
            int r6 = r6 + 97
            int r7 = r6 % 128
            br.com.xp.carteira.splash.domain.model.LoginResponse.IsEnabledMessageCompanion = r7
            int r6 = r6 % r0
        L53:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.domain.model.LoginResponse.hashCode():int");
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSeed() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.seed;
        }
        throw null;
    }

    public final String getRefreshToken() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.refreshToken;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIdToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.idToken;
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getAccessToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accessToken;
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
        if (!(other instanceof LoginResponse)) {
            return false;
        }
        LoginResponse loginResponse = (LoginResponse) other;
        if (!Intrinsics.areEqual(this.accessToken, loginResponse.accessToken) || !Intrinsics.areEqual(this.idToken, loginResponse.idToken)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.refreshToken, loginResponse.refreshToken)) {
            int i2 = FlutterError + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.seed, loginResponse.seed)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.uniqueId, loginResponse.uniqueId)) {
            int i4 = IsEnabledMessageCompanion + 29;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        int i5 = IsEnabledMessageCompanion + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public final LoginResponse copy(String accessToken, String idToken, String refreshToken, String seed, String uniqueId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accessToken, "");
        Intrinsics.checkNotNullParameter(idToken, "");
        Intrinsics.checkNotNullParameter(refreshToken, "");
        LoginResponse loginResponse = new LoginResponse(accessToken, idToken, refreshToken, seed, uniqueId);
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 99 / 0;
        }
        return loginResponse;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.seed;
            int i4 = 81 / 0;
        } else {
            str = this.seed;
        }
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.refreshToken;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.idToken;
            int i4 = 23 / 0;
        } else {
            str = this.idToken;
        }
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accessToken;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return str;
    }

    public static /* synthetic */ LoginResponse copy$default(LoginResponse loginResponse, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = loginResponse.accessToken;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = loginResponse.idToken;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i3 = FlutterError + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str3 = loginResponse.refreshToken;
            if (i4 != 0) {
                int i5 = 14 / 0;
            }
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = loginResponse.seed;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            int i6 = FlutterError + 107;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str5 = loginResponse.uniqueId;
            if (i7 != 0) {
                int i8 = 20 / 0;
            }
        }
        return loginResponse.copy(str6, str7, str8, str9, str5);
    }
}
