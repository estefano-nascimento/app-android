package br.com.xpinc.mobile.commons.flutter.deeplink;

import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FlutterDeeplinkHandlerImpl_Factory implements Factory<FlutterDeeplinkHandlerImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<CustomerCache> customerCacheProvider;
    private final Provider<IDeeplinkCache> deeplinkCacheProvider;
    private final Provider<Set<FlutterDeeplink>> flutterDeeplinksProvider;
    private final Provider<SecureStorage> secureStorageProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return get();
        }
        get();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FlutterDeeplinkHandlerImpl_Factory(Provider<IDeeplinkCache> provider, Provider<CustomerCache> provider2, Provider<Set<FlutterDeeplink>> provider3, Provider<SecureStorage> provider4) {
        this.deeplinkCacheProvider = provider;
        this.customerCacheProvider = provider2;
        this.flutterDeeplinksProvider = provider3;
        this.secureStorageProvider = provider4;
    }

    @Override // javax.inject.Provider
    public final FlutterDeeplinkHandlerImpl get() {
        int i = 2 % 2;
        FlutterDeeplinkHandlerImpl flutterDeeplinkHandlerImpl = new FlutterDeeplinkHandlerImpl(this.deeplinkCacheProvider.get(), this.customerCacheProvider.get(), this.flutterDeeplinksProvider.get(), this.secureStorageProvider.get());
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return flutterDeeplinkHandlerImpl;
    }

    public static FlutterDeeplinkHandlerImpl_Factory create(Provider<IDeeplinkCache> provider, Provider<CustomerCache> provider2, Provider<Set<FlutterDeeplink>> provider3, Provider<SecureStorage> provider4) {
        int i = 2 % 2;
        FlutterDeeplinkHandlerImpl_Factory flutterDeeplinkHandlerImpl_Factory = new FlutterDeeplinkHandlerImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return flutterDeeplinkHandlerImpl_Factory;
    }

    public static FlutterDeeplinkHandlerImpl newInstance(IDeeplinkCache iDeeplinkCache, CustomerCache customerCache, Set<FlutterDeeplink> set, SecureStorage secureStorage) {
        int i = 2 % 2;
        FlutterDeeplinkHandlerImpl flutterDeeplinkHandlerImpl = new FlutterDeeplinkHandlerImpl(iDeeplinkCache, customerCache, set, secureStorage);
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return flutterDeeplinkHandlerImpl;
    }
}
