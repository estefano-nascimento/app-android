package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeCanReactivateRepository_Factory implements Factory<InvestmentAccountHomeCanReactivateRepository> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IDigitalAccountRequestHandler> ColorUtils;
    private final Provider<SchedulerFacade> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeCanReactivateRepository investmentAccountHomeCanReactivateRepositoryColorUtils = ColorUtils();
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeCanReactivateRepositoryColorUtils;
    }

    private InvestmentAccountHomeCanReactivateRepository_Factory(Provider<IDigitalAccountRequestHandler> provider, Provider<SchedulerFacade> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
    }

    private InvestmentAccountHomeCanReactivateRepository ColorUtils() {
        int i = 2 % 2;
        InvestmentAccountHomeCanReactivateRepository investmentAccountHomeCanReactivateRepository = new InvestmentAccountHomeCanReactivateRepository(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeCanReactivateRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeCanReactivateRepository_Factory IsEnabledMessageCompanion(Provider<IDigitalAccountRequestHandler> provider, Provider<SchedulerFacade> provider2) {
        int i = 2 % 2;
        InvestmentAccountHomeCanReactivateRepository_Factory investmentAccountHomeCanReactivateRepository_Factory = new InvestmentAccountHomeCanReactivateRepository_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeCanReactivateRepository_Factory;
        }
        throw null;
    }
}
