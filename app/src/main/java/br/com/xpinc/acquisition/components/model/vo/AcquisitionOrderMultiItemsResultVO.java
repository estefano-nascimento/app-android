package br.com.xpinc.acquisition.components.model.vo;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderMultiItemsResultVO;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "actions", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "analytics", "<init>", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;)V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "getActions", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionOrderMultiItemsResultVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionOrderMultiItemsResultVO DEFAULT = new AcquisitionOrderMultiItemsResultVO(AcquisitionOrderResultActionVO.INSTANCE.getDEFAULT(), AcquisitionAnalyticsVO.INSTANCE.getDEFAULT());
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionOrderResultActionVO actions;
    private final AcquisitionAnalyticsVO analytics;

    public AcquisitionOrderMultiItemsResultVO(AcquisitionOrderResultActionVO acquisitionOrderResultActionVO, AcquisitionAnalyticsVO acquisitionAnalyticsVO) {
        Intrinsics.checkNotNullParameter(acquisitionOrderResultActionVO, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsVO, "");
        this.actions = acquisitionOrderResultActionVO;
        this.analytics = acquisitionAnalyticsVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderMultiItemsResultVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderMultiItemsResultVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderMultiItemsResultVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderMultiItemsResultVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public final AcquisitionOrderMultiItemsResultVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionOrderMultiItemsResultVO acquisitionOrderMultiItemsResultVOAccess$getDEFAULT$cp = AcquisitionOrderMultiItemsResultVO.access$getDEFAULT$cp();
            int i4 = IsEnabledMessage + 73;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return acquisitionOrderMultiItemsResultVOAccess$getDEFAULT$cp;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 3;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public final AcquisitionAnalyticsVO getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsVO acquisitionAnalyticsVO = this.analytics;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsVO;
    }

    public final AcquisitionOrderResultActionVO getActions() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionOrderResultActionVO acquisitionOrderResultActionVO = this.actions;
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionOrderResultActionVO;
        }
        throw null;
    }

    public static final /* synthetic */ AcquisitionOrderMultiItemsResultVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionOrderMultiItemsResultVO acquisitionOrderMultiItemsResultVO = DEFAULT;
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return acquisitionOrderMultiItemsResultVO;
    }
}
