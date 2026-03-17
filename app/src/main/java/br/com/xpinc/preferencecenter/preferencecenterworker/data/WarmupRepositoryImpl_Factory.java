package br.com.xpinc.preferencecenter.preferencecenterworker.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class WarmupRepositoryImpl_Factory implements Factory<WarmupRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<WarmupService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WarmupRepositoryImpl warmupRepositoryImplFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return warmupRepositoryImplFlutterError;
    }

    private WarmupRepositoryImpl_Factory(Provider<WarmupService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private WarmupRepositoryImpl FlutterError() {
        int i = 2 % 2;
        WarmupRepositoryImpl warmupRepositoryImpl = new WarmupRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return warmupRepositoryImpl;
    }

    public static WarmupRepositoryImpl_Factory FlutterError(Provider<WarmupService> provider) {
        int i = 2 % 2;
        WarmupRepositoryImpl_Factory warmupRepositoryImpl_Factory = new WarmupRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return warmupRepositoryImpl_Factory;
    }
}
