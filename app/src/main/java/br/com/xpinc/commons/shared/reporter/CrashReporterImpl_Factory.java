package br.com.xpinc.commons.shared.reporter;

import br.com.xpinc.commons.shared.util.NetInfo;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CrashReporterImpl_Factory implements Factory<CrashReporterImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<RemoteConfigRepository> FlutterError;
    private final Provider<NetInfo> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private CrashReporterImpl_Factory(Provider<IReporter> provider, Provider<RemoteConfigRepository> provider2, Provider<NetInfo> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
    }

    private CrashReporterImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        CrashReporterImpl crashReporterImpl = new CrashReporterImpl(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return crashReporterImpl;
        }
        throw null;
    }

    public static CrashReporterImpl_Factory FlutterError(Provider<IReporter> provider, Provider<RemoteConfigRepository> provider2, Provider<NetInfo> provider3) {
        int i = 2 % 2;
        CrashReporterImpl_Factory crashReporterImpl_Factory = new CrashReporterImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return crashReporterImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
