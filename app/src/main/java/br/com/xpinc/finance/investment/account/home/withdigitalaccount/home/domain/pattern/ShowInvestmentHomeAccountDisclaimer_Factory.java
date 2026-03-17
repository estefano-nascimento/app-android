package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ShowInvestmentHomeAccountDisclaimer_Factory implements Factory<ShowInvestmentHomeAccountDisclaimer> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShowInvestmentHomeAccountDisclaimer showInvestmentHomeAccountDisclaimerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return showInvestmentHomeAccountDisclaimerIsEnabledMessageCompanion;
    }

    private ShowInvestmentHomeAccountDisclaimer_Factory(Provider<SharedPreferences> provider) {
        this.IsEnabledMessage = provider;
    }

    private ShowInvestmentHomeAccountDisclaimer IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ShowInvestmentHomeAccountDisclaimer showInvestmentHomeAccountDisclaimer = new ShowInvestmentHomeAccountDisclaimer(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return showInvestmentHomeAccountDisclaimer;
    }

    public static ShowInvestmentHomeAccountDisclaimer_Factory ColorUtils(Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        ShowInvestmentHomeAccountDisclaimer_Factory showInvestmentHomeAccountDisclaimer_Factory = new ShowInvestmentHomeAccountDisclaimer_Factory(provider);
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return showInvestmentHomeAccountDisclaimer_Factory;
    }
}
