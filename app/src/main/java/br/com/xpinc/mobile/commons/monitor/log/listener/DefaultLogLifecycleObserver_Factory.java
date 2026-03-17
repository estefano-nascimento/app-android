package br.com.xpinc.mobile.commons.monitor.log.listener;

import android.app.Application;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLogLifecycleObserver_Factory implements Factory<DefaultLogLifecycleObserver> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Application> ColorUtils;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DefaultLogLifecycleObserver defaultLogLifecycleObserverColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return defaultLogLifecycleObserverColorUtils;
    }

    private DefaultLogLifecycleObserver_Factory(Provider<Application> provider, Provider<FirebaseRemoteConfig> provider2, Provider<String> provider3, Provider<String> provider4) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.IsEnabledMessage = provider4;
    }

    private DefaultLogLifecycleObserver ColorUtils() {
        int i = 2 % 2;
        DefaultLogLifecycleObserver defaultLogLifecycleObserver = new DefaultLogLifecycleObserver(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return defaultLogLifecycleObserver;
        }
        throw null;
    }

    public static DefaultLogLifecycleObserver_Factory ColorUtilsCompanion(Provider<Application> provider, Provider<FirebaseRemoteConfig> provider2, Provider<String> provider3, Provider<String> provider4) {
        int i = 2 % 2;
        DefaultLogLifecycleObserver_Factory defaultLogLifecycleObserver_Factory = new DefaultLogLifecycleObserver_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return defaultLogLifecycleObserver_Factory;
    }
}
