package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.data.service.InsightsContentService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsModule_ProvideInsightsContentServiceFactory implements Factory<InsightsContentService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InsightsModule_ProvideInsightsContentServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private InsightsContentService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InsightsContentService insightsContentServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return insightsContentServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InsightsModule_ProvideInsightsContentServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        InsightsModule_ProvideInsightsContentServiceFactory insightsModule_ProvideInsightsContentServiceFactory = new InsightsModule_ProvideInsightsContentServiceFactory(provider);
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return insightsModule_ProvideInsightsContentServiceFactory;
    }

    private static InsightsContentService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InsightsContentService insightsContentService = (InsightsContentService) Preconditions.IsEnabledMessage(InsightsModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        int i5 = FlutterError + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return insightsContentService;
    }
}
