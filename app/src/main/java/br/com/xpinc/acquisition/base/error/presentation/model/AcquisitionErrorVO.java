package br.com.xpinc.acquisition.base.error.presentation.model;

import br.com.xp.dynamic.component.XPDynamicLineChartView;
import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionErrorEnum;
import br.com.xpinc.acquisition.components.model.types.AcquisitionFeedbackEnum;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001?Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b#\u0010$J|\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b.\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b5\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b6\u0010\u001aR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\b:\u0010 R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b<\u0010\"R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\b>\u0010$"}, d2 = {"Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionErrorEnum;", "type", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "toolbar", "", "title", "description", "image", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "footerButtons", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "linkTextButton", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "analytics", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum;", "feedbackType", "<init>", "(Lbr/com/xpinc/acquisition/components/model/types/AcquisitionErrorEnum;Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum;)V", "component1", "()Lbr/com/xpinc/acquisition/components/model/types/AcquisitionErrorEnum;", "component2", "()Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "()Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "component8", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "component9", "()Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum;", "copy", "(Lbr/com/xpinc/acquisition/components/model/types/AcquisitionErrorEnum;Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum;)Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionErrorEnum;", "getType", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "getToolbar", "Ljava/lang/String;", "getTitle", "getDescription", "getImage", "Ljava/util/List;", "getFooterButtons", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "getLinkTextButton", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "getAnalytics", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum;", "getFeedbackType", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionErrorVO {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionErrorVO DEFAULT = new AcquisitionErrorVO(AcquisitionErrorEnum.DEFAULT, null, null, null, null, CollectionsKt.emptyList(), null, AcquisitionScreenAnalyticsVO.INSTANCE.getDEFAULT(), null, XPDynamicLineChartView.LINE_CHART_ANIMATION_DURATION, null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionScreenAnalyticsVO analytics;
    private final String description;
    private final AcquisitionFeedbackEnum feedbackType;
    private final List<AcquisitionComponentVO> footerButtons;
    private final String image;
    private final AcquisitionErrorLinkTextVO linkTextButton;
    private final String title;
    private final AcquisitionToolbarVO toolbar;
    private final AcquisitionErrorEnum type;

    /* JADX WARN: Multi-variable type inference failed */
    public AcquisitionErrorVO(AcquisitionErrorEnum acquisitionErrorEnum, AcquisitionToolbarVO acquisitionToolbarVO, String str, String str2, String str3, List<? extends AcquisitionComponentVO> list, AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, AcquisitionFeedbackEnum acquisitionFeedbackEnum) {
        Intrinsics.checkNotNullParameter(acquisitionErrorEnum, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionScreenAnalyticsVO, "");
        this.type = acquisitionErrorEnum;
        this.toolbar = acquisitionToolbarVO;
        this.title = str;
        this.description = str2;
        this.image = str3;
        this.footerButtons = list;
        this.linkTextButton = acquisitionErrorLinkTextVO;
        this.analytics = acquisitionScreenAnalyticsVO;
        this.feedbackType = acquisitionFeedbackEnum;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionErrorVO(AcquisitionErrorEnum acquisitionErrorEnum, AcquisitionToolbarVO acquisitionToolbarVO, String str, String str2, String str3, List list, AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, AcquisitionFeedbackEnum acquisitionFeedbackEnum, int i, DefaultConstructorMarker defaultConstructorMarker) {
        AcquisitionToolbarVO acquisitionToolbarVO2;
        String str4;
        String str5;
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO2;
        Object obj = null;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 63;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            acquisitionToolbarVO2 = null;
        } else {
            acquisitionToolbarVO2 = acquisitionToolbarVO;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtils + 9;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 75;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            str4 = null;
        } else {
            str4 = str;
        }
        if ((i & 8) != 0) {
            int i10 = IsEnabledMessage + 87;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str5 = null;
        } else {
            str5 = str2;
        }
        String str6 = (i & 16) != 0 ? null : str3;
        if ((i & 64) != 0) {
            int i11 = ColorUtils + 73;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
            acquisitionErrorLinkTextVO2 = null;
        } else {
            acquisitionErrorLinkTextVO2 = acquisitionErrorLinkTextVO;
        }
        this(acquisitionErrorEnum, acquisitionToolbarVO2, str4, str5, str6, list, acquisitionErrorLinkTextVO2, acquisitionScreenAnalyticsVO, (i & 256) != 0 ? null : acquisitionFeedbackEnum);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public final AcquisitionErrorVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionErrorVO acquisitionErrorVOAccess$getDEFAULT$cp = AcquisitionErrorVO.access$getDEFAULT$cp();
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionErrorVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 45;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionErrorEnum acquisitionErrorEnum = this.type;
        AcquisitionToolbarVO acquisitionToolbarVO = this.toolbar;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.image;
        List<AcquisitionComponentVO> list = this.footerButtons;
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO = this.linkTextButton;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        AcquisitionFeedbackEnum acquisitionFeedbackEnum = this.feedbackType;
        StringBuilder sb = new StringBuilder("AcquisitionErrorVO(type=");
        sb.append(acquisitionErrorEnum);
        sb.append(", toolbar=");
        sb.append(acquisitionToolbarVO);
        sb.append(", title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", image=");
        sb.append(str3);
        sb.append(", footerButtons=");
        sb.append(list);
        sb.append(", linkTextButton=");
        sb.append(acquisitionErrorLinkTextVO);
        sb.append(", analytics=");
        sb.append(acquisitionScreenAnalyticsVO);
        sb.append(", feedbackType=");
        sb.append(acquisitionFeedbackEnum);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.type.hashCode();
        AcquisitionToolbarVO acquisitionToolbarVO = this.toolbar;
        int iHashCode4 = acquisitionToolbarVO == null ? 0 : acquisitionToolbarVO.hashCode();
        String str = this.title;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.image;
        if (str3 == null) {
            int i2 = IsEnabledMessage + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        int iHashCode7 = this.footerButtons.hashCode();
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO = this.linkTextButton;
        if (acquisitionErrorLinkTextVO == null) {
            int i4 = ColorUtils + 91;
            IsEnabledMessage = i4 % 128;
            iHashCode2 = i4 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = acquisitionErrorLinkTextVO.hashCode();
        }
        int iHashCode8 = this.analytics.hashCode();
        AcquisitionFeedbackEnum acquisitionFeedbackEnum = this.feedbackType;
        return (((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode8) * 31) + (acquisitionFeedbackEnum != null ? acquisitionFeedbackEnum.hashCode() : 0);
    }

    public final AcquisitionErrorEnum getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionErrorEnum acquisitionErrorEnum = this.type;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionErrorEnum;
    }

    public final AcquisitionToolbarVO getToolbar() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionToolbarVO acquisitionToolbarVO = this.toolbar;
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        return acquisitionToolbarVO;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 57 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionErrorLinkTextVO getLinkTextButton() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.linkTextButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.image;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AcquisitionComponentVO> getFooterButtons() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionComponentVO> list = this.footerButtons;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionFeedbackEnum getFeedbackType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.feedbackType;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionScreenAnalyticsVO getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return acquisitionScreenAnalyticsVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionErrorVO)) {
            return false;
        }
        AcquisitionErrorVO acquisitionErrorVO = (AcquisitionErrorVO) other;
        if (this.type != acquisitionErrorVO.type) {
            return false;
        }
        if (!Intrinsics.areEqual(this.toolbar, acquisitionErrorVO.toolbar)) {
            int i2 = IsEnabledMessage + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, acquisitionErrorVO.title) || !Intrinsics.areEqual(this.description, acquisitionErrorVO.description) || !Intrinsics.areEqual(this.image, acquisitionErrorVO.image) || (!Intrinsics.areEqual(this.footerButtons, acquisitionErrorVO.footerButtons))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.linkTextButton, acquisitionErrorVO.linkTextButton)) {
            int i4 = ColorUtils + 103;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.analytics, acquisitionErrorVO.analytics)) {
            if (this.feedbackType == acquisitionErrorVO.feedbackType) {
                return true;
            }
            int i5 = ColorUtils + 33;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 != 0;
        }
        int i6 = ColorUtils + 35;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 3 / 0;
        }
        return false;
    }

    public final AcquisitionErrorVO copy(AcquisitionErrorEnum type, AcquisitionToolbarVO toolbar, String title, String description, String image, List<? extends AcquisitionComponentVO> footerButtons, AcquisitionErrorLinkTextVO linkTextButton, AcquisitionScreenAnalyticsVO analytics, AcquisitionFeedbackEnum feedbackType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(footerButtons, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        AcquisitionErrorVO acquisitionErrorVO = new AcquisitionErrorVO(type, toolbar, title, description, image, footerButtons, linkTextButton, analytics, feedbackType);
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionErrorVO;
        }
        throw null;
    }

    public final AcquisitionFeedbackEnum component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionFeedbackEnum acquisitionFeedbackEnum = this.feedbackType;
        int i4 = i2 + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFeedbackEnum;
    }

    public final AcquisitionScreenAnalyticsVO component8() {
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            acquisitionScreenAnalyticsVO = this.analytics;
            int i4 = 11 / 0;
        } else {
            acquisitionScreenAnalyticsVO = this.analytics;
        }
        int i5 = i3 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionScreenAnalyticsVO;
    }

    public final AcquisitionErrorLinkTextVO component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO = this.linkTextButton;
        int i4 = i3 + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionErrorLinkTextVO;
        }
        throw null;
    }

    public final List<AcquisitionComponentVO> component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionComponentVO> list = this.footerButtons;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AcquisitionToolbarVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionToolbarVO acquisitionToolbarVO = this.toolbar;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionToolbarVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionErrorEnum component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionErrorVO copy$default(AcquisitionErrorVO acquisitionErrorVO, AcquisitionErrorEnum acquisitionErrorEnum, AcquisitionToolbarVO acquisitionToolbarVO, String str, String str2, String str3, List list, AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, AcquisitionFeedbackEnum acquisitionFeedbackEnum, int i, Object obj) {
        AcquisitionToolbarVO acquisitionToolbarVO2;
        List list2;
        int i2 = 2 % 2;
        AcquisitionErrorEnum acquisitionErrorEnum2 = (i & 1) != 0 ? acquisitionErrorVO.type : acquisitionErrorEnum;
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 79;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                AcquisitionToolbarVO acquisitionToolbarVO3 = acquisitionErrorVO.toolbar;
                obj2.hashCode();
                throw null;
            }
            acquisitionToolbarVO2 = acquisitionErrorVO.toolbar;
        } else {
            acquisitionToolbarVO2 = acquisitionToolbarVO;
        }
        String str4 = (i & 4) != 0 ? acquisitionErrorVO.title : str;
        String str5 = (i & 8) != 0 ? acquisitionErrorVO.description : str2;
        String str6 = (i & 16) != 0 ? acquisitionErrorVO.image : str3;
        if ((i & 32) != 0) {
            int i4 = IsEnabledMessage + 93;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                List<AcquisitionComponentVO> list3 = acquisitionErrorVO.footerButtons;
                throw null;
            }
            list2 = acquisitionErrorVO.footerButtons;
        } else {
            list2 = list;
        }
        AcquisitionErrorVO acquisitionErrorVOCopy = acquisitionErrorVO.copy(acquisitionErrorEnum2, acquisitionToolbarVO2, str4, str5, str6, list2, (i & 64) != 0 ? acquisitionErrorVO.linkTextButton : acquisitionErrorLinkTextVO, (i & 128) != 0 ? acquisitionErrorVO.analytics : acquisitionScreenAnalyticsVO, (i & 256) != 0 ? acquisitionErrorVO.feedbackType : acquisitionFeedbackEnum);
        int i5 = ColorUtils + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionErrorVOCopy;
        }
        throw null;
    }

    public static final /* synthetic */ AcquisitionErrorVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionErrorVO acquisitionErrorVO = DEFAULT;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionErrorVO;
    }
}
