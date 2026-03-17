package br.com.xpinc.finance.activation.advertisement.domain.interactor;

import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountBannerRepository;
import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountWaitListRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementInteractor_Factory implements Factory<DigitalAccountAdvertisementInteractor> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IDigitalAccountActivationAntiFraudRepository> ColorUtils;
    private final Provider<IDigitalAccountBannerRepository> ColorUtilsCompanion;
    private final Provider<IDigitalAccountWaitListRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        DigitalAccountAdvertisementInteractor digitalAccountAdvertisementInteractorFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountAdvertisementInteractorFlutterError;
    }

    private DigitalAccountAdvertisementInteractor_Factory(Provider<IDigitalAccountWaitListRepository> provider, Provider<IDigitalAccountBannerRepository> provider2, Provider<IDigitalAccountActivationAntiFraudRepository> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.ColorUtils = provider3;
    }

    private DigitalAccountAdvertisementInteractor FlutterError() {
        int i = 2 % 2;
        DigitalAccountAdvertisementInteractor digitalAccountAdvertisementInteractor = new DigitalAccountAdvertisementInteractor(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
        return digitalAccountAdvertisementInteractor;
    }

    public static DigitalAccountAdvertisementInteractor_Factory ColorUtilsCompanion(Provider<IDigitalAccountWaitListRepository> provider, Provider<IDigitalAccountBannerRepository> provider2, Provider<IDigitalAccountActivationAntiFraudRepository> provider3) {
        int i = 2 % 2;
        DigitalAccountAdvertisementInteractor_Factory digitalAccountAdvertisementInteractor_Factory = new DigitalAccountAdvertisementInteractor_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountAdvertisementInteractor_Factory;
        }
        throw null;
    }
}
