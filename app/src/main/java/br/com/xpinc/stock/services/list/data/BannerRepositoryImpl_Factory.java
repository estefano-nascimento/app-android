package br.com.xpinc.stock.services.list.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class BannerRepositoryImpl_Factory implements Factory<BannerRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<CustomerCache> customerCacheProvider;
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        BannerRepositoryImpl bannerRepositoryImpl;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            bannerRepositoryImpl = get();
            int i3 = 39 / 0;
        } else {
            bannerRepositoryImpl = get();
        }
        int i4 = IsEnabledMessage + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bannerRepositoryImpl;
    }

    public BannerRepositoryImpl_Factory(Provider<SharedPreferences> provider, Provider<CustomerCache> provider2) {
        this.sharedPreferencesProvider = provider;
        this.customerCacheProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final BannerRepositoryImpl get() {
        int i = 2 % 2;
        BannerRepositoryImpl bannerRepositoryImpl = new BannerRepositoryImpl(this.sharedPreferencesProvider.get(), this.customerCacheProvider.get());
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bannerRepositoryImpl;
    }

    public static BannerRepositoryImpl_Factory create(Provider<SharedPreferences> provider, Provider<CustomerCache> provider2) {
        int i = 2 % 2;
        BannerRepositoryImpl_Factory bannerRepositoryImpl_Factory = new BannerRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bannerRepositoryImpl_Factory;
    }

    public static BannerRepositoryImpl newInstance(SharedPreferences sharedPreferences, CustomerCache customerCache) {
        int i = 2 % 2;
        BannerRepositoryImpl bannerRepositoryImpl = new BannerRepositoryImpl(sharedPreferences, customerCache);
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 5 / 0;
        }
        return bannerRepositoryImpl;
    }
}
