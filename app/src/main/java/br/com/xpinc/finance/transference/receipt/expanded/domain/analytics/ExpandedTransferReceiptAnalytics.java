package br.com.xpinc.finance.transference.receipt.expanded.domain.analytics;

import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/expanded/domain/analytics/ExpandedTransferReceiptAnalytics;", "Lbr/com/xpinc/finance/transference/receipt/expanded/domain/analytics/IExpandedTransferReceiptAnalytics;", "Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptActivity;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "", "p2", "<init>", "(Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptActivity;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Ljava/lang/String;)V", "FlutterError", "Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptActivity;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExpandedTransferReceiptAnalytics implements IExpandedTransferReceiptAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ExpandedTransferReceiptActivity ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    @Inject
    public ExpandedTransferReceiptAnalytics(ExpandedTransferReceiptActivity expandedTransferReceiptActivity, IAnalytics iAnalytics, String str) {
        Intrinsics.checkNotNullParameter(expandedTransferReceiptActivity, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = expandedTransferReceiptActivity;
        this.ColorUtilsCompanion = iAnalytics;
        this.IsEnabledMessage = str;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/expanded/domain/analytics/ExpandedTransferReceiptAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(ExpandedTransferReceiptAnalytics expandedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptAnalytics, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(expandedTransferReceiptAnalytics.IsEnabledMessage);
            analyticsParams.FlutterError("clique");
            return analyticsParams.IsEnabledMessage("fechar");
        }
        Intrinsics.checkNotNullParameter(expandedTransferReceiptAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(expandedTransferReceiptAnalytics.IsEnabledMessage);
        analyticsParams.FlutterError("clique");
        analyticsParams.IsEnabledMessage("fechar");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(ExpandedTransferReceiptAnalytics expandedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptAnalytics, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(expandedTransferReceiptAnalytics.IsEnabledMessage);
            analyticsParams.FlutterError("clique");
            analyticsParams.IsEnabledMessage("compartilhar");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(expandedTransferReceiptAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(expandedTransferReceiptAnalytics.IsEnabledMessage);
        analyticsParams.FlutterError("clique");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("compartilhar");
        int i3 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    static {
        int i = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 63 / 0;
        }
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams FlutterError(ExpandedTransferReceiptAnalytics expandedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = IsEnabledMessageCompanion(expandedTransferReceiptAnalytics, analyticsParams);
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessageCompanion;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(ExpandedTransferReceiptAnalytics expandedTransferReceiptAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(expandedTransferReceiptAnalytics, analyticsParams);
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return analyticsParamsColorUtilsCompanion;
    }
}
