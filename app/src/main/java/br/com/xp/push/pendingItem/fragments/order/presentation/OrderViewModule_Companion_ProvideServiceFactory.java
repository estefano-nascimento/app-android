package br.com.xp.push.pendingItem.fragments.order.presentation;

import br.com.xp.push.pendingItem.fragments.order.data.service.OrderViewService;
import br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class OrderViewModule_Companion_ProvideServiceFactory implements Factory<OrderViewService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final OrderViewModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private OrderViewService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion.get());
        }
        ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static OrderViewService ColorUtils(OrderViewModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OrderViewService orderViewService = (OrderViewService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return orderViewService;
    }
}
