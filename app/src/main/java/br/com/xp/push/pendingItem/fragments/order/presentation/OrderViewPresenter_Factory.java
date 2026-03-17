package br.com.xp.push.pendingItem.fragments.order.presentation;

import android.content.res.Resources;
import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class OrderViewPresenter_Factory implements Factory<OrderViewPresenter> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<OrderViewContract.IInteractor> FlutterError;
    private final Provider<Resources> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;
    private final Provider<OrderViewContract.IView> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        OrderViewPresenter orderViewPresenterIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApi + 79;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return orderViewPresenterIsEnabledMessage;
    }

    private OrderViewPresenter IsEnabledMessage() {
        int i = 2 % 2;
        OrderViewPresenter orderViewPresenter = new OrderViewPresenter(this.ToggleMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessage + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return orderViewPresenter;
    }
}
