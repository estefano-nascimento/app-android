package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/CancelWithdrawalResponse;", "", "", "cancelled", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/transference/service/model/CancelWithdrawalResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getCancelled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancelWithdrawalResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final boolean cancelled;

    public CancelWithdrawalResponse(boolean z) {
        this.cancelled = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.cancelled;
        StringBuilder sb = new StringBuilder("CancelWithdrawalResponse(cancelled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.cancelled;
        if (i3 != 0) {
            return UByte$$ExternalSyntheticBackport0.m(z);
        }
        UByte$$ExternalSyntheticBackport0.m(z);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getCancelled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.cancelled;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r6.cancelled == ((br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse) r7).cancelled) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r1 = r1 + 43;
        br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r3 = r3 + 55;
        br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse.IsEnabledMessage = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse.IsEnabledMessage
            int r2 = r1 + 125
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse.ColorUtils = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 76
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r3 = r3 + 55
            int r7 = r3 % 128
            br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse.IsEnabledMessage = r7
            int r3 = r3 % r0
            return r4
        L20:
            boolean r2 = r7 instanceof br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse
            if (r2 == 0) goto L35
            br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse r7 = (br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse) r7
            boolean r2 = r6.cancelled
            boolean r7 = r7.cancelled
            if (r2 == r7) goto L34
            int r1 = r1 + 43
            int r7 = r1 % 128
            br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse.ColorUtils = r7
            int r1 = r1 % r0
            return r5
        L34:
            return r4
        L35:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse.equals(java.lang.Object):boolean");
    }

    public final CancelWithdrawalResponse copy(boolean cancelled) {
        int i = 2 % 2;
        CancelWithdrawalResponse cancelWithdrawalResponse = new CancelWithdrawalResponse(cancelled);
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return cancelWithdrawalResponse;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.cancelled;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CancelWithdrawalResponse copy$default(CancelWithdrawalResponse cancelWithdrawalResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            z = cancelWithdrawalResponse.cancelled;
            int i5 = i3 + 109;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return cancelWithdrawalResponse.copy(z);
    }
}
