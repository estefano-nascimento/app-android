package br.com.xpinc.mobile.commons.cache.deeplink.di;

import android.content.Context;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsDeeplinkCacheModule_ProvideIDeeplinkCacheFactory implements Factory<IDeeplinkCache> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Context> ColorUtils;
    private final CommonsDeeplinkCacheModule FlutterError;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkCache iDeeplinkCacheColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iDeeplinkCacheColorUtils;
    }

    private CommonsDeeplinkCacheModule_ProvideIDeeplinkCacheFactory(CommonsDeeplinkCacheModule commonsDeeplinkCacheModule, Provider<ICache> provider, Provider<Context> provider2) {
        this.FlutterError = commonsDeeplinkCacheModule;
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
    }

    private IDeeplinkCache ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkCache iDeeplinkCacheFlutterError = FlutterError(this.FlutterError, this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iDeeplinkCacheFlutterError;
    }

    public static CommonsDeeplinkCacheModule_ProvideIDeeplinkCacheFactory ColorUtils(CommonsDeeplinkCacheModule commonsDeeplinkCacheModule, Provider<ICache> provider, Provider<Context> provider2) {
        int i = 2 % 2;
        CommonsDeeplinkCacheModule_ProvideIDeeplinkCacheFactory commonsDeeplinkCacheModule_ProvideIDeeplinkCacheFactory = new CommonsDeeplinkCacheModule_ProvideIDeeplinkCacheFactory(commonsDeeplinkCacheModule, provider, provider2);
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return commonsDeeplinkCacheModule_ProvideIDeeplinkCacheFactory;
    }

    private static IDeeplinkCache FlutterError(CommonsDeeplinkCacheModule commonsDeeplinkCacheModule, ICache iCache, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkCache iDeeplinkCache = (IDeeplinkCache) Preconditions.IsEnabledMessage(commonsDeeplinkCacheModule.FlutterError(iCache, context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iDeeplinkCache;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
