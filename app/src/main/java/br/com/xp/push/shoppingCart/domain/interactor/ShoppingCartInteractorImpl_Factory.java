package br.com.xp.push.shoppingCart.domain.interactor;

import br.com.xp.push.shoppingCart.domain.repository.ShoppingCartRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ShoppingCartInteractorImpl_Factory implements Factory<ShoppingCartInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ShoppingCartRepository> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ShoppingCartInteractorImpl_Factory(Provider<ShoppingCartRepository> provider) {
        this.ColorUtils = provider;
    }

    private ShoppingCartInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        ShoppingCartInteractorImpl shoppingCartInteractorImpl = new ShoppingCartInteractorImpl(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return shoppingCartInteractorImpl;
    }

    public static ShoppingCartInteractorImpl_Factory ColorUtilsCompanion(Provider<ShoppingCartRepository> provider) {
        int i = 2 % 2;
        ShoppingCartInteractorImpl_Factory shoppingCartInteractorImpl_Factory = new ShoppingCartInteractorImpl_Factory(provider);
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
        return shoppingCartInteractorImpl_Factory;
    }
}
