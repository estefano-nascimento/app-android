package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.modules;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeModule_ProvidesDeeplinkFactoryFactory implements Factory<IDeeplinkFactory> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<String> ColorUtils;
    private final Provider<IRunningAppStrategy> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactoryColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iDeeplinkFactoryColorUtils;
        }
        throw null;
    }

    private InvestmentAccountHomeModule_ProvidesDeeplinkFactoryFactory(Provider<String> provider, Provider<IRunningAppStrategy> provider2) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
    }

    private IDeeplinkFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.ColorUtils.get(), this.FlutterError.get());
        }
        IsEnabledMessage(this.ColorUtils.get(), this.FlutterError.get());
        throw null;
    }

    public static InvestmentAccountHomeModule_ProvidesDeeplinkFactoryFactory ColorUtils(Provider<String> provider, Provider<IRunningAppStrategy> provider2) {
        int i = 2 % 2;
        InvestmentAccountHomeModule_ProvidesDeeplinkFactoryFactory investmentAccountHomeModule_ProvidesDeeplinkFactoryFactory = new InvestmentAccountHomeModule_ProvidesDeeplinkFactoryFactory(provider, provider2);
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeModule_ProvidesDeeplinkFactoryFactory;
        }
        throw null;
    }

    private static IDeeplinkFactory IsEnabledMessage(String str, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactory = (IDeeplinkFactory) Preconditions.IsEnabledMessage(InvestmentAccountHomeModule.IsEnabledMessage(str, iRunningAppStrategy), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iDeeplinkFactory;
    }
}
