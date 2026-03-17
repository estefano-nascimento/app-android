package br.com.xpinc.pix.pix_charge.flow.presentation;

import br.com.xpinc.finance.navigations.model.pix.PixChargeVO;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_charge.flow.domain.IPixChargeFlowInteractor;
import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import br.com.xpinc.pix.pix_charge.flow.presentation.analytics.IPixChargeFlowAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeFlowViewModel_Factory implements Factory<PixChargeFlowViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<DispatcherFacade> ColorUtils;
    private final Provider<PixChargeVO> ColorUtilsCompanion;
    private final Provider<IPixChargeFlowAnalytics> FlutterError;
    private final Provider<IPixChargeFlowInteractor> IsEnabledMessage;
    private final Provider<GenerateQrCodeRequest> IsEnabledMessageCompanion;
    private final Provider<IReporter> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        PixChargeFlowViewModel pixChargeFlowViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return pixChargeFlowViewModelIsEnabledMessageCompanion;
    }

    private PixChargeFlowViewModel_Factory(Provider<IPixChargeFlowInteractor> provider, Provider<GenerateQrCodeRequest> provider2, Provider<DispatcherFacade> provider3, Provider<PixChargeVO> provider4, Provider<IPixChargeFlowAnalytics> provider5, Provider<IReporter> provider6) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
        this.ColorUtilsCompanion = provider4;
        this.FlutterError = provider5;
        this.WakelockPlusApiCompanion = provider6;
    }

    private PixChargeFlowViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixChargeFlowViewModel pixChargeFlowViewModel = new PixChargeFlowViewModel(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.WakelockPlusApiCompanion.get());
        int i2 = ToggleMessage + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeFlowViewModel;
    }

    public static PixChargeFlowViewModel_Factory IsEnabledMessageCompanion(Provider<IPixChargeFlowInteractor> provider, Provider<GenerateQrCodeRequest> provider2, Provider<DispatcherFacade> provider3, Provider<PixChargeVO> provider4, Provider<IPixChargeFlowAnalytics> provider5, Provider<IReporter> provider6) {
        int i = 2 % 2;
        PixChargeFlowViewModel_Factory pixChargeFlowViewModel_Factory = new PixChargeFlowViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessage + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return pixChargeFlowViewModel_Factory;
        }
        throw null;
    }
}
