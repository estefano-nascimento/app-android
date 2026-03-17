package br.com.xpinc.mobile.commons.flutter.initialization;

import android.app.Application;
import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class FlutterLifecycleObserver_Factory implements Factory<FlutterLifecycleObserver> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Application> applicationProvider;
    private final Provider<FlutterChannelConfigurationManager> channelConfigurationManagerProvider;
    private final Provider<IReporter> reporterProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            get();
            throw null;
        }
        FlutterLifecycleObserver flutterLifecycleObserver = get();
        int i3 = IsEnabledMessage + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return flutterLifecycleObserver;
    }

    public FlutterLifecycleObserver_Factory(Provider<Application> provider, Provider<FlutterChannelConfigurationManager> provider2, Provider<IReporter> provider3) {
        this.applicationProvider = provider;
        this.channelConfigurationManagerProvider = provider2;
        this.reporterProvider = provider3;
    }

    @Override // javax.inject.Provider
    public final FlutterLifecycleObserver get() {
        int i = 2 % 2;
        FlutterLifecycleObserver flutterLifecycleObserver = new FlutterLifecycleObserver(this.applicationProvider.get(), this.channelConfigurationManagerProvider.get(), this.reporterProvider.get());
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return flutterLifecycleObserver;
    }

    public static FlutterLifecycleObserver_Factory create(Provider<Application> provider, Provider<FlutterChannelConfigurationManager> provider2, Provider<IReporter> provider3) {
        int i = 2 % 2;
        FlutterLifecycleObserver_Factory flutterLifecycleObserver_Factory = new FlutterLifecycleObserver_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return flutterLifecycleObserver_Factory;
    }

    public static FlutterLifecycleObserver newInstance(Application application, FlutterChannelConfigurationManager flutterChannelConfigurationManager, IReporter iReporter) {
        int i = 2 % 2;
        FlutterLifecycleObserver flutterLifecycleObserver = new FlutterLifecycleObserver(application, flutterChannelConfigurationManager, iReporter);
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 54 / 0;
        }
        return flutterLifecycleObserver;
    }
}
