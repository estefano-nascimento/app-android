package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di;

import br.com.xpinc.finance.investmentaccount.service.IInvestmentAccountRequestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class InvestmentAccountHomeModuleBuilder_ProvidesInvestmentAccountRequestHandlerFactory implements Factory<IInvestmentAccountRequestHandler> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        IInvestmentAccountRequestHandler iInvestmentAccountRequestHandlerColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 85 / 0;
        }
        return iInvestmentAccountRequestHandlerColorUtilsCompanion;
    }

    private InvestmentAccountHomeModuleBuilder_ProvidesInvestmentAccountRequestHandlerFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private IInvestmentAccountRequestHandler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(this.FlutterError.get());
            obj.hashCode();
            throw null;
        }
        IInvestmentAccountRequestHandler iInvestmentAccountRequestHandlerFlutterError = FlutterError(this.FlutterError.get());
        int i3 = ColorUtils + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iInvestmentAccountRequestHandlerFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeModuleBuilder_ProvidesInvestmentAccountRequestHandlerFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        InvestmentAccountHomeModuleBuilder_ProvidesInvestmentAccountRequestHandlerFactory investmentAccountHomeModuleBuilder_ProvidesInvestmentAccountRequestHandlerFactory = new InvestmentAccountHomeModuleBuilder_ProvidesInvestmentAccountRequestHandlerFactory(provider);
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeModuleBuilder_ProvidesInvestmentAccountRequestHandlerFactory;
        }
        throw null;
    }

    private static IInvestmentAccountRequestHandler FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IInvestmentAccountRequestHandler iInvestmentAccountRequestHandler = (IInvestmentAccountRequestHandler) Preconditions.IsEnabledMessage(InvestmentAccountHomeModuleBuilder.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return iInvestmentAccountRequestHandler;
    }
}
