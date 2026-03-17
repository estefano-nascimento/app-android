package br.com.xpinc.acquisition.components.documentview.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType;", "type", "", "url", "<init>", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType;", "component2", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType;", "getType", "Ljava/lang/String;", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDocumentViewVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionDocumentViewType type;
    private final String url;

    public AcquisitionDocumentViewVO(AcquisitionDocumentViewType acquisitionDocumentViewType, String str) {
        Intrinsics.checkNotNullParameter(acquisitionDocumentViewType, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.type = acquisitionDocumentViewType;
        this.url = str;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionDocumentViewType acquisitionDocumentViewType = this.type;
        String str = this.url;
        StringBuilder sb = new StringBuilder("AcquisitionDocumentViewVO(type=");
        sb.append(acquisitionDocumentViewType);
        sb.append(", url=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.type.hashCode() * 31) + this.url.hashCode();
        int i4 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionDocumentViewType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionDocumentViewType acquisitionDocumentViewType = this.type;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionDocumentViewType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 31;
        br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r5.type == r6.type) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.url, r6.url) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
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
            int r1 = br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO.IsEnabledMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 8
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO
            if (r1 != 0) goto L25
            int r2 = r2 + 31
            int r6 = r2 % 128
            br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO.IsEnabledMessage = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO r6 = (br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO) r6
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType r0 = r5.type
            br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType r1 = r6.type
            if (r0 == r1) goto L2e
            return r4
        L2e:
            java.lang.String r0 = r5.url
            java.lang.String r6 = r6.url
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L39
            return r4
        L39:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO.equals(java.lang.Object):boolean");
    }

    public final AcquisitionDocumentViewVO copy(AcquisitionDocumentViewType type, String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(url, "");
        AcquisitionDocumentViewVO acquisitionDocumentViewVO = new AcquisitionDocumentViewVO(type, url);
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionDocumentViewVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionDocumentViewType component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionDocumentViewVO copy$default(AcquisitionDocumentViewVO acquisitionDocumentViewVO, AcquisitionDocumentViewType acquisitionDocumentViewType, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 13;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            acquisitionDocumentViewType = acquisitionDocumentViewVO.type;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 7;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = acquisitionDocumentViewVO.url;
        }
        return acquisitionDocumentViewVO.copy(acquisitionDocumentViewType, str);
    }
}
