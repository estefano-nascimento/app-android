package br.com.xp.push.shoppingCart.domain.repository;

import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.push.shoppingCart.data.service.ShoppingCartService;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ShoppingCartRepositoryImpl_Factory implements Factory<ShoppingCartRepositoryImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ShoppingCartService> ColorUtils;
    private final Provider<NotificationCenter> ColorUtilsCompanion;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ShoppingCartRepositoryImpl shoppingCartRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shoppingCartRepositoryImplIsEnabledMessageCompanion;
    }

    private ShoppingCartRepositoryImpl_Factory(Provider<NotificationCenter> provider, Provider<ShoppingCartService> provider2, Provider<RemoteConfig> provider3) {
        this.ColorUtilsCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
    }

    private ShoppingCartRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ShoppingCartRepositoryImpl shoppingCartRepositoryImpl = new ShoppingCartRepositoryImpl(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 3 / 0;
        }
        return shoppingCartRepositoryImpl;
    }

    public static ShoppingCartRepositoryImpl_Factory ColorUtilsCompanion(Provider<NotificationCenter> provider, Provider<ShoppingCartService> provider2, Provider<RemoteConfig> provider3) {
        int i = 2 % 2;
        ShoppingCartRepositoryImpl_Factory shoppingCartRepositoryImpl_Factory = new ShoppingCartRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return shoppingCartRepositoryImpl_Factory;
    }
}
