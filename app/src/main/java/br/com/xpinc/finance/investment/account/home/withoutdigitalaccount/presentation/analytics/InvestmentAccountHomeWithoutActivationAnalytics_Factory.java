package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.analytics;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeWithoutActivationAnalytics_Factory implements Factory<InvestmentAccountHomeWithoutActivationAnalytics> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<AppCompatActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        InvestmentAccountHomeWithoutActivationAnalytics investmentAccountHomeWithoutActivationAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return investmentAccountHomeWithoutActivationAnalyticsIsEnabledMessageCompanion;
        }
        throw null;
    }

    private InvestmentAccountHomeWithoutActivationAnalytics_Factory(Provider<IAnalytics> provider, Provider<AppCompatActivity> provider2) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private InvestmentAccountHomeWithoutActivationAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationAnalytics investmentAccountHomeWithoutActivationAnalytics = new InvestmentAccountHomeWithoutActivationAnalytics(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeWithoutActivationAnalytics;
        }
        throw null;
    }

    public static InvestmentAccountHomeWithoutActivationAnalytics_Factory FlutterError(Provider<IAnalytics> provider, Provider<AppCompatActivity> provider2) {
        int i = 2 % 2;
        InvestmentAccountHomeWithoutActivationAnalytics_Factory investmentAccountHomeWithoutActivationAnalytics_Factory = new InvestmentAccountHomeWithoutActivationAnalytics_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountHomeWithoutActivationAnalytics_Factory;
        }
        throw null;
    }
}
