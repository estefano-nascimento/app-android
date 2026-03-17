package br.com.xpinc.finance.activation.advertisement.data.repository;

import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountActivationAntiFraudRepository_Factory implements Factory<DigitalAccountActivationAntiFraudRepository> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<ICache> IsEnabledMessage;
    private final Provider<IActivationRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepositoryFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountActivationAntiFraudRepositoryFlutterError;
    }

    private DigitalAccountActivationAntiFraudRepository_Factory(Provider<ICache> provider, Provider<IActivationRequestHandler> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private DigitalAccountActivationAntiFraudRepository FlutterError() {
        int i = 2 % 2;
        DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository = new DigitalAccountActivationAntiFraudRepository(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountActivationAntiFraudRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountActivationAntiFraudRepository_Factory FlutterError(Provider<ICache> provider, Provider<IActivationRequestHandler> provider2) {
        int i = 2 % 2;
        DigitalAccountActivationAntiFraudRepository_Factory digitalAccountActivationAntiFraudRepository_Factory = new DigitalAccountActivationAntiFraudRepository_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 31 / 0;
        }
        return digitalAccountActivationAntiFraudRepository_Factory;
    }
}
