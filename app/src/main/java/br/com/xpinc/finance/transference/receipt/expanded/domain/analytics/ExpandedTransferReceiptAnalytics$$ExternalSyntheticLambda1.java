package br.com.xpinc.finance.transference.receipt.expanded.domain.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ExpandedTransferReceiptAnalytics$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ ExpandedTransferReceiptAnalytics ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = ExpandedTransferReceiptAnalytics.IsEnabledMessage(this.ColorUtilsCompanion, (AnalyticsImpl.AnalyticsParams) obj);
        int i4 = ColorUtils + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }
}
