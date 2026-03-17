package br.com.xpinc.mobile.commons.remoteconfig.di;

import androidx.view.LifecycleObserver;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsRemoteConfigModule_ProvidesRemoteConfigLifecycleObserverFactory implements Factory<LifecycleObserver> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CommonsRemoteConfigModule ColorUtils;
    private final Provider<RemoteConfigLifecycleObserver> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LifecycleObserver lifecycleObserverFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return lifecycleObserverFlutterError;
    }

    private CommonsRemoteConfigModule_ProvidesRemoteConfigLifecycleObserverFactory(CommonsRemoteConfigModule commonsRemoteConfigModule, Provider<RemoteConfigLifecycleObserver> provider) {
        this.ColorUtils = commonsRemoteConfigModule;
        this.FlutterError = provider;
    }

    private LifecycleObserver FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LifecycleObserver lifecycleObserverIsEnabledMessage = IsEnabledMessage(this.ColorUtils, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return lifecycleObserverIsEnabledMessage;
    }

    public static CommonsRemoteConfigModule_ProvidesRemoteConfigLifecycleObserverFactory ColorUtilsCompanion(CommonsRemoteConfigModule commonsRemoteConfigModule, Provider<RemoteConfigLifecycleObserver> provider) {
        int i = 2 % 2;
        CommonsRemoteConfigModule_ProvidesRemoteConfigLifecycleObserverFactory commonsRemoteConfigModule_ProvidesRemoteConfigLifecycleObserverFactory = new CommonsRemoteConfigModule_ProvidesRemoteConfigLifecycleObserverFactory(commonsRemoteConfigModule, provider);
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsRemoteConfigModule_ProvidesRemoteConfigLifecycleObserverFactory;
        }
        throw null;
    }

    private static LifecycleObserver IsEnabledMessage(CommonsRemoteConfigModule commonsRemoteConfigModule, RemoteConfigLifecycleObserver remoteConfigLifecycleObserver) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LifecycleObserver lifecycleObserver = (LifecycleObserver) Preconditions.IsEnabledMessage(commonsRemoteConfigModule.ColorUtilsCompanion(remoteConfigLifecycleObserver), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return lifecycleObserver;
    }
}
