package br.com.xpinc.acquisition.components.model.vo;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO;
import br.com.xpinc.acquisition.components.header.model.AcquisitionHeaderVO;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015Jh\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u0015R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b.\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u001aR\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b4\u0010\u001cR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b5\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "", "Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "header", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "componentsList", "footerButtons", "Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;", "documentView", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "riskGeniusWidget", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "analytics", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionTermsVO;", "terms", "<init>", "(Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;Ljava/util/List;Ljava/util/List;Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "component2", "()Ljava/util/List;", "component3", "component4", "()Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;", "component5", "()Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "component6", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "component7", "copy", "(Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;Ljava/util/List;Ljava/util/List;Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;Ljava/util/List;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "getHeader", "Ljava/util/List;", "getComponentsList", "getFooterButtons", "Lbr/com/xpinc/acquisition/components/documentview/model/AcquisitionDocumentViewVO;", "getDocumentView", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "getRiskGeniusWidget", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "getAnalytics", "getTerms"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionScreenVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionScreenAnalyticsVO analytics;
    private final List<AcquisitionComponentVO> componentsList;
    private final AcquisitionDocumentViewVO documentView;
    private final List<AcquisitionComponentVO> footerButtons;
    private final AcquisitionHeaderVO header;
    private final AcquisitionRiskGeniusWidgetVO riskGeniusWidget;
    private final List<AcquisitionTermsVO> terms;

    /* JADX WARN: Multi-variable type inference failed */
    public AcquisitionScreenVO(AcquisitionHeaderVO acquisitionHeaderVO, List<? extends AcquisitionComponentVO> list, List<? extends AcquisitionComponentVO> list2, AcquisitionDocumentViewVO acquisitionDocumentViewVO, AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, List<? extends AcquisitionTermsVO> list3) {
        Intrinsics.checkNotNullParameter(acquisitionHeaderVO, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(acquisitionDocumentViewVO, "");
        Intrinsics.checkNotNullParameter(acquisitionRiskGeniusWidgetVO, "");
        Intrinsics.checkNotNullParameter(acquisitionScreenAnalyticsVO, "");
        Intrinsics.checkNotNullParameter(list3, "");
        this.header = acquisitionHeaderVO;
        this.componentsList = list;
        this.footerButtons = list2;
        this.documentView = acquisitionDocumentViewVO;
        this.riskGeniusWidget = acquisitionRiskGeniusWidgetVO;
        this.analytics = acquisitionScreenAnalyticsVO;
        this.terms = list3;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionHeaderVO acquisitionHeaderVO = this.header;
        List<AcquisitionComponentVO> list = this.componentsList;
        List<AcquisitionComponentVO> list2 = this.footerButtons;
        AcquisitionDocumentViewVO acquisitionDocumentViewVO = this.documentView;
        AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO = this.riskGeniusWidget;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        List<AcquisitionTermsVO> list3 = this.terms;
        StringBuilder sb = new StringBuilder("AcquisitionScreenVO(header=");
        sb.append(acquisitionHeaderVO);
        sb.append(", componentsList=");
        sb.append(list);
        sb.append(", footerButtons=");
        sb.append(list2);
        sb.append(", documentView=");
        sb.append(acquisitionDocumentViewVO);
        sb.append(", riskGeniusWidget=");
        sb.append(acquisitionRiskGeniusWidgetVO);
        sb.append(", analytics=");
        sb.append(acquisitionScreenAnalyticsVO);
        sb.append(", terms=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.header.hashCode() * 31) + this.componentsList.hashCode()) * 31) + this.footerButtons.hashCode()) * 31) + this.documentView.hashCode()) * 31) + this.riskGeniusWidget.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.terms.hashCode();
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final List<AcquisitionTermsVO> getTerms() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionTermsVO> list = this.terms;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionRiskGeniusWidgetVO getRiskGeniusWidget() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO = this.riskGeniusWidget;
        int i4 = i3 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionRiskGeniusWidgetVO;
        }
        throw null;
    }

    public final AcquisitionHeaderVO getHeader() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionHeaderVO acquisitionHeaderVO = this.header;
        int i4 = i2 + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionHeaderVO;
    }

    public final List<AcquisitionComponentVO> getFooterButtons() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<AcquisitionComponentVO> list = this.footerButtons;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final AcquisitionDocumentViewVO getDocumentView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionDocumentViewVO acquisitionDocumentViewVO = this.documentView;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionDocumentViewVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AcquisitionComponentVO> getComponentsList() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<AcquisitionComponentVO> list = this.componentsList;
        int i4 = i2 + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final AcquisitionScreenAnalyticsVO getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 20 / 0;
        }
        return acquisitionScreenAnalyticsVO;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((!(r6 instanceof br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO)) == true) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r6 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.header, r6.header) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.componentsList, r6.componentsList) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.footerButtons, r6.footerButtons) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.documentView, r6.documentView) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        r6 = br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.IsEnabledMessage + 85;
        br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if ((r6 % 2) == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.riskGeniusWidget, r6.riskGeniusWidget) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.analytics, r6.analytics)) == true) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.terms, r6.terms) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        r6 = br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.IsEnabledMessage + 77;
        br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 113;
        br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.IsEnabledMessage = r1 % 128;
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
            int r1 = br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.ColorUtilsCompanion
            int r2 = r1 + 79
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 14
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 113
            int r6 = r1 % 128
            br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.IsEnabledMessage = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO
            r1 = r1 ^ r3
            if (r1 == r3) goto L8a
            br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO r6 = (br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO) r6
            br.com.xpinc.acquisition.components.header.model.AcquisitionHeaderVO r1 = r5.header
            br.com.xpinc.acquisition.components.header.model.AcquisitionHeaderVO r2 = r6.header
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            java.util.List<br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO> r1 = r5.componentsList
            java.util.List<br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO> r2 = r6.componentsList
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3d
            return r4
        L3d:
            java.util.List<br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO> r1 = r5.footerButtons
            java.util.List<br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO> r2 = r6.footerButtons
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L48
            return r4
        L48:
            br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO r1 = r5.documentView
            br.com.xpinc.acquisition.components.documentview.model.AcquisitionDocumentViewVO r2 = r6.documentView
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L5f
            int r6 = br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.IsEnabledMessage
            int r6 = r6 + 85
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L5e
            return r3
        L5e:
            return r4
        L5f:
            br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO r1 = r5.riskGeniusWidget
            br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO r2 = r6.riskGeniusWidget
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L6a
            return r4
        L6a:
            br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO r1 = r5.analytics
            br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO r2 = r6.analytics
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == r3) goto L81
            java.util.List<br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO> r0 = r5.terms
            java.util.List<br.com.xpinc.acquisition.components.model.vo.AcquisitionTermsVO> r6 = r6.terms
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L80
            return r4
        L80:
            return r3
        L81:
            int r6 = br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.IsEnabledMessage
            int r6 = r6 + 77
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.ColorUtilsCompanion = r1
            int r6 = r6 % r0
        L8a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO.equals(java.lang.Object):boolean");
    }

    public final AcquisitionScreenVO copy(AcquisitionHeaderVO header, List<? extends AcquisitionComponentVO> componentsList, List<? extends AcquisitionComponentVO> footerButtons, AcquisitionDocumentViewVO documentView, AcquisitionRiskGeniusWidgetVO riskGeniusWidget, AcquisitionScreenAnalyticsVO analytics, List<? extends AcquisitionTermsVO> terms) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(componentsList, "");
        Intrinsics.checkNotNullParameter(footerButtons, "");
        Intrinsics.checkNotNullParameter(documentView, "");
        Intrinsics.checkNotNullParameter(riskGeniusWidget, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(terms, "");
        AcquisitionScreenVO acquisitionScreenVO = new AcquisitionScreenVO(header, componentsList, footerButtons, documentView, riskGeniusWidget, analytics, terms);
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionScreenVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AcquisitionTermsVO> component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionTermsVO> list = this.terms;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final AcquisitionScreenAnalyticsVO component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.analytics;
        }
        throw null;
    }

    public final AcquisitionRiskGeniusWidgetVO component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO = this.riskGeniusWidget;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionRiskGeniusWidgetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionDocumentViewVO component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionDocumentViewVO acquisitionDocumentViewVO = this.documentView;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionDocumentViewVO;
        }
        throw null;
    }

    public final List<AcquisitionComponentVO> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionComponentVO> list = this.footerButtons;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<AcquisitionComponentVO> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<AcquisitionComponentVO> list = this.componentsList;
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final AcquisitionHeaderVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionHeaderVO acquisitionHeaderVO = this.header;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return acquisitionHeaderVO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionScreenVO copy$default(AcquisitionScreenVO acquisitionScreenVO, AcquisitionHeaderVO acquisitionHeaderVO, List list, List list2, AcquisitionDocumentViewVO acquisitionDocumentViewVO, AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, List list3, int i, Object obj) {
        List list4;
        AcquisitionDocumentViewVO acquisitionDocumentViewVO2;
        AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO2;
        int i2 = 2 % 2;
        AcquisitionHeaderVO acquisitionHeaderVO2 = (i & 1) != 0 ? acquisitionScreenVO.header : acquisitionHeaderVO;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            list4 = acquisitionScreenVO.componentsList;
        } else {
            list4 = list;
        }
        List list5 = (i & 4) != 0 ? acquisitionScreenVO.footerButtons : list2;
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessage + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            acquisitionDocumentViewVO2 = acquisitionScreenVO.documentView;
        } else {
            acquisitionDocumentViewVO2 = acquisitionDocumentViewVO;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            acquisitionRiskGeniusWidgetVO2 = acquisitionScreenVO.riskGeniusWidget;
        } else {
            acquisitionRiskGeniusWidgetVO2 = acquisitionRiskGeniusWidgetVO;
        }
        return acquisitionScreenVO.copy(acquisitionHeaderVO2, list4, list5, acquisitionDocumentViewVO2, acquisitionRiskGeniusWidgetVO2, (i & 32) != 0 ? acquisitionScreenVO.analytics : acquisitionScreenAnalyticsVO, (i & 64) != 0 ? acquisitionScreenVO.terms : list3);
    }
}
