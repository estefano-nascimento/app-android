package br.com.xpinc.mobile.commons.cache.deeplink;

import android.content.Context;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DeeplinkCache_Factory implements Factory<DeeplinkCache> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ICache> ColorUtils;
    private final Provider<Context> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DeeplinkCache deeplinkCacheColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            deeplinkCacheColorUtils = ColorUtils();
            int i3 = 16 / 0;
        } else {
            deeplinkCacheColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return deeplinkCacheColorUtils;
    }

    private DeeplinkCache_Factory(Provider<ICache> provider, Provider<Context> provider2) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
    }

    private DeeplinkCache ColorUtils() {
        int i = 2 % 2;
        DeeplinkCache deeplinkCache = new DeeplinkCache(this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return deeplinkCache;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DeeplinkCache_Factory IsEnabledMessageCompanion(Provider<ICache> provider, Provider<Context> provider2) {
        int i = 2 % 2;
        DeeplinkCache_Factory deeplinkCache_Factory = new DeeplinkCache_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return deeplinkCache_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
