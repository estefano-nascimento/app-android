package br.com.xpinc.stock.home.investment.di;

import br.com.xpinc.stock.home.investment.data.InvestmentService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class HomeInvestmentModule_ProvideServiceFactory implements Factory<InvestmentService> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InvestmentService investmentServiceFlutterError = FlutterError();
        int i4 = FlutterError + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return investmentServiceFlutterError;
    }

    private HomeInvestmentModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private InvestmentService FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.ColorUtils.get());
        }
        int i3 = 47 / 0;
        return ColorUtils(this.ColorUtils.get());
    }

    public static HomeInvestmentModule_ProvideServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        HomeInvestmentModule_ProvideServiceFactory homeInvestmentModule_ProvideServiceFactory = new HomeInvestmentModule_ProvideServiceFactory(provider);
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return homeInvestmentModule_ProvideServiceFactory;
    }

    private static InvestmentService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InvestmentService investmentService = (InvestmentService) Preconditions.IsEnabledMessage(HomeInvestmentModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
