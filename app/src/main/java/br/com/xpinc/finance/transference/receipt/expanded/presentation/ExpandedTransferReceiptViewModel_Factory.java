package br.com.xpinc.finance.transference.receipt.expanded.presentation;

import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ExpandedTransferReceiptViewModel_Factory implements Factory<ExpandedTransferReceiptViewModel> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<TransferReceiptInformation> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> FlutterError;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private ExpandedTransferReceiptViewModel_Factory(Provider<TransferReceiptInformation> provider, Provider<SchedulerFacade> provider2, Provider<IReporter> provider3) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private ExpandedTransferReceiptViewModel ColorUtils() {
        int i = 2 % 2;
        ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel = new ExpandedTransferReceiptViewModel(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return expandedTransferReceiptViewModel;
    }

    public static ExpandedTransferReceiptViewModel_Factory FlutterError(Provider<TransferReceiptInformation> provider, Provider<SchedulerFacade> provider2, Provider<IReporter> provider3) {
        int i = 2 % 2;
        ExpandedTransferReceiptViewModel_Factory expandedTransferReceiptViewModel_Factory = new ExpandedTransferReceiptViewModel_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return expandedTransferReceiptViewModel_Factory;
    }
}
