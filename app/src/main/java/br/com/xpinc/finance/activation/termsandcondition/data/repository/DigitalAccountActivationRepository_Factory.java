package br.com.xpinc.finance.activation.termsandcondition.data.repository;

import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountActivationRepository_Factory implements Factory<DigitalAccountActivationRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IActivationRequestHandler> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        DigitalAccountActivationRepository digitalAccountActivationRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 90 / 0;
        }
        return digitalAccountActivationRepositoryIsEnabledMessageCompanion;
    }

    private DigitalAccountActivationRepository_Factory(Provider<IActivationRequestHandler> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private DigitalAccountActivationRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountActivationRepository digitalAccountActivationRepository = new DigitalAccountActivationRepository(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountActivationRepository;
        }
        throw null;
    }

    public static DigitalAccountActivationRepository_Factory IsEnabledMessage(Provider<IActivationRequestHandler> provider) {
        int i = 2 % 2;
        DigitalAccountActivationRepository_Factory digitalAccountActivationRepository_Factory = new DigitalAccountActivationRepository_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountActivationRepository_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
