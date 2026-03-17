package br.com.xpinc.stock.analysis.insight.data;

import br.com.xpinc.stock.analysis.insight.data.service.InsightsContentService;
import br.com.xpinc.stock.analysis.insight.data.service.InsightsService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsRepositoryImpl_Factory implements Factory<InsightsRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<InsightsContentService> ColorUtilsCompanion;
    private final Provider<InsightsService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        InsightsRepositoryImpl insightsRepositoryImplColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return insightsRepositoryImplColorUtils;
    }

    private InsightsRepositoryImpl_Factory(Provider<InsightsService> provider, Provider<InsightsContentService> provider2) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private InsightsRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        InsightsRepositoryImpl insightsRepositoryImpl = new InsightsRepositoryImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return insightsRepositoryImpl;
    }

    public static InsightsRepositoryImpl_Factory IsEnabledMessage(Provider<InsightsService> provider, Provider<InsightsContentService> provider2) {
        int i = 2 % 2;
        InsightsRepositoryImpl_Factory insightsRepositoryImpl_Factory = new InsightsRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return insightsRepositoryImpl_Factory;
    }
}
