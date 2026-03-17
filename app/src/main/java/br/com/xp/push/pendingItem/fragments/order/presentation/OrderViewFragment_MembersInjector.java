package br.com.xp.push.pendingItem.fragments.order.presentation;

import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class OrderViewFragment_MembersInjector implements MembersInjector<OrderViewFragment> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<OrderViewContract.IPresenter> FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((OrderViewFragment) obj);
        int i4 = ColorUtils + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private void ColorUtils(OrderViewFragment orderViewFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(orderViewFragment, this.IsEnabledMessageCompanion.get());
        IsEnabledMessage(orderViewFragment, this.FlutterError.get());
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(OrderViewFragment orderViewFragment, OrderViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        orderViewFragment.presenter = iPresenter;
        int i4 = IsEnabledMessage + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
