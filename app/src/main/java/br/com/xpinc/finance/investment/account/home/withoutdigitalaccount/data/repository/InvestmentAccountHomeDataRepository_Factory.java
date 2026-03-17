package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountData;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeDataRepository_Factory implements Factory<InvestmentAccountHomeDataRepository> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<SchedulerFacade> ColorUtilsCompanion;
    private final Provider<IDigitalAccountRequestHandler> IsEnabledMessage;
    private final Provider<IMapper<DigitalAccountDataResponse, InvestmentAccountData>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        InvestmentAccountHomeDataRepository investmentAccountHomeDataRepositoryColorUtils = ColorUtils();
        int i3 = FlutterError + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return investmentAccountHomeDataRepositoryColorUtils;
    }

    private InvestmentAccountHomeDataRepository_Factory(Provider<IDigitalAccountRequestHandler> provider, Provider<SchedulerFacade> provider2, Provider<IMapper<DigitalAccountDataResponse, InvestmentAccountData>> provider3) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private InvestmentAccountHomeDataRepository ColorUtils() {
        int i = 2 % 2;
        InvestmentAccountHomeDataRepository investmentAccountHomeDataRepository = new InvestmentAccountHomeDataRepository(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeDataRepository;
        }
        throw null;
    }

    public static InvestmentAccountHomeDataRepository_Factory ColorUtils(Provider<IDigitalAccountRequestHandler> provider, Provider<SchedulerFacade> provider2, Provider<IMapper<DigitalAccountDataResponse, InvestmentAccountData>> provider3) {
        int i = 2 % 2;
        InvestmentAccountHomeDataRepository_Factory investmentAccountHomeDataRepository_Factory = new InvestmentAccountHomeDataRepository_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeDataRepository_Factory;
    }
}
