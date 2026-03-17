package br.com.xp.push.pendingItem.fragments.order.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.order.data.service.OrderViewService;
import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class OrderViewModule_ProvideRepositoryFactory implements Factory<OrderViewContract.IRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Moshi> ColorUtilsCompanion;
    private final Provider<Context> FlutterError;
    private final Provider<OrderViewService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        OrderViewContract.IRepository iRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iRepositoryIsEnabledMessageCompanion;
    }

    private OrderViewContract.IRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OrderViewContract.IRepository iRepositoryColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepositoryColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static OrderViewContract.IRepository ColorUtils(OrderViewService orderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OrderViewContract.IRepository iRepository = (OrderViewContract.IRepository) Preconditions.IsEnabledMessage(OrderViewModule.ColorUtils(orderViewService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iRepository;
    }
}
