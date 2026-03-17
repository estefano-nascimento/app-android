package br.com.xpinc.mobile.commons.remoteconfig.di;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigTracker;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsRemoteConfigModule_ProvideRemoteConfigFactory implements Factory<RemoteConfig> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FirebaseRemoteConfig> ColorUtils;
    private final CommonsRemoteConfigModule FlutterError;
    private final Provider<RemoteConfigTracker> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private CommonsRemoteConfigModule_ProvideRemoteConfigFactory(CommonsRemoteConfigModule commonsRemoteConfigModule, Provider<FirebaseRemoteConfig> provider, Provider<RemoteConfigTracker> provider2) {
        this.FlutterError = commonsRemoteConfigModule;
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private RemoteConfig ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.FlutterError, this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        }
        IsEnabledMessageCompanion(this.FlutterError, this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CommonsRemoteConfigModule_ProvideRemoteConfigFactory IsEnabledMessage(CommonsRemoteConfigModule commonsRemoteConfigModule, Provider<FirebaseRemoteConfig> provider, Provider<RemoteConfigTracker> provider2) {
        int i = 2 % 2;
        CommonsRemoteConfigModule_ProvideRemoteConfigFactory commonsRemoteConfigModule_ProvideRemoteConfigFactory = new CommonsRemoteConfigModule_ProvideRemoteConfigFactory(commonsRemoteConfigModule, provider, provider2);
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return commonsRemoteConfigModule_ProvideRemoteConfigFactory;
    }

    public static RemoteConfig IsEnabledMessageCompanion(CommonsRemoteConfigModule commonsRemoteConfigModule, FirebaseRemoteConfig firebaseRemoteConfig, RemoteConfigTracker remoteConfigTracker) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfig remoteConfig = (RemoteConfig) Preconditions.IsEnabledMessage(commonsRemoteConfigModule.IsEnabledMessageCompanion(firebaseRemoteConfig, remoteConfigTracker), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return remoteConfig;
        }
        throw null;
    }
}
