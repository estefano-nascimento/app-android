package br.com.xp.push.pendingItem.fragments.order.data;

import br.com.xp.push.pendingItem.fragments.order.data.service.OrderViewService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class OrderViewRepository_Factory implements Factory<OrderViewRepository> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<OrderViewService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OrderViewRepository orderViewRepositoryColorUtils = ColorUtils();
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return orderViewRepositoryColorUtils;
    }

    private OrderViewRepository ColorUtils() {
        int i = 2 % 2;
        OrderViewRepository orderViewRepository = new OrderViewRepository(this.ColorUtils.get());
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return orderViewRepository;
        }
        throw null;
    }
}
