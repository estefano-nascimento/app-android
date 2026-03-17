package br.com.xp.push.shoppingCart.di;

import br.com.xp.push.shoppingCart.data.service.ShoppingCartService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class ShoppingCartModule_ProvideServiceFactory implements Factory<ShoppingCartService> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private ShoppingCartModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtils = provider;
    }

    private ShoppingCartService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ShoppingCartService shoppingCartServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return shoppingCartServiceIsEnabledMessage;
    }

    public static ShoppingCartModule_ProvideServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        ShoppingCartModule_ProvideServiceFactory shoppingCartModule_ProvideServiceFactory = new ShoppingCartModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return shoppingCartModule_ProvideServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ShoppingCartService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ShoppingCartService shoppingCartService = (ShoppingCartService) Preconditions.IsEnabledMessage(ShoppingCartModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shoppingCartService;
    }
}
