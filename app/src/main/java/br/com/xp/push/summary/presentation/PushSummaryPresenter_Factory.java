package br.com.xp.push.summary.presentation;

import br.com.xp.push.summary.domain.PushSummaryContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushSummaryPresenter_Factory implements Factory<PushSummaryPresenter> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<PushSummaryContract.IInteractor> ColorUtils;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<RemoteConfig> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<PushSummaryContract.IView> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryPresenter pushSummaryPresenterFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return pushSummaryPresenterFlutterError;
    }

    private PushSummaryPresenter FlutterError() {
        int i = 2 % 2;
        PushSummaryPresenter pushSummaryPresenter = new PushSummaryPresenter(this.WakelockPlusApi.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessageCompanion + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return pushSummaryPresenter;
        }
        throw null;
    }
}
