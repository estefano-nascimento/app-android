package br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics;

import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CollapsedTransferReceiptAnalytics_Factory implements Factory<CollapsedTransferReceiptAnalytics> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<String> FlutterError;
    private final Provider<CollapsedTransferReceiptActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private CollapsedTransferReceiptAnalytics_Factory(Provider<CollapsedTransferReceiptActivity> provider, Provider<IAnalytics> provider2, Provider<String> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
    }

    private CollapsedTransferReceiptAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        CollapsedTransferReceiptAnalytics collapsedTransferReceiptAnalytics = new CollapsedTransferReceiptAnalytics(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return collapsedTransferReceiptAnalytics;
    }

    public static CollapsedTransferReceiptAnalytics_Factory ColorUtils(Provider<CollapsedTransferReceiptActivity> provider, Provider<IAnalytics> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        CollapsedTransferReceiptAnalytics_Factory collapsedTransferReceiptAnalytics_Factory = new CollapsedTransferReceiptAnalytics_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return collapsedTransferReceiptAnalytics_Factory;
    }
}
