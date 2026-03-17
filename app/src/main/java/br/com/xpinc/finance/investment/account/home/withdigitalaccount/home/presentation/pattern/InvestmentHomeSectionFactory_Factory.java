package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.pattern;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentHomeSectionFactory_Factory implements Factory<InvestmentHomeSectionFactory> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<IRunningAppStrategy> ColorUtils;
    private final Provider<SelectedFlavor> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentHomeSectionFactory investmentHomeSectionFactoryIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 99;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentHomeSectionFactoryIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InvestmentHomeSectionFactory_Factory(Provider<Resources> provider, Provider<SelectedFlavor> provider2, Provider<IRunningAppStrategy> provider3, Provider<String> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessage = provider4;
    }

    private InvestmentHomeSectionFactory IsEnabledMessage() {
        int i = 2 % 2;
        InvestmentHomeSectionFactory investmentHomeSectionFactory = new InvestmentHomeSectionFactory(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentHomeSectionFactory;
        }
        throw null;
    }

    public static InvestmentHomeSectionFactory_Factory ColorUtils(Provider<Resources> provider, Provider<SelectedFlavor> provider2, Provider<IRunningAppStrategy> provider3, Provider<String> provider4) {
        int i = 2 % 2;
        InvestmentHomeSectionFactory_Factory investmentHomeSectionFactory_Factory = new InvestmentHomeSectionFactory_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return investmentHomeSectionFactory_Factory;
    }
}
