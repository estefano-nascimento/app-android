package br.com.xp.push.shoppingCart.di;

import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.push.shoppingCart.di.ShoppingCartModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class ShoppingCartModule_Companion_ProvideNotificationCenterFactory implements Factory<NotificationCenter> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ShoppingCartModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        NotificationCenter notificationCenterColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            notificationCenterColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 55 / 0;
        } else {
            notificationCenterColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = FlutterError + 59;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return notificationCenterColorUtilsCompanion;
        }
        throw null;
    }

    private NotificationCenter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(this.IsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        NotificationCenter notificationCenterIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage);
        int i3 = FlutterError + 95;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 90 / 0;
        }
        return notificationCenterIsEnabledMessageCompanion;
    }

    private static NotificationCenter IsEnabledMessageCompanion(ShoppingCartModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        NotificationCenter notificationCenter = (NotificationCenter) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return notificationCenter;
        }
        throw null;
    }
}
