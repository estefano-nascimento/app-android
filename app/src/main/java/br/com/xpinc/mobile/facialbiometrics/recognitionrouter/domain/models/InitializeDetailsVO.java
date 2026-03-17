package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "", "", "deviceKeyIdentifier", "publicEncryptionKey", "license", "sessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeviceKeyIdentifier", "getPublicEncryptionKey", "getLicense", "getSessionToken"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InitializeDetailsVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String deviceKeyIdentifier;
    private final String license;
    private final String publicEncryptionKey;
    private final String sessionToken;

    public InitializeDetailsVO(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.deviceKeyIdentifier = str;
        this.publicEncryptionKey = str2;
        this.license = str3;
        this.sessionToken = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.deviceKeyIdentifier;
        String str2 = this.publicEncryptionKey;
        String str3 = this.license;
        String str4 = this.sessionToken;
        StringBuilder sb = new StringBuilder("InitializeDetailsVO(deviceKeyIdentifier=");
        sb.append(str);
        sb.append(", publicEncryptionKey=");
        sb.append(str2);
        sb.append(", license=");
        sb.append(str3);
        sb.append(", sessionToken=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.deviceKeyIdentifier.hashCode() * 31) + this.publicEncryptionKey.hashCode()) * 31) + this.license.hashCode()) * 31) + this.sessionToken.hashCode();
        int i4 = ColorUtils + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getSessionToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.sessionToken;
        int i4 = i3 + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getPublicEncryptionKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.publicEncryptionKey;
        int i5 = i2 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return str;
    }

    public final String getLicense() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.license;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDeviceKeyIdentifier() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.deviceKeyIdentifier;
            int i4 = 2 / 0;
        } else {
            str = this.deviceKeyIdentifier;
        }
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InitializeDetailsVO)) {
            int i4 = ColorUtils + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        InitializeDetailsVO initializeDetailsVO = (InitializeDetailsVO) other;
        if (!Intrinsics.areEqual(this.deviceKeyIdentifier, initializeDetailsVO.deviceKeyIdentifier)) {
            int i6 = ColorUtils + 69;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.publicEncryptionKey, initializeDetailsVO.publicEncryptionKey)) {
            return false;
        }
        if (Intrinsics.areEqual(this.license, initializeDetailsVO.license)) {
            return Intrinsics.areEqual(this.sessionToken, initializeDetailsVO.sessionToken);
        }
        int i7 = ColorUtils + 95;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final InitializeDetailsVO copy(String deviceKeyIdentifier, String publicEncryptionKey, String license, String sessionToken) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(deviceKeyIdentifier, "");
        Intrinsics.checkNotNullParameter(publicEncryptionKey, "");
        Intrinsics.checkNotNullParameter(license, "");
        Intrinsics.checkNotNullParameter(sessionToken, "");
        InitializeDetailsVO initializeDetailsVO = new InitializeDetailsVO(deviceKeyIdentifier, publicEncryptionKey, license, sessionToken);
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return initializeDetailsVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.sessionToken;
        int i4 = i3 + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.license;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.publicEncryptionKey;
        int i4 = i3 + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 88 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.deviceKeyIdentifier;
        if (i3 == 0) {
            int i4 = 5 / 0;
        }
        return str;
    }

    public static /* synthetic */ InitializeDetailsVO copy$default(InitializeDetailsVO initializeDetailsVO, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = initializeDetailsVO.deviceKeyIdentifier;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 87;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = initializeDetailsVO.publicEncryptionKey;
        }
        if ((i & 4) != 0) {
            str3 = initializeDetailsVO.license;
        }
        if ((i & 8) != 0) {
            str4 = initializeDetailsVO.sessionToken;
            int i8 = i3 + 39;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        return initializeDetailsVO.copy(str, str2, str3, str4);
    }
}
