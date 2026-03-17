package br.com.xpinc.pix.pix_receipts.expanded.presentation;

import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractor;
import br.com.xpinc.pix.pix_receipts.base.domain.model.ReceiptInformation;
import br.com.xpinc.pix.pix_receipts.base.presentation.IPixReceiptUIModel;
import br.com.xpinc.pix.pix_receipts.expanded.domain.IPixReceiptExpandedAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixReceiptExpandedViewModel_Factory implements Factory<PixReceiptExpandedViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IPixReceiptInteractor> ColorUtils;
    private final Provider<ReceiptInformation> ColorUtilsCompanion;
    private final Provider<DispatcherFacade> FlutterError;
    private final Provider<IPixReceiptExpandedAnalytics> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;
    private final Provider<IReporter> Messages_gKt;
    private final Provider<IPixReceiptUIModel> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptExpandedViewModel pixReceiptExpandedViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 59;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixReceiptExpandedViewModelIsEnabledMessage;
    }

    private PixReceiptExpandedViewModel_Factory(Provider<IPixReceiptInteractor> provider, Provider<IReporter> provider2, Provider<DispatcherFacade> provider3, Provider<IPixReceiptUIModel> provider4, Provider<IPixReceiptExpandedAnalytics> provider5, Provider<ReceiptInformation> provider6, Provider<String> provider7) {
        this.ColorUtils = provider;
        this.Messages_gKt = provider2;
        this.FlutterError = provider3;
        this.WakelockPlusApi = provider4;
        this.IsEnabledMessage = provider5;
        this.ColorUtilsCompanion = provider6;
        this.IsEnabledMessageCompanion = provider7;
    }

    private PixReceiptExpandedViewModel IsEnabledMessage() {
        int i = 2 % 2;
        PixReceiptExpandedViewModel pixReceiptExpandedViewModel = new PixReceiptExpandedViewModel(this.ColorUtils.get(), this.Messages_gKt.get(), this.FlutterError.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return pixReceiptExpandedViewModel;
    }

    public static PixReceiptExpandedViewModel_Factory IsEnabledMessage(Provider<IPixReceiptInteractor> provider, Provider<IReporter> provider2, Provider<DispatcherFacade> provider3, Provider<IPixReceiptUIModel> provider4, Provider<IPixReceiptExpandedAnalytics> provider5, Provider<ReceiptInformation> provider6, Provider<String> provider7) {
        int i = 2 % 2;
        PixReceiptExpandedViewModel_Factory pixReceiptExpandedViewModel_Factory = new PixReceiptExpandedViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pixReceiptExpandedViewModel_Factory;
        }
        throw null;
    }
}
