package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ValidateCodeRequest;", "", "", "code", "keyValue", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "keyType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;)Lbr/com/xpinc/pix/pix_service/model/ValidateCodeRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode", "getKeyValue", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "getKeyType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ValidateCodeRequest {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String code;
    private final KeyOptionTypes keyType;
    private final String keyValue;

    public ValidateCodeRequest(String str, String str2, KeyOptionTypes keyOptionTypes) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(keyOptionTypes, "");
        this.code = str;
        this.keyValue = str2;
        this.keyType = keyOptionTypes;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.code;
        String str2 = this.keyValue;
        KeyOptionTypes keyOptionTypes = this.keyType;
        StringBuilder sb = new StringBuilder("ValidateCodeRequest(code=");
        sb.append(str);
        sb.append(", keyValue=");
        sb.append(str2);
        sb.append(", keyType=");
        sb.append(keyOptionTypes);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.code.hashCode();
        return (i3 != 0 ? ((iHashCode % 99) << this.keyValue.hashCode()) + 32 : ((iHashCode * 31) + this.keyValue.hashCode()) * 31) + this.keyType.hashCode();
    }

    public final String getKeyValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.keyValue;
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final KeyOptionTypes getKeyType() {
        KeyOptionTypes keyOptionTypes;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            keyOptionTypes = this.keyType;
            int i4 = 9 / 0;
        } else {
            keyOptionTypes = this.keyType;
        }
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return keyOptionTypes;
    }

    public final String getCode() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.code;
            int i4 = 98 / 0;
        } else {
            str = this.code;
        }
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if ((r6 instanceof br.com.xpinc.pix.pix_service.model.ValidateCodeRequest) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r2 = r2 + 99;
        br.com.xpinc.pix.pix_service.model.ValidateCodeRequest.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r6 = (br.com.xpinc.pix.pix_service.model.ValidateCodeRequest) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.code, r6.code) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.keyValue, r6.keyValue) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r5.keyType == r6.keyType) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 63;
        br.com.xpinc.pix.pix_service.model.ValidateCodeRequest.IsEnabledMessageCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r2 % 2) == 0) goto L11;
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
            int r1 = br.com.xpinc.pix.pix_service.model.ValidateCodeRequest.IsEnabledMessageCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_service.model.ValidateCodeRequest.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 85
            int r1 = r1 / r4
            if (r5 != r6) goto L27
            goto L18
        L16:
            if (r5 != r6) goto L27
        L18:
            int r2 = r2 + 63
            int r6 = r2 % 128
            br.com.xpinc.pix.pix_service.model.ValidateCodeRequest.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            if (r2 == 0) goto L22
            return r3
        L22:
            r6 = 0
            r6.hashCode()
            throw r6
        L27:
            boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.model.ValidateCodeRequest
            if (r1 != 0) goto L33
            int r2 = r2 + 99
            int r6 = r2 % 128
            br.com.xpinc.pix.pix_service.model.ValidateCodeRequest.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            return r4
        L33:
            br.com.xpinc.pix.pix_service.model.ValidateCodeRequest r6 = (br.com.xpinc.pix.pix_service.model.ValidateCodeRequest) r6
            java.lang.String r0 = r5.code
            java.lang.String r1 = r6.code
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L51
            java.lang.String r0 = r5.keyValue
            java.lang.String r1 = r6.keyValue
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L51
            br.com.xpinc.pix.pix_service.model.KeyOptionTypes r0 = r5.keyType
            br.com.xpinc.pix.pix_service.model.KeyOptionTypes r6 = r6.keyType
            if (r0 == r6) goto L50
            return r4
        L50:
            return r3
        L51:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.model.ValidateCodeRequest.equals(java.lang.Object):boolean");
    }

    public final ValidateCodeRequest copy(String code, String keyValue, KeyOptionTypes keyType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(code, "");
        Intrinsics.checkNotNullParameter(keyValue, "");
        Intrinsics.checkNotNullParameter(keyType, "");
        ValidateCodeRequest validateCodeRequest = new ValidateCodeRequest(code, keyValue, keyType);
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 94 / 0;
        }
        return validateCodeRequest;
    }

    public final KeyOptionTypes component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        KeyOptionTypes keyOptionTypes = this.keyType;
        int i4 = i3 + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return keyOptionTypes;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.keyValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.code;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ValidateCodeRequest copy$default(ValidateCodeRequest validateCodeRequest, String str, String str2, KeyOptionTypes keyOptionTypes, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 121;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = validateCodeRequest.code;
        }
        if ((i & 2) != 0) {
            str2 = validateCodeRequest.keyValue;
        }
        if ((i & 4) != 0) {
            keyOptionTypes = validateCodeRequest.keyType;
        }
        ValidateCodeRequest validateCodeRequestCopy = validateCodeRequest.copy(str, str2, keyOptionTypes);
        int i8 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return validateCodeRequestCopy;
    }
}
