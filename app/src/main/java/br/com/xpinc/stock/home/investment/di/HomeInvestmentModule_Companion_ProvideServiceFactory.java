package br.com.xpinc.stock.home.investment.di;

import br.com.xpinc.stock.home.investment.data.InvestmentService;
import br.com.xpinc.stock.home.investment.di.HomeInvestmentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class HomeInvestmentModule_Companion_ProvideServiceFactory implements Factory<InvestmentService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessage;
    private final HomeInvestmentModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentService investmentServiceFlutterError = FlutterError();
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return investmentServiceFlutterError;
    }

    private InvestmentService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentService investmentServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static InvestmentService IsEnabledMessageCompanion(HomeInvestmentModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentService investmentService = (InvestmentService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return investmentService;
        }
        throw null;
    }
}
