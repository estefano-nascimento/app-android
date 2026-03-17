package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/AcceptKeyClaimRequest;", "", "", "claimId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/AcceptKeyClaimRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClaimId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcceptKeyClaimRequest {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String claimId;

    public AcceptKeyClaimRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.claimId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.claimId;
        StringBuilder sb = new StringBuilder("AcceptKeyClaimRequest(claimId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = this.claimId.hashCode();
            int i3 = 61 / 0;
        } else {
            iHashCode = this.claimId.hashCode();
        }
        int i4 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getClaimId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.claimId;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r5 instanceof br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4.claimId, ((br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest) r5).claimId) == true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r5 = br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest.IsEnabledMessageCompanion + 95;
        br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest.IsEnabledMessage = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest.IsEnabledMessageCompanion
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 88
            int r1 = r1 / r3
            if (r4 != r5) goto L19
            goto L18
        L16:
            if (r4 != r5) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r5 instanceof br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest r5 = (br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest) r5
            java.lang.String r1 = r4.claimId
            java.lang.String r5 = r5.claimId
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 == r2) goto L34
            int r5 = br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest.IsEnabledMessageCompanion
            int r5 = r5 + 95
            int r1 = r5 % 128
            br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest.IsEnabledMessage = r1
            int r5 = r5 % r0
            return r3
        L34:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.model.AcceptKeyClaimRequest.equals(java.lang.Object):boolean");
    }

    public final AcceptKeyClaimRequest copy(String claimId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(claimId, "");
        AcceptKeyClaimRequest acceptKeyClaimRequest = new AcceptKeyClaimRequest(claimId);
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return acceptKeyClaimRequest;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.claimId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcceptKeyClaimRequest copy$default(AcceptKeyClaimRequest acceptKeyClaimRequest, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = acceptKeyClaimRequest.claimId;
        }
        AcceptKeyClaimRequest acceptKeyClaimRequestCopy = acceptKeyClaimRequest.copy(str);
        int i5 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acceptKeyClaimRequestCopy;
        }
        throw null;
    }
}
