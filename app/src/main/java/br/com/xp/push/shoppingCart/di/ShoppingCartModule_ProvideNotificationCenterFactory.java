package br.com.xp.push.shoppingCart.di;

import br.com.xp.notificationcenter.NotificationCenter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class ShoppingCartModule_ProvideNotificationCenterFactory implements Factory<NotificationCenter> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final ShoppingCartModule_ProvideNotificationCenterFactory IsEnabledMessageCompanion = new ShoppingCartModule_ProvideNotificationCenterFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        NotificationCenter notificationCenterColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtils + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return notificationCenterColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 117;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static NotificationCenter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        NotificationCenter notificationCenterColorUtils = ColorUtils();
        int i4 = ColorUtils + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return notificationCenterColorUtils;
    }

    private static NotificationCenter ColorUtils() {
        NotificationCenter notificationCenter;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            notificationCenter = (NotificationCenter) Preconditions.IsEnabledMessage(ShoppingCartModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
            int i3 = 23 / 0;
        } else {
            notificationCenter = (NotificationCenter) Preconditions.IsEnabledMessage(ShoppingCartModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i4 = ColorUtils + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return notificationCenter;
    }

    public static ShoppingCartModule_ProvideNotificationCenterFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        ShoppingCartModule_ProvideNotificationCenterFactory shoppingCartModule_ProvideNotificationCenterFactory = IsEnabledMessageCompanion;
        int i4 = i2 + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return shoppingCartModule_ProvideNotificationCenterFactory;
        }
        obj.hashCode();
        throw null;
    }
}
