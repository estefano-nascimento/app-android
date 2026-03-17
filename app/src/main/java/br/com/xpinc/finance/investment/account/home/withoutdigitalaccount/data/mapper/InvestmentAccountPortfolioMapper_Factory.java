package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountPortfolioMapper_Factory implements Factory<InvestmentAccountPortfolioMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountPortfolioMapper investmentAccountPortfolioMapperColorUtils = ColorUtils();
        int i4 = ColorUtils + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountPortfolioMapperColorUtils;
    }

    private InvestmentAccountPortfolioMapper_Factory(Provider<Resources> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private InvestmentAccountPortfolioMapper ColorUtils() {
        int i = 2 % 2;
        InvestmentAccountPortfolioMapper investmentAccountPortfolioMapper = new InvestmentAccountPortfolioMapper(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return investmentAccountPortfolioMapper;
    }

    public static InvestmentAccountPortfolioMapper_Factory IsEnabledMessageCompanion(Provider<Resources> provider) {
        int i = 2 % 2;
        InvestmentAccountPortfolioMapper_Factory investmentAccountPortfolioMapper_Factory = new InvestmentAccountPortfolioMapper_Factory(provider);
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountPortfolioMapper_Factory;
        }
        throw null;
    }
}
