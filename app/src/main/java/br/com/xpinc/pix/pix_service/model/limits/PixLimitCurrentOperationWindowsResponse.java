package br.com.xpinc.pix.pix_service.model.limits;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitCurrentOperationWindowsResponse;", "", "", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitOperationWindowInfoResponse;", "nightly", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitCurrentOperationWindowsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getNightly"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitCurrentOperationWindowsResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<PixLimitOperationWindowInfoResponse> nightly;

    public PixLimitCurrentOperationWindowsResponse(List<PixLimitOperationWindowInfoResponse> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.nightly = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<PixLimitOperationWindowInfoResponse> list = this.nightly;
        StringBuilder sb = new StringBuilder("PixLimitCurrentOperationWindowsResponse(nightly=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.nightly.hashCode();
            throw null;
        }
        int iHashCode = this.nightly.hashCode();
        int i3 = ColorUtils + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final List<PixLimitOperationWindowInfoResponse> getNightly() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<PixLimitOperationWindowInfoResponse> list = this.nightly;
        int i4 = i2 + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r0 = 2 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if ((!(r7 instanceof br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse)) == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        r1 = r1 + 91;
        br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.nightly, ((br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse) r7).nightly) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r7 = r3 + 41;
        br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.IsEnabledMessage = r7 % 128;
        r7 = r7 % 2;
        r3 = r3 + 111;
        br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.IsEnabledMessage = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if ((r3 % 2) != 0) goto L11;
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
            int r1 = br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.IsEnabledMessage
            int r2 = r1 + 29
            int r3 = r2 % 128
            br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.ColorUtils = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L16
            r2 = 81
            int r2 = r2 / r5
            if (r6 != r7) goto L2a
            goto L18
        L16:
            if (r6 != r7) goto L2a
        L18:
            int r7 = r3 + 41
            int r1 = r7 % 128
            br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.IsEnabledMessage = r1
            int r7 = r7 % r0
            int r3 = r3 + 111
            int r7 = r3 % 128
            br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.IsEnabledMessage = r7
            int r3 = r3 % r0
            if (r3 != 0) goto L29
            int r0 = r0 / r5
        L29:
            return r4
        L2a:
            boolean r2 = r7 instanceof br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse
            r2 = r2 ^ r4
            if (r2 == 0) goto L37
            int r1 = r1 + 91
            int r7 = r1 % 128
            br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.ColorUtils = r7
            int r1 = r1 % r0
            return r5
        L37:
            br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse r7 = (br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse) r7
            java.util.List<br.com.xpinc.pix.pix_service.model.limits.PixLimitOperationWindowInfoResponse> r0 = r6.nightly
            java.util.List<br.com.xpinc.pix.pix_service.model.limits.PixLimitOperationWindowInfoResponse> r7 = r7.nightly
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r7 != 0) goto L44
            return r5
        L44:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.model.limits.PixLimitCurrentOperationWindowsResponse.equals(java.lang.Object):boolean");
    }

    public final PixLimitCurrentOperationWindowsResponse copy(List<PixLimitOperationWindowInfoResponse> nightly) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(nightly, "");
        PixLimitCurrentOperationWindowsResponse pixLimitCurrentOperationWindowsResponse = new PixLimitCurrentOperationWindowsResponse(nightly);
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixLimitCurrentOperationWindowsResponse;
    }

    public final List<PixLimitOperationWindowInfoResponse> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.nightly;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixLimitCurrentOperationWindowsResponse copy$default(PixLimitCurrentOperationWindowsResponse pixLimitCurrentOperationWindowsResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 9;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            List<PixLimitOperationWindowInfoResponse> list2 = pixLimitCurrentOperationWindowsResponse.nightly;
            int i6 = i3 + 25;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            list = list2;
        }
        return pixLimitCurrentOperationWindowsResponse.copy(list);
    }
}
