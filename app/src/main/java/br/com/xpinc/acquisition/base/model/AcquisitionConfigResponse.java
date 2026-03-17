package br.com.xpinc.acquisition.base.model;

import br.com.xpinc.acquisition.base.model.analytics.AcquisitionScreenAnalyticsResponse;
import br.com.xpinc.acquisition.base.model.error.AcquisitionErrorComponentResponse;
import br.com.xpinc.acquisition.base.model.riskgenius.AcquisitionRiskGeniusWidgetResponse;
import br.com.xpinc.acquisition.base.model.terms.TermsDataResponse;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u0019J\u008e\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u00101R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0017R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u0010\u001bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00104\u001a\u0004\b8\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b>\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010$R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00104\u001a\u0004\bA\u0010\u0019"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionStepResponse;", "steps", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "footerButtons", "Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;", "toolbar", "components", "Lbr/com/xpinc/acquisition/base/model/AcquisitionDocumentViewResponse;", "documentView", "Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "androidRiskGeniusWidget", "Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorComponentResponse;", "errorComponent", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "analytics", "Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse;", "terms", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionStepResponse;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/AcquisitionDocumentViewResponse;Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorComponentResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionStepResponse;", "component2", "()Ljava/util/List;", "component3", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;", "component4", "component5", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionDocumentViewResponse;", "component6", "()Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "component7", "()Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorComponentResponse;", "component8", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "component9", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionStepResponse;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/AcquisitionDocumentViewResponse;Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorComponentResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;Ljava/util/List;)Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionStepResponse;", "getSteps", "Ljava/util/List;", "getFooterButtons", "Lbr/com/xpinc/acquisition/base/model/AcquisitionToolbarResponse;", "getToolbar", "getComponents", "Lbr/com/xpinc/acquisition/base/model/AcquisitionDocumentViewResponse;", "getDocumentView", "Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusWidgetResponse;", "getAndroidRiskGeniusWidget", "Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorComponentResponse;", "getErrorComponent", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionScreenAnalyticsResponse;", "getAnalytics", "getTerms"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionConfigResponse {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final AcquisitionScreenAnalyticsResponse analytics;
    private final AcquisitionRiskGeniusWidgetResponse androidRiskGeniusWidget;
    private final List<AcquisitionComponentResponse> components;
    private final AcquisitionDocumentViewResponse documentView;
    private final AcquisitionErrorComponentResponse errorComponent;
    private final List<AcquisitionComponentResponse> footerButtons;
    private final AcquisitionStepResponse steps;
    private final List<TermsDataResponse> terms;
    private final AcquisitionToolbarResponse toolbar;

    public AcquisitionConfigResponse(AcquisitionStepResponse acquisitionStepResponse, List<AcquisitionComponentResponse> list, AcquisitionToolbarResponse acquisitionToolbarResponse, List<AcquisitionComponentResponse> list2, AcquisitionDocumentViewResponse acquisitionDocumentViewResponse, AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse, AcquisitionErrorComponentResponse acquisitionErrorComponentResponse, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse, List<TermsDataResponse> list3) {
        this.steps = acquisitionStepResponse;
        this.footerButtons = list;
        this.toolbar = acquisitionToolbarResponse;
        this.components = list2;
        this.documentView = acquisitionDocumentViewResponse;
        this.androidRiskGeniusWidget = acquisitionRiskGeniusWidgetResponse;
        this.errorComponent = acquisitionErrorComponentResponse;
        this.analytics = acquisitionScreenAnalyticsResponse;
        this.terms = list3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionConfigResponse(AcquisitionStepResponse acquisitionStepResponse, List list, AcquisitionToolbarResponse acquisitionToolbarResponse, List list2, AcquisitionDocumentViewResponse acquisitionDocumentViewResponse, AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse, AcquisitionErrorComponentResponse acquisitionErrorComponentResponse, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        AcquisitionStepResponse acquisitionStepResponse2;
        List list4;
        AcquisitionToolbarResponse acquisitionToolbarResponse2;
        List list5;
        AcquisitionDocumentViewResponse acquisitionDocumentViewResponse2;
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse2;
        AcquisitionErrorComponentResponse acquisitionErrorComponentResponse2;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse2;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            acquisitionStepResponse2 = null;
        } else {
            acquisitionStepResponse2 = acquisitionStepResponse;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 81;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            list4 = null;
        } else {
            list4 = list;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 25;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                list.hashCode();
                throw null;
            }
            acquisitionToolbarResponse2 = null;
        } else {
            acquisitionToolbarResponse2 = acquisitionToolbarResponse;
        }
        if ((i & 8) != 0) {
            int i6 = ColorUtilsCompanion + 73;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                list.hashCode();
                throw null;
            }
            list5 = null;
        } else {
            list5 = list2;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtilsCompanion + 47;
            int i8 = i7 % 128;
            ColorUtils = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 41;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            acquisitionDocumentViewResponse2 = null;
        } else {
            acquisitionDocumentViewResponse2 = acquisitionDocumentViewResponse;
        }
        if ((i & 32) != 0) {
            int i13 = ColorUtilsCompanion + 109;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            int i15 = 2 % 2;
            acquisitionRiskGeniusWidgetResponse2 = null;
        } else {
            acquisitionRiskGeniusWidgetResponse2 = acquisitionRiskGeniusWidgetResponse;
        }
        if ((i & 64) != 0) {
            int i16 = ColorUtilsCompanion + 23;
            ColorUtils = i16 % 128;
            if (i16 % 2 == 0) {
                int i17 = 95 / 0;
            }
            acquisitionErrorComponentResponse2 = null;
        } else {
            acquisitionErrorComponentResponse2 = acquisitionErrorComponentResponse;
        }
        if ((i & 128) != 0) {
            int i18 = ColorUtilsCompanion + 121;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            acquisitionScreenAnalyticsResponse2 = null;
        } else {
            acquisitionScreenAnalyticsResponse2 = acquisitionScreenAnalyticsResponse;
        }
        this(acquisitionStepResponse2, list4, acquisitionToolbarResponse2, list5, acquisitionDocumentViewResponse2, acquisitionRiskGeniusWidgetResponse2, acquisitionErrorComponentResponse2, acquisitionScreenAnalyticsResponse2, (i & 256) == 0 ? list3 : null);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionStepResponse acquisitionStepResponse = this.steps;
        List<AcquisitionComponentResponse> list = this.footerButtons;
        AcquisitionToolbarResponse acquisitionToolbarResponse = this.toolbar;
        List<AcquisitionComponentResponse> list2 = this.components;
        AcquisitionDocumentViewResponse acquisitionDocumentViewResponse = this.documentView;
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse = this.androidRiskGeniusWidget;
        AcquisitionErrorComponentResponse acquisitionErrorComponentResponse = this.errorComponent;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        List<TermsDataResponse> list3 = this.terms;
        StringBuilder sb = new StringBuilder("AcquisitionConfigResponse(steps=");
        sb.append(acquisitionStepResponse);
        sb.append(", footerButtons=");
        sb.append(list);
        sb.append(", toolbar=");
        sb.append(acquisitionToolbarResponse);
        sb.append(", components=");
        sb.append(list2);
        sb.append(", documentView=");
        sb.append(acquisitionDocumentViewResponse);
        sb.append(", androidRiskGeniusWidget=");
        sb.append(acquisitionRiskGeniusWidgetResponse);
        sb.append(", errorComponent=");
        sb.append(acquisitionErrorComponentResponse);
        sb.append(", analytics=");
        sb.append(acquisitionScreenAnalyticsResponse);
        sb.append(", terms=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        AcquisitionStepResponse acquisitionStepResponse = this.steps;
        int iHashCode5 = acquisitionStepResponse == null ? 0 : acquisitionStepResponse.hashCode();
        List<AcquisitionComponentResponse> list = this.footerButtons;
        int iHashCode6 = list == null ? 0 : list.hashCode();
        AcquisitionToolbarResponse acquisitionToolbarResponse = this.toolbar;
        if (acquisitionToolbarResponse == null) {
            iHashCode = 0;
        } else {
            iHashCode = acquisitionToolbarResponse.hashCode();
            int i2 = ColorUtilsCompanion + 13;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        List<AcquisitionComponentResponse> list2 = this.components;
        if (list2 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = list2.hashCode();
            int i4 = ColorUtilsCompanion + 125;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 / 5;
            }
        }
        AcquisitionDocumentViewResponse acquisitionDocumentViewResponse = this.documentView;
        int iHashCode7 = acquisitionDocumentViewResponse == null ? 0 : acquisitionDocumentViewResponse.hashCode();
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse = this.androidRiskGeniusWidget;
        if (acquisitionRiskGeniusWidgetResponse == null) {
            int i6 = ColorUtilsCompanion + 71;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = acquisitionRiskGeniusWidgetResponse.hashCode();
        }
        AcquisitionErrorComponentResponse acquisitionErrorComponentResponse = this.errorComponent;
        if (acquisitionErrorComponentResponse == null) {
            int i8 = ColorUtilsCompanion + 105;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = acquisitionErrorComponentResponse.hashCode();
        }
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        int iHashCode8 = acquisitionScreenAnalyticsResponse == null ? 0 : acquisitionScreenAnalyticsResponse.hashCode();
        List<TermsDataResponse> list3 = this.terms;
        return (((((((((((((((iHashCode5 * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode7) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode8) * 31) + (list3 != null ? list3.hashCode() : 0);
    }

    public final AcquisitionToolbarResponse getToolbar() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.toolbar;
        }
        throw null;
    }

    public final List<TermsDataResponse> getTerms() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<TermsDataResponse> list = this.terms;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return list;
    }

    public final AcquisitionStepResponse getSteps() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.steps;
        }
        throw null;
    }

    public final List<AcquisitionComponentResponse> getFooterButtons() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionComponentResponse> list = this.footerButtons;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return list;
    }

    public final AcquisitionErrorComponentResponse getErrorComponent() {
        AcquisitionErrorComponentResponse acquisitionErrorComponentResponse;
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            acquisitionErrorComponentResponse = this.errorComponent;
            int i4 = 54 / 0;
        } else {
            acquisitionErrorComponentResponse = this.errorComponent;
        }
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return acquisitionErrorComponentResponse;
    }

    public final AcquisitionDocumentViewResponse getDocumentView() {
        AcquisitionDocumentViewResponse acquisitionDocumentViewResponse;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            acquisitionDocumentViewResponse = this.documentView;
            int i4 = 92 / 0;
        } else {
            acquisitionDocumentViewResponse = this.documentView;
        }
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionDocumentViewResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AcquisitionComponentResponse> getComponents() {
        List<AcquisitionComponentResponse> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.components;
            int i4 = 12 / 0;
        } else {
            list = this.components;
        }
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final AcquisitionRiskGeniusWidgetResponse getAndroidRiskGeniusWidget() {
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            acquisitionRiskGeniusWidgetResponse = this.androidRiskGeniusWidget;
            int i4 = 82 / 0;
        } else {
            acquisitionRiskGeniusWidgetResponse = this.androidRiskGeniusWidget;
        }
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionRiskGeniusWidgetResponse;
    }

    public final AcquisitionScreenAnalyticsResponse getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse = this.analytics;
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return acquisitionScreenAnalyticsResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionConfigResponse)) {
            int i5 = i3 + 115;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        AcquisitionConfigResponse acquisitionConfigResponse = (AcquisitionConfigResponse) other;
        if (!Intrinsics.areEqual(this.steps, acquisitionConfigResponse.steps)) {
            int i7 = ColorUtilsCompanion + 7;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.footerButtons, acquisitionConfigResponse.footerButtons)) || !Intrinsics.areEqual(this.toolbar, acquisitionConfigResponse.toolbar)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.components, acquisitionConfigResponse.components)) {
            int i9 = ColorUtilsCompanion + 23;
            ColorUtils = i9 % 128;
            return i9 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.documentView, acquisitionConfigResponse.documentView)) {
            int i10 = ColorUtilsCompanion + 99;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.androidRiskGeniusWidget, acquisitionConfigResponse.androidRiskGeniusWidget)) {
            return false;
        }
        if (Intrinsics.areEqual(this.errorComponent, acquisitionConfigResponse.errorComponent)) {
            return Intrinsics.areEqual(this.analytics, acquisitionConfigResponse.analytics) && Intrinsics.areEqual(this.terms, acquisitionConfigResponse.terms);
        }
        int i12 = ColorUtils + 45;
        ColorUtilsCompanion = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final AcquisitionConfigResponse copy(AcquisitionStepResponse steps, List<AcquisitionComponentResponse> footerButtons, AcquisitionToolbarResponse toolbar, List<AcquisitionComponentResponse> components, AcquisitionDocumentViewResponse documentView, AcquisitionRiskGeniusWidgetResponse androidRiskGeniusWidget, AcquisitionErrorComponentResponse errorComponent, AcquisitionScreenAnalyticsResponse analytics, List<TermsDataResponse> terms) {
        int i = 2 % 2;
        AcquisitionConfigResponse acquisitionConfigResponse = new AcquisitionConfigResponse(steps, footerButtons, toolbar, components, documentView, androidRiskGeniusWidget, errorComponent, analytics, terms);
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionConfigResponse;
    }

    public final List<TermsDataResponse> component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<TermsDataResponse> list = this.terms;
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return list;
    }

    public final AcquisitionScreenAnalyticsResponse component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analytics;
        }
        throw null;
    }

    public final AcquisitionErrorComponentResponse component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionErrorComponentResponse acquisitionErrorComponentResponse = this.errorComponent;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return acquisitionErrorComponentResponse;
    }

    public final AcquisitionRiskGeniusWidgetResponse component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.androidRiskGeniusWidget;
        }
        throw null;
    }

    public final AcquisitionDocumentViewResponse component5() {
        AcquisitionDocumentViewResponse acquisitionDocumentViewResponse;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            acquisitionDocumentViewResponse = this.documentView;
            int i4 = 97 / 0;
        } else {
            acquisitionDocumentViewResponse = this.documentView;
        }
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionDocumentViewResponse;
    }

    public final List<AcquisitionComponentResponse> component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<AcquisitionComponentResponse> list = this.components;
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return list;
    }

    public final AcquisitionToolbarResponse component3() {
        AcquisitionToolbarResponse acquisitionToolbarResponse;
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            acquisitionToolbarResponse = this.toolbar;
            int i4 = 86 / 0;
        } else {
            acquisitionToolbarResponse = this.toolbar;
        }
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionToolbarResponse;
        }
        throw null;
    }

    public final List<AcquisitionComponentResponse> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<AcquisitionComponentResponse> list = this.footerButtons;
        int i4 = i3 + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final AcquisitionStepResponse component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionStepResponse acquisitionStepResponse = this.steps;
        int i4 = i2 + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionStepResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionConfigResponse copy$default(AcquisitionConfigResponse acquisitionConfigResponse, AcquisitionStepResponse acquisitionStepResponse, List list, AcquisitionToolbarResponse acquisitionToolbarResponse, List list2, AcquisitionDocumentViewResponse acquisitionDocumentViewResponse, AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse, AcquisitionErrorComponentResponse acquisitionErrorComponentResponse, AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse, List list3, int i, Object obj) {
        AcquisitionStepResponse acquisitionStepResponse2;
        AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse2;
        List list4;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 21;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) {
            acquisitionStepResponse2 = acquisitionStepResponse;
        } else {
            int i5 = i4 + 17;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            acquisitionStepResponse2 = acquisitionConfigResponse.steps;
        }
        List list5 = (i & 2) != 0 ? acquisitionConfigResponse.footerButtons : list;
        AcquisitionToolbarResponse acquisitionToolbarResponse2 = (i & 4) != 0 ? acquisitionConfigResponse.toolbar : acquisitionToolbarResponse;
        List list6 = (i & 8) != 0 ? acquisitionConfigResponse.components : list2;
        AcquisitionDocumentViewResponse acquisitionDocumentViewResponse2 = (i & 16) != 0 ? acquisitionConfigResponse.documentView : acquisitionDocumentViewResponse;
        AcquisitionRiskGeniusWidgetResponse acquisitionRiskGeniusWidgetResponse2 = (i & 32) != 0 ? acquisitionConfigResponse.androidRiskGeniusWidget : acquisitionRiskGeniusWidgetResponse;
        AcquisitionErrorComponentResponse acquisitionErrorComponentResponse2 = (i & 64) != 0 ? acquisitionConfigResponse.errorComponent : acquisitionErrorComponentResponse;
        if ((i & 128) != 0) {
            int i7 = i4 + 67;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                AcquisitionScreenAnalyticsResponse acquisitionScreenAnalyticsResponse3 = acquisitionConfigResponse.analytics;
                throw null;
            }
            acquisitionScreenAnalyticsResponse2 = acquisitionConfigResponse.analytics;
        } else {
            acquisitionScreenAnalyticsResponse2 = acquisitionScreenAnalyticsResponse;
        }
        if ((i & 256) != 0) {
            int i8 = i4 + 61;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            list4 = acquisitionConfigResponse.terms;
        } else {
            list4 = list3;
        }
        return acquisitionConfigResponse.copy(acquisitionStepResponse2, list5, acquisitionToolbarResponse2, list6, acquisitionDocumentViewResponse2, acquisitionRiskGeniusWidgetResponse2, acquisitionErrorComponentResponse2, acquisitionScreenAnalyticsResponse2, list4);
    }

    public AcquisitionConfigResponse() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
