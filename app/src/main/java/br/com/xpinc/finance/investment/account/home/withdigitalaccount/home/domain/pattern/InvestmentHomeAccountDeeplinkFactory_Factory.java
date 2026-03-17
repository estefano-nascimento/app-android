package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentHomeAccountDeeplinkFactory_Factory implements Factory<InvestmentHomeAccountDeeplinkFactory> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IRunningAppStrategy> ColorUtils;
    private final Provider<String> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InvestmentHomeAccountDeeplinkFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentHomeAccountDeeplinkFactory investmentHomeAccountDeeplinkFactory = new InvestmentHomeAccountDeeplinkFactory(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentHomeAccountDeeplinkFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
