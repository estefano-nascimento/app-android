package br.com.xp.main.v2.main.data;

import br.com.xpinc.mobile.commons.monitor.log.logger.dynatrace.DynatraceLoggerImpl;
import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AppInitTrackerImpl_Factory implements Factory<AppInitTrackerImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<RemoteConfigCache> FlutterError;
    private final Provider<DynatraceLoggerImpl> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AppInitTrackerImpl appInitTrackerImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return appInitTrackerImplIsEnabledMessageCompanion;
    }

    private AppInitTrackerImpl_Factory(Provider<DynatraceLoggerImpl> provider, Provider<RemoteConfigCache> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
    }

    private AppInitTrackerImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AppInitTrackerImpl appInitTrackerImpl = new AppInitTrackerImpl(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return appInitTrackerImpl;
        }
        throw null;
    }

    public static AppInitTrackerImpl_Factory ColorUtilsCompanion(Provider<DynatraceLoggerImpl> provider, Provider<RemoteConfigCache> provider2) {
        int i = 2 % 2;
        AppInitTrackerImpl_Factory appInitTrackerImpl_Factory = new AppInitTrackerImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return appInitTrackerImpl_Factory;
    }
}
