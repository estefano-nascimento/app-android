package br.com.xpinc.finance.activation.advertisement.data.repository;

import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.finance.activation.service.model.BannerResponse;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountBannerRepository_Factory implements Factory<DigitalAccountBannerRepository> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IActivationRequestHandler> ColorUtilsCompanion;
    private final Provider<IMapper<BannerResponse, DigitalAccountBanner>> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountBannerRepository digitalAccountBannerRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountBannerRepositoryIsEnabledMessageCompanion;
    }

    private DigitalAccountBannerRepository_Factory(Provider<IActivationRequestHandler> provider, Provider<IMapper<BannerResponse, DigitalAccountBanner>> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private DigitalAccountBannerRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountBannerRepository digitalAccountBannerRepository = new DigitalAccountBannerRepository(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountBannerRepository;
    }

    public static DigitalAccountBannerRepository_Factory IsEnabledMessageCompanion(Provider<IActivationRequestHandler> provider, Provider<IMapper<BannerResponse, DigitalAccountBanner>> provider2) {
        int i = 2 % 2;
        DigitalAccountBannerRepository_Factory digitalAccountBannerRepository_Factory = new DigitalAccountBannerRepository_Factory(provider, provider2);
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountBannerRepository_Factory;
        }
        throw null;
    }
}
