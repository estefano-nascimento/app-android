package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import android.content.res.Resources;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RolloutOrderViewPresenter_Factory implements Factory<RolloutOrderViewPresenter> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<RolloutOrderViewContract.IInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Resources> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;
    private final Provider<RolloutOrderViewContract.IView> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewPresenter rolloutOrderViewPresenterIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApi + 31;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return rolloutOrderViewPresenterIsEnabledMessage;
    }

    private RolloutOrderViewPresenter IsEnabledMessage() {
        int i = 2 % 2;
        RolloutOrderViewPresenter rolloutOrderViewPresenter = new RolloutOrderViewPresenter(this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return rolloutOrderViewPresenter;
        }
        throw null;
    }
}
