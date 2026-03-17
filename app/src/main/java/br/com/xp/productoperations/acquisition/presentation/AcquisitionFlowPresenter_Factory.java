package br.com.xp.productoperations.acquisition.presentation;

import br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xpinc.mobile.commons.analytics.AnalyticsCache;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import java.text.SimpleDateFormat;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowPresenter_Factory implements Factory<AcquisitionFlowPresenter> {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final Provider<ApprovalsAnswerObserver> ColorUtils;
    private final Provider<SimpleDateFormat> ColorUtilsCompanion;
    private final Provider<AcquisitionFlowContract.IInteractor> FlutterError;
    private final Provider<AnalyticsCache> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;
    private final Provider<Scheduler> Messages_gKt;
    private final Provider<RemoteConfig> ToggleMessage;
    private final Provider<IReporter> ToggleMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApi;
    private final Provider<AcquisitionFlowContract.IView> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowPresenter acquisitionFlowPresenterColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return acquisitionFlowPresenterColorUtils;
    }

    private AcquisitionFlowPresenter ColorUtils() {
        int i = 2 % 2;
        AcquisitionFlowPresenter acquisitionFlowPresenter = new AcquisitionFlowPresenter(this.WakelockPlusApiCompanion.get(), this.FlutterError.get(), this.ToggleMessageCompanion.get(), this.WakelockPlusApi.get(), this.Messages_gKt.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ToggleMessage.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 54 / 0;
        }
        return acquisitionFlowPresenter;
    }
}
