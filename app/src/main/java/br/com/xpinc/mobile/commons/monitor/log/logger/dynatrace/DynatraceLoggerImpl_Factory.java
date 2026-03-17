package br.com.xpinc.mobile.commons.monitor.log.logger.dynatrace;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DynatraceLoggerImpl_Factory implements Factory<DynatraceLoggerImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DynatraceLoggerImpl dynatraceLoggerImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return dynatraceLoggerImplIsEnabledMessage;
    }

    private DynatraceLoggerImpl_Factory(Provider<FirebaseRemoteConfig> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private DynatraceLoggerImpl IsEnabledMessage() {
        int i = 2 % 2;
        DynatraceLoggerImpl dynatraceLoggerImpl = new DynatraceLoggerImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return dynatraceLoggerImpl;
    }

    public static DynatraceLoggerImpl_Factory FlutterError(Provider<FirebaseRemoteConfig> provider) {
        int i = 2 % 2;
        DynatraceLoggerImpl_Factory dynatraceLoggerImpl_Factory = new DynatraceLoggerImpl_Factory(provider);
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return dynatraceLoggerImpl_Factory;
    }
}
