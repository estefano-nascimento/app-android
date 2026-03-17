package br.com.xp.carteira.splash.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/UserProfile;", "", "", "userLogin", "", "accountCode", "profileName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "copy", "(Ljava/lang/String;ILjava/lang/String;)Lbr/com/xp/carteira/splash/domain/model/UserProfile;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getUserLogin", "I", "getAccountCode", "getProfileName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserProfile {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final int accountCode;
    private final String profileName;
    private final String userLogin;

    public UserProfile(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.userLogin = str;
        this.accountCode = i;
        this.profileName = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.userLogin;
        int i2 = this.accountCode;
        String str2 = this.profileName;
        StringBuilder sb = new StringBuilder("UserProfile(userLogin=");
        sb.append(str);
        sb.append(", accountCode=");
        sb.append(i2);
        sb.append(", profileName=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.userLogin.hashCode();
            throw null;
        }
        int iHashCode2 = this.userLogin.hashCode();
        int i3 = this.accountCode;
        String str = this.profileName;
        if (str == null) {
            int i4 = ColorUtils + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iHashCode2 * 31) + i3) * 31) + iHashCode;
    }

    public final String getUserLogin() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.userLogin;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getProfileName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.profileName;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getAccountCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.accountCode;
        int i6 = i3 + 25;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 21;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 47;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof UserProfile)) {
            int i7 = ColorUtils + 115;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        UserProfile userProfile = (UserProfile) other;
        if (!Intrinsics.areEqual(this.userLogin, userProfile.userLogin)) {
            int i9 = ColorUtils + 79;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.accountCode == userProfile.accountCode) {
            return !(Intrinsics.areEqual(this.profileName, userProfile.profileName) ^ true);
        }
        int i11 = ColorUtilsCompanion + 15;
        ColorUtils = i11 % 128;
        return i11 % 2 != 0;
    }

    public final UserProfile copy(String userLogin, int accountCode, String profileName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(userLogin, "");
        UserProfile userProfile = new UserProfile(userLogin, accountCode, profileName);
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return userProfile;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.profileName;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.accountCode;
        int i6 = i3 + 67;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.userLogin;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ UserProfile copy$default(UserProfile userProfile, String str, int i, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 63;
        int i5 = i4 % 128;
        ColorUtils = i5;
        if (i4 % 2 == 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            str = userProfile.userLogin;
        }
        if ((i2 & 2) != 0) {
            i = userProfile.accountCode;
        }
        if ((i2 & 4) != 0) {
            int i6 = i5 + 55;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = userProfile.profileName;
                throw null;
            }
            str2 = userProfile.profileName;
        }
        return userProfile.copy(str, i, str2);
    }
}
