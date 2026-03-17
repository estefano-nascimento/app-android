package br.com.xp.push.shoppingCart.di;

import br.com.xp.push.shoppingCart.di.ShoppingCartModule;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity;
import br.com.xp.push.summary.domain.model.PendingItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ShoppingCartModule_Companion_ProvidePendingItemFactory implements Factory<PendingItem> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ShoppingCartActivity> ColorUtils;
    private final ShoppingCartModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PendingItem pendingItemFlutterError = FlutterError();
        int i4 = FlutterError + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return pendingItemFlutterError;
    }

    private PendingItem FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PendingItem ColorUtilsCompanion(ShoppingCartModule.Companion companion, ShoppingCartActivity shoppingCartActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PendingItem pendingItem = (PendingItem) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(shoppingCartActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return pendingItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
