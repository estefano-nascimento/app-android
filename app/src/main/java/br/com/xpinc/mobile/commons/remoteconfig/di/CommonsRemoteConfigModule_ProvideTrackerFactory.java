package br.com.xpinc.mobile.commons.remoteconfig.di;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigTracker;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsRemoteConfigModule_ProvideTrackerFactory implements Factory<RemoteConfigTracker> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CommonsRemoteConfigModule ColorUtils;
    private final Provider<SharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        RemoteConfigTracker remoteConfigTrackerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return remoteConfigTrackerIsEnabledMessageCompanion;
        }
        throw null;
    }

    private CommonsRemoteConfigModule_ProvideTrackerFactory(CommonsRemoteConfigModule commonsRemoteConfigModule, Provider<SharedPreferences> provider) {
        this.ColorUtils = commonsRemoteConfigModule;
        this.IsEnabledMessage = provider;
    }

    private RemoteConfigTracker IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        }
        int i3 = 5 / 0;
        return ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
    }

    public static CommonsRemoteConfigModule_ProvideTrackerFactory IsEnabledMessageCompanion(CommonsRemoteConfigModule commonsRemoteConfigModule, Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        CommonsRemoteConfigModule_ProvideTrackerFactory commonsRemoteConfigModule_ProvideTrackerFactory = new CommonsRemoteConfigModule_ProvideTrackerFactory(commonsRemoteConfigModule, provider);
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return commonsRemoteConfigModule_ProvideTrackerFactory;
    }

    public static RemoteConfigTracker ColorUtilsCompanion(CommonsRemoteConfigModule commonsRemoteConfigModule, SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfigTracker remoteConfigTracker = (RemoteConfigTracker) Preconditions.IsEnabledMessage(commonsRemoteConfigModule.ColorUtilsCompanion(sharedPreferences), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return remoteConfigTracker;
    }
}
