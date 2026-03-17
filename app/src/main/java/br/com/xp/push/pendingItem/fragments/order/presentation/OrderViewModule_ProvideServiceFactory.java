package br.com.xp.push.pendingItem.fragments.order.presentation;

import br.com.xp.push.pendingItem.fragments.order.data.service.OrderViewService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class OrderViewModule_ProvideServiceFactory implements Factory<OrderViewService> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        OrderViewService orderViewServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return orderViewServiceIsEnabledMessageCompanion;
    }

    private OrderViewService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static OrderViewService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        OrderViewService orderViewService = (OrderViewService) Preconditions.IsEnabledMessage(OrderViewModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return orderViewService;
        }
        throw null;
    }
}
