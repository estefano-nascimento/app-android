package br.com.xpinc.stock.home.investment.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAnalyticsImpl_Factory implements Factory<InvestmentAnalyticsImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> ColorUtils;
    private final Provider<XpIncBrandsRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        InvestmentAnalyticsImpl investmentAnalyticsImplFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 33 / 0;
        }
        return investmentAnalyticsImplFlutterError;
    }

    private InvestmentAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
    }

    private InvestmentAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        InvestmentAnalyticsImpl investmentAnalyticsImpl = new InvestmentAnalyticsImpl(this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAnalyticsImpl;
    }

    public static InvestmentAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        InvestmentAnalyticsImpl_Factory investmentAnalyticsImpl_Factory = new InvestmentAnalyticsImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAnalyticsImpl_Factory;
    }
}
