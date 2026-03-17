package br.com.xp.shared.repositories.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b$\u0010\u0012"}, d2 = {"Lbr/com/xp/shared/repositories/model/WhitelabelConfig;", "", "", "serviceId", "", "hasLegacyWeakToken", "useFirebaseAuth", "Lbr/com/xp/shared/repositories/model/WhitelabelClientId;", "xpClientIds", "pjClientIds", "<init>", "(Ljava/lang/String;ZZLbr/com/xp/shared/repositories/model/WhitelabelClientId;Lbr/com/xp/shared/repositories/model/WhitelabelClientId;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "()Lbr/com/xp/shared/repositories/model/WhitelabelClientId;", "component5", "copy", "(Ljava/lang/String;ZZLbr/com/xp/shared/repositories/model/WhitelabelClientId;Lbr/com/xp/shared/repositories/model/WhitelabelClientId;)Lbr/com/xp/shared/repositories/model/WhitelabelConfig;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getServiceId", "Z", "getHasLegacyWeakToken", "getUseFirebaseAuth", "Lbr/com/xp/shared/repositories/model/WhitelabelClientId;", "getXpClientIds", "getPjClientIds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WhitelabelConfig {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final boolean hasLegacyWeakToken;
    private final WhitelabelClientId pjClientIds;
    private final String serviceId;
    private final boolean useFirebaseAuth;
    private final WhitelabelClientId xpClientIds;

    public WhitelabelConfig(String str, boolean z, boolean z2, WhitelabelClientId whitelabelClientId, WhitelabelClientId whitelabelClientId2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(whitelabelClientId, "");
        Intrinsics.checkNotNullParameter(whitelabelClientId2, "");
        this.serviceId = str;
        this.hasLegacyWeakToken = z;
        this.useFirebaseAuth = z2;
        this.xpClientIds = whitelabelClientId;
        this.pjClientIds = whitelabelClientId2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.serviceId;
        boolean z = this.hasLegacyWeakToken;
        boolean z2 = this.useFirebaseAuth;
        WhitelabelClientId whitelabelClientId = this.xpClientIds;
        WhitelabelClientId whitelabelClientId2 = this.pjClientIds;
        StringBuilder sb = new StringBuilder("WhitelabelConfig(serviceId=");
        sb.append(str);
        sb.append(", hasLegacyWeakToken=");
        sb.append(z);
        sb.append(", useFirebaseAuth=");
        sb.append(z2);
        sb.append(", xpClientIds=");
        sb.append(whitelabelClientId);
        sb.append(", pjClientIds=");
        sb.append(whitelabelClientId2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.serviceId.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasLegacyWeakToken)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.useFirebaseAuth)) * 31) + this.xpClientIds.hashCode()) * 31) + this.pjClientIds.hashCode();
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final WhitelabelClientId getXpClientIds() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.xpClientIds;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getUseFirebaseAuth() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.useFirebaseAuth;
        int i5 = i3 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 17 / 0;
        }
        return z;
    }

    public final String getServiceId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.serviceId;
        int i4 = i2 + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final WhitelabelClientId getPjClientIds() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        WhitelabelClientId whitelabelClientId = this.pjClientIds;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return whitelabelClientId;
    }

    public final boolean getHasLegacyWeakToken() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.hasLegacyWeakToken;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhitelabelConfig)) {
            int i2 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        WhitelabelConfig whitelabelConfig = (WhitelabelConfig) other;
        if (!Intrinsics.areEqual(this.serviceId, whitelabelConfig.serviceId)) {
            return false;
        }
        if (this.hasLegacyWeakToken != whitelabelConfig.hasLegacyWeakToken) {
            int i3 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.useFirebaseAuth != whitelabelConfig.useFirebaseAuth) {
            return false;
        }
        if (Intrinsics.areEqual(this.xpClientIds, whitelabelConfig.xpClientIds)) {
            return Intrinsics.areEqual(this.pjClientIds, whitelabelConfig.pjClientIds);
        }
        int i5 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i5 % 128;
        return i5 % 2 != 0;
    }

    public final WhitelabelConfig copy(String serviceId, boolean hasLegacyWeakToken, boolean useFirebaseAuth, WhitelabelClientId xpClientIds, WhitelabelClientId pjClientIds) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(serviceId, "");
        Intrinsics.checkNotNullParameter(xpClientIds, "");
        Intrinsics.checkNotNullParameter(pjClientIds, "");
        WhitelabelConfig whitelabelConfig = new WhitelabelConfig(serviceId, hasLegacyWeakToken, useFirebaseAuth, xpClientIds, pjClientIds);
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return whitelabelConfig;
    }

    public final WhitelabelClientId component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.pjClientIds;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WhitelabelClientId component4() {
        WhitelabelClientId whitelabelClientId;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            whitelabelClientId = this.xpClientIds;
            int i4 = 82 / 0;
        } else {
            whitelabelClientId = this.xpClientIds;
        }
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return whitelabelClientId;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.useFirebaseAuth;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.hasLegacyWeakToken;
        int i4 = i3 + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.serviceId;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ WhitelabelConfig copy$default(WhitelabelConfig whitelabelConfig, String str, boolean z, boolean z2, WhitelabelClientId whitelabelClientId, WhitelabelClientId whitelabelClientId2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 113;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 9;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str2 = whitelabelConfig.serviceId;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = whitelabelConfig.serviceId;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            z = whitelabelConfig.hasLegacyWeakToken;
            int i7 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = whitelabelConfig.useFirebaseAuth;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            whitelabelClientId = whitelabelConfig.xpClientIds;
            if (i10 != 0) {
                int i11 = 43 / 0;
            }
        }
        WhitelabelClientId whitelabelClientId3 = whitelabelClientId;
        if ((i & 16) != 0) {
            whitelabelClientId2 = whitelabelConfig.pjClientIds;
        }
        return whitelabelConfig.copy(str3, z3, z4, whitelabelClientId3, whitelabelClientId2);
    }
}
