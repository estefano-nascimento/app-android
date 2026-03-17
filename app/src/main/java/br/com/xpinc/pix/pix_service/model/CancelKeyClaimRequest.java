package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/CancelKeyClaimRequest;", "", "", "claimId", "validationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/CancelKeyClaimRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClaimId", "getValidationId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancelKeyClaimRequest {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String claimId;
    private final String validationId;

    public CancelKeyClaimRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.claimId = str;
        this.validationId = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.claimId;
        String str2 = this.validationId;
        StringBuilder sb = new StringBuilder("CancelKeyClaimRequest(claimId=");
        sb.append(str);
        sb.append(", validationId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[PHI: r1 r3
      0x0028: PHI (r1v9 int) = (r1v5 int), (r1v11 int) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest.IsEnabledMessage
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1d
            java.lang.String r1 = r5.claimId
            int r1 = r1.hashCode()
            java.lang.String r3 = r5.validationId
            r4 = 29
            int r4 = r4 / r2
            if (r3 != 0) goto L28
            goto L35
        L1d:
            java.lang.String r1 = r5.claimId
            int r1 = r1.hashCode()
            java.lang.String r3 = r5.validationId
            if (r3 != 0) goto L28
            goto L35
        L28:
            int r2 = r3.hashCode()
            int r3 = br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest.IsEnabledMessage
            int r3 = r3 + 93
            int r4 = r3 % 128
            br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest.ColorUtilsCompanion = r4
            int r3 = r3 % r0
        L35:
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.model.CancelKeyClaimRequest.hashCode():int");
    }

    public final String getValidationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.validationId;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return str;
    }

    public final String getClaimId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.claimId;
        int i4 = i2 + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelKeyClaimRequest)) {
            return false;
        }
        CancelKeyClaimRequest cancelKeyClaimRequest = (CancelKeyClaimRequest) other;
        if (!Intrinsics.areEqual(this.claimId, cancelKeyClaimRequest.claimId)) {
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.validationId, cancelKeyClaimRequest.validationId)) {
            return true;
        }
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final CancelKeyClaimRequest copy(String claimId, String validationId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(claimId, "");
        CancelKeyClaimRequest cancelKeyClaimRequest = new CancelKeyClaimRequest(claimId, validationId);
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return cancelKeyClaimRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.validationId;
        int i5 = i3 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.claimId;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CancelKeyClaimRequest copy$default(CancelKeyClaimRequest cancelKeyClaimRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = cancelKeyClaimRequest.claimId;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = cancelKeyClaimRequest.claimId;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str2 = cancelKeyClaimRequest.validationId;
        }
        return cancelKeyClaimRequest.copy(str, str2);
    }
}
