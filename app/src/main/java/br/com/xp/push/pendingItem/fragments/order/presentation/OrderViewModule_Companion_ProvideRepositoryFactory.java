package br.com.xp.push.pendingItem.fragments.order.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.order.data.service.OrderViewService;
import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class OrderViewModule_Companion_ProvideRepositoryFactory implements Factory<OrderViewContract.IRepository> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Moshi> ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final OrderViewModule.Companion FlutterError;
    private final Provider<OrderViewService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        OrderViewContract.IRepository iRepositoryIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            iRepositoryIsEnabledMessage = IsEnabledMessage();
            int i3 = 23 / 0;
        } else {
            iRepositoryIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessageCompanion + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iRepositoryIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private OrderViewContract.IRepository IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OrderViewContract.IRepository iRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessageCompanion;
    }

    private static OrderViewContract.IRepository IsEnabledMessageCompanion(OrderViewModule.Companion companion, OrderViewService orderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OrderViewContract.IRepository iRepository = (OrderViewContract.IRepository) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(orderViewService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return iRepository;
    }
}
