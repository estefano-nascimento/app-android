package br.com.xp.carteira.splash.domain.model;

import com.google.android.gms.common.Scopes;
import com.squareup.moshi.Json;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B+\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\n"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/IdTokenData;", "", "", Scopes.EMAIL, "givenName", "familyName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getEmail", "()Ljava/lang/String;", "getGivenName", "getFamilyName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class IdTokenData {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String email;
    private final String familyName;
    private final String givenName;

    public IdTokenData(@Json(name = Scopes.EMAIL) String str, @Json(name = "given_name") String str2, @Json(name = "family_name") String str3) {
        this.email = str;
        this.givenName = str2;
        this.familyName = str3;
    }

    public String getGivenName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.givenName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public String getFamilyName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.familyName;
        int i5 = i3 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public String getEmail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.email;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
