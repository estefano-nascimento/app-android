package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "", "", "deviceKeyIdentifier", "publicEncryptionKey", "license", "sessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeviceKeyIdentifier", "getPublicEncryptionKey", "getLicense", "getSessionToken"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InitializeDataResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String deviceKeyIdentifier;
    private final String license;
    private final String publicEncryptionKey;
    private final String sessionToken;

    public InitializeDataResponse(String str, String str2, String str3, String str4) {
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
        StringBuilder sb = new StringBuilder("InitializeDataResponse(deviceKeyIdentifier=");
        sb.append(str);
        sb.append(", publicEncryptionKey=");
        sb.append(str2);
        sb.append(", license=");
        sb.append(str3);
        sb.append(", sessionToken=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.deviceKeyIdentifier.hashCode();
        return i3 == 0 ? (((((iHashCode >> 26) >> this.publicEncryptionKey.hashCode()) >> 107) / this.license.hashCode()) * 123) << this.sessionToken.hashCode() : (((((iHashCode * 31) + this.publicEncryptionKey.hashCode()) * 31) + this.license.hashCode()) * 31) + this.sessionToken.hashCode();
    }

    public final String getSessionToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.sessionToken;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return str;
    }

    public final String getPublicEncryptionKey() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.publicEncryptionKey;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return str;
    }

    public final String getLicense() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.license;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return str;
    }

    public final String getDeviceKeyIdentifier() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.deviceKeyIdentifier;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r6 = (br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.deviceKeyIdentifier, r6.deviceKeyIdentifier) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils + 55;
        br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.publicEncryptionKey, r6.publicEncryptionKey) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage + 53;
        br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if ((r6 % 2) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.license, r6.license) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils + 103;
        br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.sessionToken, r6.sessionToken) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage + 91;
        br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage + 83;
        br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L15
            r1 = 4
            int r1 = r1 / r3
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r2
        L18:
            boolean r1 = r6 instanceof br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse
            if (r1 != 0) goto L1d
            return r3
        L1d:
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse r6 = (br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse) r6
            java.lang.String r1 = r5.deviceKeyIdentifier
            java.lang.String r4 = r6.deviceKeyIdentifier
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L33
            int r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils
            int r6 = r6 + 55
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r3
        L33:
            java.lang.String r1 = r5.publicEncryptionKey
            java.lang.String r4 = r6.publicEncryptionKey
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L4a
            int r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage
            int r6 = r6 + 53
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L49
            return r2
        L49:
            return r3
        L4a:
            java.lang.String r1 = r5.license
            java.lang.String r4 = r6.license
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L5e
            int r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils
            int r6 = r6 + 103
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r3
        L5e:
            java.lang.String r1 = r5.sessionToken
            java.lang.String r6 = r6.sessionToken
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L72
            int r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage
            int r6 = r6 + 91
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L72:
            int r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.IsEnabledMessage
            int r6 = r6 + 83
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse.equals(java.lang.Object):boolean");
    }

    public final InitializeDataResponse copy(String deviceKeyIdentifier, String publicEncryptionKey, String license, String sessionToken) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(deviceKeyIdentifier, "");
        Intrinsics.checkNotNullParameter(publicEncryptionKey, "");
        Intrinsics.checkNotNullParameter(license, "");
        Intrinsics.checkNotNullParameter(sessionToken, "");
        InitializeDataResponse initializeDataResponse = new InitializeDataResponse(deviceKeyIdentifier, publicEncryptionKey, license, sessionToken);
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return initializeDataResponse;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sessionToken;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.license;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.publicEncryptionKey;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.deviceKeyIdentifier;
        int i4 = i3 + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ InitializeDataResponse copy$default(InitializeDataResponse initializeDataResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 29;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str5 = initializeDataResponse.deviceKeyIdentifier;
                throw null;
            }
            str = initializeDataResponse.deviceKeyIdentifier;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 3;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str2 = initializeDataResponse.publicEncryptionKey;
        }
        if ((i & 4) != 0) {
            str3 = initializeDataResponse.license;
        }
        if ((i & 8) != 0) {
            int i9 = i3 + 47;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str4 = initializeDataResponse.sessionToken;
        }
        InitializeDataResponse initializeDataResponseCopy = initializeDataResponse.copy(str, str2, str3, str4);
        int i11 = IsEnabledMessage + 91;
        ColorUtils = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 98 / 0;
        }
        return initializeDataResponseCopy;
    }
}
