package br.com.xp.carteira.splash.domain.model;

import com.google.android.gms.common.Scopes;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ>\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\n"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/PjTokenData;", "Lbr/com/xp/carteira/splash/domain/model/IdTokenData;", "", "accounts", Scopes.EMAIL, "givenName", "familyName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/carteira/splash/domain/model/PjTokenData;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccounts", "getEmail", "getGivenName", "getFamilyName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PjTokenData extends IdTokenData {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String accounts;
    private final String email;
    private final String familyName;
    private final String givenName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PjTokenData(@Json(name = "https://xpi:com:br/accounts") String str, @Json(name = Scopes.EMAIL) String str2, @Json(name = "given_name") String str3, @Json(name = "family_name") String str4) {
        super(str2, str3, str4);
        Intrinsics.checkNotNullParameter(str, "");
        this.accounts = str;
        this.email = str2;
        this.givenName = str3;
        this.familyName = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.accounts;
        String str2 = this.email;
        String str3 = this.givenName;
        String str4 = this.familyName;
        StringBuilder sb = new StringBuilder("PjTokenData(accounts=");
        sb.append(str);
        sb.append(", email=");
        sb.append(str2);
        sb.append(", givenName=");
        sb.append(str3);
        sb.append(", familyName=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.accounts.hashCode();
        String str = this.email;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.givenName;
        if (str2 == null) {
            int i3 = ColorUtilsCompanion + 103;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.familyName;
        if (str3 != null) {
            int i5 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                str3.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode4 = str3.hashCode();
        }
        return (((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4;
    }

    @Override // br.com.xp.carteira.splash.domain.model.IdTokenData
    public final String getGivenName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.givenName;
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.IdTokenData
    public final String getFamilyName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.familyName;
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
        return str;
    }

    @Override // br.com.xp.carteira.splash.domain.model.IdTokenData
    public final String getEmail() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.email;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccounts() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accounts;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 94 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PjTokenData)) {
            return false;
        }
        PjTokenData pjTokenData = (PjTokenData) other;
        if (!Intrinsics.areEqual(this.accounts, pjTokenData.accounts)) {
            int i3 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.email, pjTokenData.email)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.givenName, pjTokenData.givenName)) {
            int i5 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.familyName, pjTokenData.familyName)) {
            return false;
        }
        int i6 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final PjTokenData copy(@Json(name = "https://xpi:com:br/accounts") String accounts, @Json(name = Scopes.EMAIL) String email, @Json(name = "given_name") String givenName, @Json(name = "family_name") String familyName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accounts, "");
        PjTokenData pjTokenData = new PjTokenData(accounts, email, givenName, familyName);
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pjTokenData;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.familyName;
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.givenName;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.email;
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accounts;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PjTokenData copy$default(PjTokenData pjTokenData, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str5 = pjTokenData.accounts;
                throw null;
            }
            str = pjTokenData.accounts;
        }
        if ((i & 2) != 0) {
            str2 = pjTokenData.email;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str3 = pjTokenData.givenName;
        }
        if ((i & 8) != 0) {
            int i6 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                str4 = pjTokenData.familyName;
                int i7 = 20 / 0;
            } else {
                str4 = pjTokenData.familyName;
            }
        }
        return pjTokenData.copy(str, str2, str3, str4);
    }
}
