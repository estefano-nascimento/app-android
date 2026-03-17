package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.data.service.InsightsContentService;
import br.com.xpinc.stock.analysis.insight.di.InsightsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class InsightsModule_Companion_ProvideInsightsContentServiceFactory implements Factory<InsightsContentService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final InsightsModule.Companion IsEnabledMessage;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        InsightsContentService insightsContentServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return insightsContentServiceColorUtilsCompanion;
    }

    private InsightsContentService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InsightsContentService insightsContentServiceColorUtils = ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return insightsContentServiceColorUtils;
    }

    private static InsightsContentService ColorUtils(InsightsModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InsightsContentService insightsContentService = (InsightsContentService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return insightsContentService;
    }
}
