package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.modules;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.modules.InvestmentAccountHomeModule;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountHomeModule_Companion_ProvidesDeeplinkFactoryFactory implements Factory<IDeeplinkFactory> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<String> FlutterError;
    private final InvestmentAccountHomeModule.Companion IsEnabledMessage;
    private final Provider<IRunningAppStrategy> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactoryColorUtils = ColorUtils();
        int i4 = ColorUtils + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iDeeplinkFactoryColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IDeeplinkFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        }
        int i3 = 73 / 0;
        return IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
    }

    private static IDeeplinkFactory IsEnabledMessageCompanion(InvestmentAccountHomeModule.Companion companion, String str, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactory = (IDeeplinkFactory) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(str, iRunningAppStrategy), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return iDeeplinkFactory;
    }
}
