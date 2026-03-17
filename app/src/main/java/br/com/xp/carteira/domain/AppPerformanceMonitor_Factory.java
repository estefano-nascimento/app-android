package br.com.xp.carteira.domain;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AppPerformanceMonitor_Factory implements Factory<AppPerformanceMonitor> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AppPerformanceMonitor appPerformanceMonitorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return appPerformanceMonitorIsEnabledMessageCompanion;
    }

    private AppPerformanceMonitor_Factory(Provider<RemoteConfig> provider) {
        this.FlutterError = provider;
    }

    private AppPerformanceMonitor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AppPerformanceMonitor appPerformanceMonitor = new AppPerformanceMonitor(this.FlutterError.get());
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return appPerformanceMonitor;
        }
        throw null;
    }

    public static AppPerformanceMonitor_Factory ColorUtils(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        AppPerformanceMonitor_Factory appPerformanceMonitor_Factory = new AppPerformanceMonitor_Factory(provider);
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return appPerformanceMonitor_Factory;
    }
}
