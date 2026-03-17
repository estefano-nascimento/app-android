package br.com.xpinc.acquisition.base.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionSendableDataResponse;", "", "", "attributeName", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/AcquisitionSendableDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAttributeName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionSendableDataResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String attributeName;

    public AcquisitionSendableDataResponse(String str) {
        this.attributeName = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionSendableDataResponse(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 95;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 17;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.attributeName;
        StringBuilder sb = new StringBuilder("AcquisitionSendableDataResponse(attributeName=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.attributeName;
        if (str == null) {
            return 0;
        }
        int iHashCode = str.hashCode();
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getAttributeName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.attributeName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 119;
        br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.attributeName, ((br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse) r6).attributeName)) == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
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
            int r1 = br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse.IsEnabledMessage
            int r2 = r1 + 57
            int r3 = r2 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 26
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse
            if (r2 != 0) goto L25
            int r1 = r1 + 119
            int r6 = r1 % 128
            br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            return r4
        L25:
            br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse r6 = (br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse) r6
            java.lang.String r0 = r5.attributeName
            java.lang.String r6 = r6.attributeName
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            r6 = r6 ^ r3
            if (r6 == 0) goto L33
            return r4
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.AcquisitionSendableDataResponse.equals(java.lang.Object):boolean");
    }

    public final AcquisitionSendableDataResponse copy(String attributeName) {
        int i = 2 % 2;
        AcquisitionSendableDataResponse acquisitionSendableDataResponse = new AcquisitionSendableDataResponse(attributeName);
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionSendableDataResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.attributeName;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionSendableDataResponse copy$default(AcquisitionSendableDataResponse acquisitionSendableDataResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 31;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 == 0) {
                str = acquisitionSendableDataResponse.attributeName;
                int i5 = 3 / 0;
            } else {
                str = acquisitionSendableDataResponse.attributeName;
            }
            int i6 = i4 + 95;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return acquisitionSendableDataResponse.copy(str);
    }

    public AcquisitionSendableDataResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
