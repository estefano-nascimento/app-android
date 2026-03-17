package br.com.xpinc.finance.transference.receipt.expanded.domain.analytics;

import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandedTransferReceiptAnalytics_Factory implements Factory<ExpandedTransferReceiptAnalytics> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ExpandedTransferReceiptActivity> ColorUtils;
    private final Provider<IAnalytics> ColorUtilsCompanion;
    private final Provider<String> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExpandedTransferReceiptAnalytics expandedTransferReceiptAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return expandedTransferReceiptAnalyticsIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ExpandedTransferReceiptAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ExpandedTransferReceiptAnalytics expandedTransferReceiptAnalytics = new ExpandedTransferReceiptAnalytics(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return expandedTransferReceiptAnalytics;
    }
}
