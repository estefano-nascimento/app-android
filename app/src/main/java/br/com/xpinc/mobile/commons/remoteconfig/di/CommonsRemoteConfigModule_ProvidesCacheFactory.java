package br.com.xpinc.mobile.commons.remoteconfig.di;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsRemoteConfigModule_ProvidesCacheFactory implements Factory<ICache> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final CommonsRemoteConfigModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ICache iCacheFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iCacheFlutterError = FlutterError();
            int i3 = 96 / 0;
        } else {
            iCacheFlutterError = FlutterError();
        }
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return iCacheFlutterError;
    }

    private CommonsRemoteConfigModule_ProvidesCacheFactory(CommonsRemoteConfigModule commonsRemoteConfigModule) {
        this.IsEnabledMessageCompanion = commonsRemoteConfigModule;
    }

    private ICache FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
        int i3 = 40 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessageCompanion);
    }

    public static CommonsRemoteConfigModule_ProvidesCacheFactory FlutterError(CommonsRemoteConfigModule commonsRemoteConfigModule) {
        int i = 2 % 2;
        CommonsRemoteConfigModule_ProvidesCacheFactory commonsRemoteConfigModule_ProvidesCacheFactory = new CommonsRemoteConfigModule_ProvidesCacheFactory(commonsRemoteConfigModule);
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return commonsRemoteConfigModule_ProvidesCacheFactory;
    }

    private static ICache ColorUtilsCompanion(CommonsRemoteConfigModule commonsRemoteConfigModule) {
        ICache iCache;
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(commonsRemoteConfigModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            iCache = (ICache) objIsEnabledMessage;
            int i4 = 61 / 0;
        } else {
            iCache = (ICache) objIsEnabledMessage;
        }
        int i5 = FlutterError + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return iCache;
    }
}
