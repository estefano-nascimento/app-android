package br.com.xp.push.pendingItem.presentation.view;

import br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver;
import br.com.xp.push.pendingItem.domain.PendingItemsViewContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PendingItemsViewPresenter_Factory implements Factory<PendingItemsViewPresenter> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Provider<IReporter> ColorUtils;
    private final Provider<RemoteConfig> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<ApprovalsAnswerObserver> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<PendingItemsViewContract.IView> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        PendingItemsViewPresenter pendingItemsViewPresenterColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return pendingItemsViewPresenterColorUtilsCompanion;
    }

    private PendingItemsViewPresenter ColorUtilsCompanion() {
        int i = 2 % 2;
        PendingItemsViewPresenter pendingItemsViewPresenter = new PendingItemsViewPresenter(this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApi + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pendingItemsViewPresenter;
        }
        throw null;
    }
}
