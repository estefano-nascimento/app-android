package br.com.xpinc.stock.home.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class HomeRepositoryImpl_Factory implements Factory<HomeRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<SharedPreferences> ColorUtils;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<RemoteConfigRepository> IsEnabledMessage;
    private final Provider<HomeService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        HomeRepositoryImpl homeRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessage + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return homeRepositoryImplColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private HomeRepositoryImpl_Factory(Provider<HomeService> provider, Provider<SharedPreferences> provider2, Provider<CustomerCache> provider3, Provider<RemoteConfigRepository> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
    }

    private HomeRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        HomeRepositoryImpl homeRepositoryImpl = new HomeRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return homeRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static HomeRepositoryImpl_Factory FlutterError(Provider<HomeService> provider, Provider<SharedPreferences> provider2, Provider<CustomerCache> provider3, Provider<RemoteConfigRepository> provider4) {
        int i = 2 % 2;
        HomeRepositoryImpl_Factory homeRepositoryImpl_Factory = new HomeRepositoryImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return homeRepositoryImpl_Factory;
    }
}
