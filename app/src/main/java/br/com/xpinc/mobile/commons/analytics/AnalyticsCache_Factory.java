package br.com.xpinc.mobile.commons.analytics;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AnalyticsCache_Factory implements Factory<AnalyticsCache> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<ICache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private AnalyticsCache_Factory(Provider<ICache> provider) {
        this.FlutterError = provider;
    }

    private AnalyticsCache ColorUtilsCompanion() {
        int i = 2 % 2;
        AnalyticsCache analyticsCache = new AnalyticsCache(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return analyticsCache;
    }

    public static AnalyticsCache_Factory ColorUtilsCompanion(Provider<ICache> provider) {
        int i = 2 % 2;
        AnalyticsCache_Factory analyticsCache_Factory = new AnalyticsCache_Factory(provider);
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 41 / 0;
        }
        return analyticsCache_Factory;
    }
}
