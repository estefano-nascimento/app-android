package br.com.xpinc.acquisition.analytics.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "selectContent", "<init>", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "component1", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "copy", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getSelectContent", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionComponentAnalyticsVO {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionComponentAnalyticsVO DEFAULT = new AcquisitionComponentAnalyticsVO(AcquisitionAnalyticsEventVO.INSTANCE.getDEFAULT());
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final AcquisitionAnalyticsEventVO selectContent;

    public AcquisitionComponentAnalyticsVO(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        this.selectContent = acquisitionAnalyticsEventVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final AcquisitionComponentAnalyticsVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVOAccess$getDEFAULT$cp = AcquisitionComponentAnalyticsVO.access$getDEFAULT$cp();
            int i4 = IsEnabledMessageCompanion + 25;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionComponentAnalyticsVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 85;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.selectContent;
        StringBuilder sb = new StringBuilder("AcquisitionComponentAnalyticsVO(selectContent=");
        sb.append(acquisitionAnalyticsEventVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.selectContent.hashCode();
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionAnalyticsEventVO getSelectContent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.selectContent;
        int i4 = i3 + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionAnalyticsEventVO;
        }
        throw null;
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
    
        if ((r6 instanceof br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO) == true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.selectContent, ((br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO) r6).selectContent) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r6 = br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.IsEnabledMessage + 119;
        br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 119;
        br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.ColorUtils = r2 % 128;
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
            int r1 = br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.ColorUtils
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.IsEnabledMessage = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 66
            int r1 = r1 / r4
            if (r5 != r6) goto L27
            goto L18
        L16:
            if (r5 != r6) goto L27
        L18:
            int r2 = r2 + 119
            int r6 = r2 % 128
            br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.ColorUtils = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L22
            return r3
        L22:
            r6 = 0
            r6.hashCode()
            throw r6
        L27:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO
            if (r1 == r3) goto L2c
            return r4
        L2c:
            br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO r6 = (br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO) r6
            br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO r1 = r5.selectContent
            br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO r6 = r6.selectContent
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L42
            int r6 = br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.IsEnabledMessage
            int r6 = r6 + 119
            int r1 = r6 % 128
            br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L42:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO.equals(java.lang.Object):boolean");
    }

    public final AcquisitionComponentAnalyticsVO copy(AcquisitionAnalyticsEventVO selectContent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(selectContent, "");
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO = new AcquisitionComponentAnalyticsVO(selectContent);
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 88 / 0;
        }
        return acquisitionComponentAnalyticsVO;
    }

    public final AcquisitionAnalyticsEventVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.selectContent;
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        return acquisitionAnalyticsEventVO;
    }

    public static /* synthetic */ AcquisitionComponentAnalyticsVO copy$default(AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO2 = acquisitionComponentAnalyticsVO.selectContent;
            int i6 = i3 + 41;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            acquisitionAnalyticsEventVO = acquisitionAnalyticsEventVO2;
        }
        return acquisitionComponentAnalyticsVO.copy(acquisitionAnalyticsEventVO);
    }

    public static final /* synthetic */ AcquisitionComponentAnalyticsVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO = DEFAULT;
        int i4 = i2 + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionComponentAnalyticsVO;
        }
        obj.hashCode();
        throw null;
    }
}
