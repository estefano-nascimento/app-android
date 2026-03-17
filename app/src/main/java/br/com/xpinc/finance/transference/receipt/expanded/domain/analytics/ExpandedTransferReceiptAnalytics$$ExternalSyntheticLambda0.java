package br.com.xpinc.finance.transference.receipt.expanded.domain.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ExpandedTransferReceiptAnalytics$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ ExpandedTransferReceiptAnalytics IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ExpandedTransferReceiptAnalytics.FlutterError(this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = ExpandedTransferReceiptAnalytics.FlutterError(this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj);
        int i3 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsFlutterError;
    }
}
