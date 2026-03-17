package br.com.xp.carteira.splash.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.android.gms.common.Scopes;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJD\u0010\u0011\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b!\u0010\u000e"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/PfTokenData;", "Lbr/com/xp/carteira/splash/domain/model/IdTokenData;", "", "Lbr/com/xp/carteira/splash/domain/model/PersonalAccount;", "accounts", "", Scopes.EMAIL, "givenName", "familyName", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/carteira/splash/domain/model/PfTokenData;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getAccounts", "Ljava/lang/String;", "getEmail", "getGivenName", "getFamilyName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PfTokenData extends IdTokenData {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final List<PersonalAccount> accounts;
    private final String email;
    private final String familyName;
    private final String givenName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PfTokenData(@Json(name = "https://xpi:com:br/accounts") List<PersonalAccount> list, @Json(name = Scopes.EMAIL) String str, @Json(name = "given_name") String str2, @Json(name = "family_name") String str3) {
        super(str, str2, str3);
        Intrinsics.checkNotNullParameter(list, "");
        this.accounts = list;
        this.email = str;
        this.givenName = str2;
        this.familyName = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        List<PersonalAccount> list = this.accounts;
        String str = this.email;
        String str2 = this.givenName;
        String str3 = this.familyName;
        StringBuilder sb = new StringBuilder("PfTokenData(accounts=");
        sb.append(list);
        sb.append(", email=");
        sb.append(str);
        sb.append(", givenName=");
        sb.append(str2);
        sb.append(", familyName=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[PHI: r1 r3 r4
      0x0028: PHI (r1v14 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r4v8 int) = (r4v0 int), (r4v9 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r1 r4
      0x0026: PHI (r1v6 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r4v1 int) = (r4v0 int), (r4v9 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.splash.domain.model.PfTokenData.FlutterError
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xp.carteira.splash.domain.model.PfTokenData.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L1b
            java.util.List<br.com.xp.carteira.splash.domain.model.PersonalAccount> r1 = r7.accounts
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.email
            r4 = 1
            if (r3 != 0) goto L28
            goto L26
        L1b:
            java.util.List<br.com.xp.carteira.splash.domain.model.PersonalAccount> r1 = r7.accounts
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.email
            r4 = r2
            if (r3 != 0) goto L28
        L26:
            r3 = r2
            goto L2c
        L28:
            int r3 = r3.hashCode()
        L2c:
            java.lang.String r5 = r7.givenName
            if (r5 != 0) goto L31
            goto L35
        L31:
            int r2 = r5.hashCode()
        L35:
            java.lang.String r5 = r7.familyName
            if (r5 == 0) goto L46
            int r4 = br.com.xp.carteira.splash.domain.model.PfTokenData.FlutterError
            int r4 = r4 + 13
            int r6 = r4 % 128
            br.com.xp.carteira.splash.domain.model.PfTokenData.ColorUtils = r6
            int r4 = r4 % r0
            int r4 = r5.hashCode()
        L46:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r4
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.splash.domain.model.PfTokenData.hashCode():int");
    }

    @Override // br.com.xp.carteira.splash.domain.model.IdTokenData
    public final String getGivenName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.givenName;
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.IdTokenData
    public final String getFamilyName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.familyName;
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.IdTokenData
    public final String getEmail() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.email;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<PersonalAccount> getAccounts() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accounts;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 19;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof PfTokenData)) {
            return false;
        }
        PfTokenData pfTokenData = (PfTokenData) other;
        if (!Intrinsics.areEqual(this.accounts, pfTokenData.accounts)) {
            return false;
        }
        if (Intrinsics.areEqual(this.email, pfTokenData.email)) {
            return Intrinsics.areEqual(this.givenName, pfTokenData.givenName) && Intrinsics.areEqual(this.familyName, pfTokenData.familyName);
        }
        int i7 = FlutterError + 29;
        ColorUtils = i7 % 128;
        return i7 % 2 == 0;
    }

    public final PfTokenData copy(@Json(name = "https://xpi:com:br/accounts") List<PersonalAccount> accounts, @Json(name = Scopes.EMAIL) String email, @Json(name = "given_name") String givenName, @Json(name = "family_name") String familyName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accounts, "");
        PfTokenData pfTokenData = new PfTokenData(accounts, email, givenName, familyName);
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pfTokenData;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.familyName;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.givenName;
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.email;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final List<PersonalAccount> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accounts;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PfTokenData copy$default(PfTokenData pfTokenData, List list, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = pfTokenData.accounts;
        }
        if ((i & 2) != 0) {
            str = pfTokenData.email;
        }
        if ((i & 4) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 75;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            String str4 = pfTokenData.givenName;
            int i6 = i3 + 93;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str2 = str4;
        }
        if ((i & 8) != 0) {
            str3 = pfTokenData.familyName;
        }
        return pfTokenData.copy(list, str, str2, str3);
    }
}
