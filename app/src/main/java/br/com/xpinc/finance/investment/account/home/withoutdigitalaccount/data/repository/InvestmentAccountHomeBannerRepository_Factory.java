package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeBannerRepository_Factory implements Factory<InvestmentAccountHomeBannerRepository> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IDigitalAccountRequestHandler> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        InvestmentAccountHomeBannerRepository investmentAccountHomeBannerRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return investmentAccountHomeBannerRepositoryIsEnabledMessageCompanion;
        }
        throw null;
    }

    private InvestmentAccountHomeBannerRepository_Factory(Provider<IDigitalAccountRequestHandler> provider, Provider<SchedulerFacade> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private InvestmentAccountHomeBannerRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentAccountHomeBannerRepository investmentAccountHomeBannerRepository = new InvestmentAccountHomeBannerRepository(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 90 / 0;
        }
        return investmentAccountHomeBannerRepository;
    }

    public static InvestmentAccountHomeBannerRepository_Factory ColorUtilsCompanion(Provider<IDigitalAccountRequestHandler> provider, Provider<SchedulerFacade> provider2) {
        int i = 2 % 2;
        InvestmentAccountHomeBannerRepository_Factory investmentAccountHomeBannerRepository_Factory = new InvestmentAccountHomeBannerRepository_Factory(provider, provider2);
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeBannerRepository_Factory;
    }
}
