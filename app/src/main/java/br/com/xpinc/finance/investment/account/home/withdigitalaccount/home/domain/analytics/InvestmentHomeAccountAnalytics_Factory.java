package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentHomeAccountAnalytics_Factory implements Factory<InvestmentHomeAccountAnalytics> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<InvestmentAccountHomeActivity> ColorUtils;
    private final Provider<IAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeAccountAnalytics investmentHomeAccountAnalyticsColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentHomeAccountAnalyticsColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InvestmentHomeAccountAnalytics_Factory(Provider<InvestmentAccountHomeActivity> provider, Provider<IAnalytics> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private InvestmentHomeAccountAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        InvestmentHomeAccountAnalytics investmentHomeAccountAnalytics = new InvestmentHomeAccountAnalytics(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentHomeAccountAnalytics;
        }
        throw null;
    }

    public static InvestmentHomeAccountAnalytics_Factory ColorUtilsCompanion(Provider<InvestmentAccountHomeActivity> provider, Provider<IAnalytics> provider2) {
        int i = 2 % 2;
        InvestmentHomeAccountAnalytics_Factory investmentHomeAccountAnalytics_Factory = new InvestmentHomeAccountAnalytics_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return investmentHomeAccountAnalytics_Factory;
    }
}
