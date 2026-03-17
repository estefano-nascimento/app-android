package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/TwoFactorRequest;", "", "", "keyValue", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "keyType", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorNotificationType;", "twoFactorNotificationType", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;Lbr/com/xpinc/pix/pix_service/model/TwoFactorNotificationType;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/TwoFactorNotificationType;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;Lbr/com/xpinc/pix/pix_service/model/TwoFactorNotificationType;)Lbr/com/xpinc/pix/pix_service/model/TwoFactorRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKeyValue", "Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "getKeyType", "Lbr/com/xpinc/pix/pix_service/model/TwoFactorNotificationType;", "getTwoFactorNotificationType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TwoFactorRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final KeyOptionTypes keyType;
    private final String keyValue;
    private final TwoFactorNotificationType twoFactorNotificationType;

    public TwoFactorRequest(String str, KeyOptionTypes keyOptionTypes, TwoFactorNotificationType twoFactorNotificationType) {
        Intrinsics.checkNotNullParameter(keyOptionTypes, "");
        Intrinsics.checkNotNullParameter(twoFactorNotificationType, "");
        this.keyValue = str;
        this.keyType = keyOptionTypes;
        this.twoFactorNotificationType = twoFactorNotificationType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TwoFactorRequest(String str, KeyOptionTypes keyOptionTypes, TwoFactorNotificationType twoFactorNotificationType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 77;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 79;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        this(str, keyOptionTypes, twoFactorNotificationType);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.keyValue;
        KeyOptionTypes keyOptionTypes = this.keyType;
        TwoFactorNotificationType twoFactorNotificationType = this.twoFactorNotificationType;
        StringBuilder sb = new StringBuilder("TwoFactorRequest(keyValue=");
        sb.append(str);
        sb.append(", keyType=");
        sb.append(keyOptionTypes);
        sb.append(", twoFactorNotificationType=");
        sb.append(twoFactorNotificationType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 18 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1
      0x001c: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v9 java.lang.String) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtilsCompanion
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L17
            java.lang.String r1 = r4.keyValue
            r3 = 87
            int r3 = r3 / r2
            if (r1 != 0) goto L1c
            goto L29
        L17:
            java.lang.String r1 = r4.keyValue
            if (r1 != 0) goto L1c
            goto L29
        L1c:
            int r2 = r1.hashCode()
            int r1 = br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtils
            int r1 = r1 + 87
            int r3 = r1 % 128
            br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtilsCompanion = r3
            int r1 = r1 % r0
        L29:
            int r2 = r2 * 31
            br.com.xpinc.pix.pix_service.model.KeyOptionTypes r0 = r4.keyType
            int r0 = r0.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * 31
            br.com.xpinc.pix.pix_service.model.TwoFactorNotificationType r0 = r4.twoFactorNotificationType
            int r0 = r0.hashCode()
            int r2 = r2 + r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.model.TwoFactorRequest.hashCode():int");
    }

    public final TwoFactorNotificationType getTwoFactorNotificationType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.twoFactorNotificationType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getKeyValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.keyValue;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final KeyOptionTypes getKeyType() {
        KeyOptionTypes keyOptionTypes;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            keyOptionTypes = this.keyType;
            int i4 = 29 / 0;
        } else {
            keyOptionTypes = this.keyType;
        }
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return keyOptionTypes;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if ((r6 instanceof br.com.xpinc.pix.pix_service.model.TwoFactorRequest) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        r6 = (br.com.xpinc.pix.pix_service.model.TwoFactorRequest) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.keyValue, r6.keyValue) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtils + 105;
        br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r5.keyType == r6.keyType) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        if (r5.twoFactorNotificationType == r6.twoFactorNotificationType) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 97;
        br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtilsCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r2 % 2) != 0) goto L11;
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
            int r1 = br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtilsCompanion
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 89
            int r1 = r1 / r4
            if (r5 != r6) goto L23
            goto L18
        L16:
            if (r5 != r6) goto L23
        L18:
            int r2 = r2 + 97
            int r6 = r2 % 128
            br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L22
            return r4
        L22:
            return r3
        L23:
            boolean r1 = r6 instanceof br.com.xpinc.pix.pix_service.model.TwoFactorRequest
            if (r1 != 0) goto L28
            return r4
        L28:
            br.com.xpinc.pix.pix_service.model.TwoFactorRequest r6 = (br.com.xpinc.pix.pix_service.model.TwoFactorRequest) r6
            java.lang.String r1 = r5.keyValue
            java.lang.String r2 = r6.keyValue
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3e
            int r6 = br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtils
            int r6 = r6 + 105
            int r1 = r6 % 128
            br.com.xpinc.pix.pix_service.model.TwoFactorRequest.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r4
        L3e:
            br.com.xpinc.pix.pix_service.model.KeyOptionTypes r0 = r5.keyType
            br.com.xpinc.pix.pix_service.model.KeyOptionTypes r1 = r6.keyType
            if (r0 == r1) goto L45
            return r4
        L45:
            br.com.xpinc.pix.pix_service.model.TwoFactorNotificationType r0 = r5.twoFactorNotificationType
            br.com.xpinc.pix.pix_service.model.TwoFactorNotificationType r6 = r6.twoFactorNotificationType
            if (r0 == r6) goto L4c
            return r4
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.model.TwoFactorRequest.equals(java.lang.Object):boolean");
    }

    public final TwoFactorRequest copy(String keyValue, KeyOptionTypes keyType, TwoFactorNotificationType twoFactorNotificationType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(keyType, "");
        Intrinsics.checkNotNullParameter(twoFactorNotificationType, "");
        TwoFactorRequest twoFactorRequest = new TwoFactorRequest(keyValue, keyType, twoFactorNotificationType);
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return twoFactorRequest;
    }

    public final TwoFactorNotificationType component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        TwoFactorNotificationType twoFactorNotificationType = this.twoFactorNotificationType;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return twoFactorNotificationType;
    }

    public final KeyOptionTypes component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        KeyOptionTypes keyOptionTypes = this.keyType;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return keyOptionTypes;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.keyValue;
        int i4 = i3 + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ TwoFactorRequest copy$default(TwoFactorRequest twoFactorRequest, String str, KeyOptionTypes keyOptionTypes, TwoFactorNotificationType twoFactorNotificationType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 35;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = twoFactorRequest.keyValue;
            if (i7 == 0) {
                int i8 = 33 / 0;
            }
        }
        if ((i & 2) != 0) {
            keyOptionTypes = twoFactorRequest.keyType;
        }
        if ((i & 4) != 0) {
            twoFactorNotificationType = twoFactorRequest.twoFactorNotificationType;
        }
        return twoFactorRequest.copy(str, keyOptionTypes, twoFactorNotificationType);
    }
}
