package br.com.xp.shared.repositories.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011"}, d2 = {"Lbr/com/xp/shared/repositories/model/LoginConfig;", "", "", "clientId", "branch", "", "entityType", "", "v2", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;IZ)Lbr/com/xp/shared/repositories/model/LoginConfig;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getClientId", "getBranch", "I", "getEntityType", "Z", "getV2"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LoginConfig {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String branch;
    private final String clientId;
    private final int entityType;
    private final boolean v2;

    public LoginConfig(String str, String str2, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.clientId = str;
        this.branch = str2;
        this.entityType = i;
        this.v2 = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LoginConfig(String str, String str2, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 4) != 0) {
            int i3 = FlutterError + 45;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 45;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            i = -1;
        }
        this(str, str2, i, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.clientId;
        String str2 = this.branch;
        int i2 = this.entityType;
        boolean z = this.v2;
        StringBuilder sb = new StringBuilder("LoginConfig(clientId=");
        sb.append(str);
        sb.append(", branch=");
        sb.append(str2);
        sb.append(", entityType=");
        sb.append(i2);
        sb.append(", v2=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 97;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((((this.clientId.hashCode() >>> 23) % this.branch.hashCode()) >> 77) / this.entityType) + 52) >> UByte$$ExternalSyntheticBackport0.m(this.v2) : (((((this.clientId.hashCode() * 31) + this.branch.hashCode()) * 31) + this.entityType) * 31) + UByte$$ExternalSyntheticBackport0.m(this.v2);
        int i3 = ColorUtils + 103;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 4 / 0;
        }
        return iHashCode;
    }

    public final boolean getV2() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.v2;
            int i4 = 63 / 0;
        } else {
            z = this.v2;
        }
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 15 / 0;
        }
        return z;
    }

    public final int getEntityType() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.entityType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getClientId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.clientId;
        }
        throw null;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.branch;
        int i4 = i2 + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginConfig)) {
            int i5 = i2 + 91;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }
        LoginConfig loginConfig = (LoginConfig) other;
        if (!Intrinsics.areEqual(this.clientId, loginConfig.clientId) || (!Intrinsics.areEqual(this.branch, loginConfig.branch)) || this.entityType != loginConfig.entityType) {
            return false;
        }
        if (this.v2 != loginConfig.v2) {
            int i6 = FlutterError;
            int i7 = i6 + 43;
            ColorUtils = i7 % 128;
            z = i7 % 2 == 0;
            int i8 = i6 + 39;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 51 / 0;
            }
        }
        return z;
    }

    public final LoginConfig copy(String clientId, String branch, int entityType, boolean v2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(clientId, "");
        Intrinsics.checkNotNullParameter(branch, "");
        LoginConfig loginConfig = new LoginConfig(clientId, branch, entityType, v2);
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return loginConfig;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.v2;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.entityType;
        int i6 = i3 + 95;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.branch;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.clientId;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ LoginConfig copy$default(LoginConfig loginConfig, String str, String str2, int i, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError;
        int i5 = i4 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0 && (i2 & 1) != 0) {
            str = loginConfig.clientId;
        }
        if ((i2 & 2) != 0) {
            str2 = loginConfig.branch;
        }
        if ((i2 & 4) != 0) {
            i = loginConfig.entityType;
            int i6 = i4 + 91;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 / 5;
            }
        }
        if ((i2 & 8) != 0) {
            z = loginConfig.v2;
        }
        return loginConfig.copy(str, str2, i, z);
    }
}
