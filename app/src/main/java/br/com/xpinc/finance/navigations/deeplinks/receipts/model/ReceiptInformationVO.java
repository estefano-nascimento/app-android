package br.com.xpinc.finance.navigations.deeplinks.receipts.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u0006\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptInformationVO;", "", "", "institutionType", "identification", "", "isSharing", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptInformationVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getInstitutionType", "getIdentification", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptInformationVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String identification;
    private final String institutionType;
    private final boolean isSharing;

    public ReceiptInformationVO(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.institutionType = str;
        this.identification = str2;
        this.isSharing = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.institutionType;
        String str2 = this.identification;
        boolean z = this.isSharing;
        StringBuilder sb = new StringBuilder("ReceiptInformationVO(institutionType=");
        sb.append(str);
        sb.append(", identification=");
        sb.append(str2);
        sb.append(", isSharing=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isSharing() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isSharing;
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.institutionType.hashCode();
        return i3 == 0 ? (((iHashCode - 44) >> this.identification.hashCode()) >> 35) << UByte$$ExternalSyntheticBackport0.m(this.isSharing) : (((iHashCode * 31) + this.identification.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSharing);
    }

    public final String getInstitutionType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.institutionType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIdentification() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.identification;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.institutionType, r6.institutionType) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.identification, r6.identification) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r5.isSharing == r6.isSharing) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r6 = br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.FlutterError + 61;
        br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 47;
        br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.FlutterError
            int r2 = r1 + 37
            int r3 = r2 % 128
            br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.ColorUtils = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 99
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 47
            int r6 = r1 % 128
            br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.ColorUtils = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO r6 = (br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO) r6
            java.lang.String r1 = r5.institutionType
            java.lang.String r2 = r6.institutionType
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L4d
            java.lang.String r1 = r5.identification
            java.lang.String r2 = r6.identification
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3c
            return r4
        L3c:
            boolean r1 = r5.isSharing
            boolean r6 = r6.isSharing
            if (r1 == r6) goto L4c
            int r6 = br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.FlutterError
            int r6 = r6 + 61
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L4c:
            return r3
        L4d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO.equals(java.lang.Object):boolean");
    }

    public final ReceiptInformationVO copy(String institutionType, String identification, boolean isSharing) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(institutionType, "");
        Intrinsics.checkNotNullParameter(identification, "");
        ReceiptInformationVO receiptInformationVO = new ReceiptInformationVO(institutionType, identification, isSharing);
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return receiptInformationVO;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isSharing;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.identification;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.institutionType;
            int i4 = 59 / 0;
        } else {
            str = this.institutionType;
        }
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ReceiptInformationVO copy$default(ReceiptInformationVO receiptInformationVO, String str, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = receiptInformationVO.institutionType;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 7;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str2 = receiptInformationVO.identification;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 57;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                boolean z2 = receiptInformationVO.isSharing;
                throw null;
            }
            z = receiptInformationVO.isSharing;
        }
        return receiptInformationVO.copy(str, str2, z);
    }
}
