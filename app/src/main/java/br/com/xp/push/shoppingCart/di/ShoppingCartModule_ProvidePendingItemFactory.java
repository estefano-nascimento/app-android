package br.com.xp.push.shoppingCart.di;

import br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity;
import br.com.xp.push.summary.domain.model.PendingItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ShoppingCartModule_ProvidePendingItemFactory implements Factory<PendingItem> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<ShoppingCartActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ShoppingCartModule_ProvidePendingItemFactory(Provider<ShoppingCartActivity> provider) {
        this.ColorUtils = provider;
    }

    private PendingItem IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PendingItem pendingItemColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pendingItemColorUtilsCompanion;
    }

    public static ShoppingCartModule_ProvidePendingItemFactory ColorUtilsCompanion(Provider<ShoppingCartActivity> provider) {
        int i = 2 % 2;
        ShoppingCartModule_ProvidePendingItemFactory shoppingCartModule_ProvidePendingItemFactory = new ShoppingCartModule_ProvidePendingItemFactory(provider);
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return shoppingCartModule_ProvidePendingItemFactory;
        }
        throw null;
    }

    private static PendingItem ColorUtilsCompanion(ShoppingCartActivity shoppingCartActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PendingItem pendingItem = (PendingItem) Preconditions.IsEnabledMessage(ShoppingCartModule.ColorUtilsCompanion(shoppingCartActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pendingItem;
    }
}
