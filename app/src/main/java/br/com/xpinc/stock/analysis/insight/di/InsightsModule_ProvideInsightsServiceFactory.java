package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.data.service.InsightsService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsModule_ProvideInsightsServiceFactory implements Factory<InsightsService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InsightsService insightsServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return insightsServiceColorUtilsCompanion;
    }

    private InsightsModule_ProvideInsightsServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private InsightsService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InsightsService insightsServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = FlutterError + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return insightsServiceIsEnabledMessage;
    }

    public static InsightsModule_ProvideInsightsServiceFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        InsightsModule_ProvideInsightsServiceFactory insightsModule_ProvideInsightsServiceFactory = new InsightsModule_ProvideInsightsServiceFactory(provider);
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return insightsModule_ProvideInsightsServiceFactory;
    }

    private static InsightsService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InsightsService insightsService = (InsightsService) Preconditions.IsEnabledMessage(InsightsModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return insightsService;
    }
}
