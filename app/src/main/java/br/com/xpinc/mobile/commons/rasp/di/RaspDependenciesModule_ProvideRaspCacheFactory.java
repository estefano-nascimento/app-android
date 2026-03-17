package br.com.xpinc.mobile.commons.rasp.di;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class RaspDependenciesModule_ProvideRaspCacheFactory implements Factory<ICache> {
    private static int ColorUtils = 0;
    private static final RaspDependenciesModule_ProvideRaspCacheFactory ColorUtilsCompanion = new RaspDependenciesModule_ProvideRaspCacheFactory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ICache iCacheFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iCacheFlutterError = FlutterError();
            int i3 = 13 / 0;
        } else {
            iCacheFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iCacheFlutterError;
        }
        throw null;
    }

    static {
        int i = FlutterError + 83;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static ICache FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ICache iCacheIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return iCacheIsEnabledMessageCompanion;
    }

    private static ICache IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ICache iCache = (ICache) Preconditions.IsEnabledMessage(RaspDependenciesModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iCache;
    }

    public static RaspDependenciesModule_ProvideRaspCacheFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        RaspDependenciesModule_ProvideRaspCacheFactory raspDependenciesModule_ProvideRaspCacheFactory = ColorUtilsCompanion;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return raspDependenciesModule_ProvideRaspCacheFactory;
    }
}
