package br.com.xpinc.mobile.commons.rasp.di;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.rasp.di.RaspDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class RaspDependenciesModule_Companion_ProvideRaspCacheFactory implements Factory<ICache> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final RaspDependenciesModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ICache iCacheIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            iCacheIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 91 / 0;
        } else {
            iCacheIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iCacheIsEnabledMessageCompanion;
    }

    private ICache IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ICache iCacheColorUtils = ColorUtils(this.IsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iCacheColorUtils;
    }

    private static ICache ColorUtils(RaspDependenciesModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (ICache) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
