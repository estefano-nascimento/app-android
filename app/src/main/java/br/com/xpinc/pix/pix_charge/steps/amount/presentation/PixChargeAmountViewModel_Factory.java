package br.com.xpinc.pix.pix_charge.steps.amount.presentation;

import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.IPixChargeAmountInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeAmountViewModel_Factory implements Factory<PixChargeAmountViewModel> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IPixChargeAmountInteractor> ColorUtils;
    private final Provider<DispatcherFacade> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixChargeAmountViewModel pixChargeAmountViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixChargeAmountViewModelIsEnabledMessage;
    }

    private PixChargeAmountViewModel_Factory(Provider<IPixChargeAmountInteractor> provider, Provider<DispatcherFacade> provider2, Provider<IReporter> provider3) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
    }

    private PixChargeAmountViewModel IsEnabledMessage() {
        int i = 2 % 2;
        PixChargeAmountViewModel pixChargeAmountViewModel = new PixChargeAmountViewModel(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pixChargeAmountViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixChargeAmountViewModel_Factory ColorUtilsCompanion(Provider<IPixChargeAmountInteractor> provider, Provider<DispatcherFacade> provider2, Provider<IReporter> provider3) {
        int i = 2 % 2;
        PixChargeAmountViewModel_Factory pixChargeAmountViewModel_Factory = new PixChargeAmountViewModel_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return pixChargeAmountViewModel_Factory;
    }
}
