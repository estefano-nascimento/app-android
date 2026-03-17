package br.com.xpinc.finance.transference.receipt.collapsed.presentation;

import br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.ICollapsedTransferReceiptAnalytics;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CollapsedTransferReceiptViewModel_Factory implements Factory<CollapsedTransferReceiptViewModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ICollapsedTransferReceiptAnalytics> ColorUtils;
    private final Provider<ReceiptVO> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CollapsedTransferReceiptViewModel collapsedTransferReceiptViewModelFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return collapsedTransferReceiptViewModelFlutterError;
    }

    private CollapsedTransferReceiptViewModel_Factory(Provider<ReceiptVO> provider, Provider<ICollapsedTransferReceiptAnalytics> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
    }

    private CollapsedTransferReceiptViewModel FlutterError() {
        int i = 2 % 2;
        CollapsedTransferReceiptViewModel collapsedTransferReceiptViewModel = new CollapsedTransferReceiptViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return collapsedTransferReceiptViewModel;
    }

    public static CollapsedTransferReceiptViewModel_Factory FlutterError(Provider<ReceiptVO> provider, Provider<ICollapsedTransferReceiptAnalytics> provider2) {
        int i = 2 % 2;
        CollapsedTransferReceiptViewModel_Factory collapsedTransferReceiptViewModel_Factory = new CollapsedTransferReceiptViewModel_Factory(provider, provider2);
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return collapsedTransferReceiptViewModel_Factory;
    }
}
