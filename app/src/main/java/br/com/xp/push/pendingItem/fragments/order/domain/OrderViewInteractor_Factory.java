package br.com.xp.push.pendingItem.fragments.order.domain;

import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class OrderViewInteractor_Factory implements Factory<OrderViewInteractor> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<String> FlutterError;
    private final Provider<OrderViewContract.IRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OrderViewInteractor orderViewInteractorColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return orderViewInteractorColorUtils;
    }

    private OrderViewInteractor ColorUtils() {
        int i = 2 % 2;
        OrderViewInteractor orderViewInteractor = new OrderViewInteractor(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return orderViewInteractor;
        }
        throw null;
    }
}
