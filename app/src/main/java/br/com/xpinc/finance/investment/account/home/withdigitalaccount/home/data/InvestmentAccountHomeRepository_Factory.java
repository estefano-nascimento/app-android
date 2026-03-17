package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data;

import br.com.xpinc.finance.investmentaccount.service.IInvestmentAccountRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeRepository_Factory implements Factory<InvestmentAccountHomeRepository> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<IInvestmentAccountRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeRepository investmentAccountHomeRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeRepositoryColorUtilsCompanion;
    }

    private InvestmentAccountHomeRepository_Factory(Provider<IInvestmentAccountRequestHandler> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private InvestmentAccountHomeRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        InvestmentAccountHomeRepository investmentAccountHomeRepository = new InvestmentAccountHomeRepository(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeRepository;
    }

    public static InvestmentAccountHomeRepository_Factory ColorUtils(Provider<IInvestmentAccountRequestHandler> provider) {
        int i = 2 % 2;
        InvestmentAccountHomeRepository_Factory investmentAccountHomeRepository_Factory = new InvestmentAccountHomeRepository_Factory(provider);
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountHomeRepository_Factory;
    }
}
