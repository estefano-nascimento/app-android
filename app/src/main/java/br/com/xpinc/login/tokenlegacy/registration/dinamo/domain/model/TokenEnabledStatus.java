package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/TokenEnabledStatus;", "", "", "apiEnabled", "autoActivationEnabled", "migrationEnabled", "<init>", "(ZZZ)V", "component1", "()Z", "component2", "component3", "copy", "(ZZZ)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/TokenEnabledStatus;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getApiEnabled", "getAutoActivationEnabled", "getMigrationEnabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TokenEnabledStatus {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final boolean apiEnabled;
    private final boolean autoActivationEnabled;
    private final boolean migrationEnabled;

    public TokenEnabledStatus(boolean z, boolean z2, boolean z3) {
        this.apiEnabled = z;
        this.autoActivationEnabled = z2;
        this.migrationEnabled = z3;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.apiEnabled;
        boolean z2 = this.autoActivationEnabled;
        boolean z3 = this.migrationEnabled;
        StringBuilder sb = new StringBuilder("TokenEnabledStatus(apiEnabled=");
        sb.append(z);
        sb.append(", autoActivationEnabled=");
        sb.append(z2);
        sb.append(", migrationEnabled=");
        sb.append(z3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((UByte$$ExternalSyntheticBackport0.m(this.apiEnabled) * 31) + UByte$$ExternalSyntheticBackport0.m(this.autoActivationEnabled)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.migrationEnabled);
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return iM;
    }

    public final boolean getMigrationEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.migrationEnabled;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean getAutoActivationEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.autoActivationEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getApiEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.apiEnabled;
        int i4 = i3 + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenEnabledStatus)) {
            int i5 = i3 + 117;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        TokenEnabledStatus tokenEnabledStatus = (TokenEnabledStatus) other;
        if (this.apiEnabled != tokenEnabledStatus.apiEnabled) {
            int i7 = i3 + 99;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.autoActivationEnabled != tokenEnabledStatus.autoActivationEnabled) {
            return false;
        }
        if (this.migrationEnabled == tokenEnabledStatus.migrationEnabled) {
            return true;
        }
        int i9 = i3 + 51;
        ColorUtils = i9 % 128;
        return i9 % 2 != 0;
    }

    public final TokenEnabledStatus copy(boolean apiEnabled, boolean autoActivationEnabled, boolean migrationEnabled) {
        int i = 2 % 2;
        TokenEnabledStatus tokenEnabledStatus = new TokenEnabledStatus(apiEnabled, autoActivationEnabled, migrationEnabled);
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return tokenEnabledStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.migrationEnabled;
        int i4 = i3 + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.autoActivationEnabled;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.apiEnabled;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ TokenEnabledStatus copy$default(TokenEnabledStatus tokenEnabledStatus, boolean z, boolean z2, boolean z3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i3 + 75;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                boolean z4 = tokenEnabledStatus.apiEnabled;
                obj2.hashCode();
                throw null;
            }
            z = tokenEnabledStatus.apiEnabled;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessage + 3;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                boolean z5 = tokenEnabledStatus.autoActivationEnabled;
                obj2.hashCode();
                throw null;
            }
            z2 = tokenEnabledStatus.autoActivationEnabled;
        }
        if ((i & 4) != 0) {
            z3 = tokenEnabledStatus.migrationEnabled;
        }
        return tokenEnabledStatus.copy(z, z2, z3);
    }
}
