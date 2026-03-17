package br.com.xp.push.shoppingCart.di;

import br.com.xp.push.shoppingCart.data.service.ShoppingCartService;
import br.com.xp.push.shoppingCart.di.ShoppingCartModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class ShoppingCartModule_Companion_ProvideServiceFactory implements Factory<ShoppingCartService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final ShoppingCartModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ShoppingCartService shoppingCartServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return shoppingCartServiceIsEnabledMessage;
    }

    private ShoppingCartService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShoppingCartService shoppingCartServiceColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shoppingCartServiceColorUtilsCompanion;
    }

    private static ShoppingCartService ColorUtilsCompanion(ShoppingCartModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ShoppingCartService shoppingCartService = (ShoppingCartService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return shoppingCartService;
        }
        throw null;
    }
}
