package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.InvestmentAccountHomeModuleBuilder;
import br.com.xpinc.finance.investmentaccount.service.IInvestmentAccountRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountHomeModuleBuilder_Companion_ProvidesInvestmentAccountRequestHandlerFactory implements Factory<IInvestmentAccountRequestHandler> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final InvestmentAccountHomeModuleBuilder.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IInvestmentAccountRequestHandler iInvestmentAccountRequestHandlerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iInvestmentAccountRequestHandlerIsEnabledMessageCompanion;
    }

    private IInvestmentAccountRequestHandler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IInvestmentAccountRequestHandler iInvestmentAccountRequestHandlerColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iInvestmentAccountRequestHandlerColorUtils;
    }

    private static IInvestmentAccountRequestHandler ColorUtils(InvestmentAccountHomeModuleBuilder.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IInvestmentAccountRequestHandler iInvestmentAccountRequestHandler = (IInvestmentAccountRequestHandler) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iInvestmentAccountRequestHandler;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
