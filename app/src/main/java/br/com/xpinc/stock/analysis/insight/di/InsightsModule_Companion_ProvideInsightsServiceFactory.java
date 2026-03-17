package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.data.service.InsightsService;
import br.com.xpinc.stock.analysis.insight.di.InsightsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class InsightsModule_Companion_ProvideInsightsServiceFactory implements Factory<InsightsService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> FlutterError;
    private final InsightsModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        int i3 = 2 / 0;
        return ColorUtilsCompanion();
    }

    private InsightsService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        throw null;
    }

    private static InsightsService ColorUtilsCompanion(InsightsModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (InsightsService) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
