package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xpinc.mobile.commons.analytics.AnalyticsCache;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import java.text.SimpleDateFormat;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowPresenter_Factory implements Factory<RedemptionFlowPresenter> {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private final Provider<AnalyticsCache> ColorUtils;
    private final Provider<RedemptionFlowContract.IInteractor> ColorUtilsCompanion;
    private final Provider<SimpleDateFormat> FlutterError;
    private final Provider<SimpleDateFormat> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<IReporter> ToggleMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApi;
    private final Provider<RedemptionFlowContract.IView> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowPresenter redemptionFlowPresenterColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessage + 23;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return redemptionFlowPresenterColorUtilsCompanion;
        }
        throw null;
    }

    private RedemptionFlowPresenter_Factory(Provider<RedemptionFlowContract.IView> provider, Provider<RedemptionFlowContract.IInteractor> provider2, Provider<IReporter> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5, Provider<SimpleDateFormat> provider6, Provider<SimpleDateFormat> provider7, Provider<AnalyticsCache> provider8) {
        this.WakelockPlusApiCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.ToggleMessageCompanion = provider3;
        this.WakelockPlusApi = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.IsEnabledMessage = provider6;
        this.FlutterError = provider7;
        this.ColorUtils = provider8;
    }

    private RedemptionFlowPresenter ColorUtilsCompanion() {
        int i = 2 % 2;
        RedemptionFlowPresenter redemptionFlowPresenter = new RedemptionFlowPresenter(this.WakelockPlusApiCompanion.get(), this.ColorUtilsCompanion.get(), this.ToggleMessageCompanion.get(), this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = ToggleMessage + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return redemptionFlowPresenter;
    }

    public static RedemptionFlowPresenter_Factory ColorUtilsCompanion(Provider<RedemptionFlowContract.IView> provider, Provider<RedemptionFlowContract.IInteractor> provider2, Provider<IReporter> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5, Provider<SimpleDateFormat> provider6, Provider<SimpleDateFormat> provider7, Provider<AnalyticsCache> provider8) {
        int i = 2 % 2;
        RedemptionFlowPresenter_Factory redemptionFlowPresenter_Factory = new RedemptionFlowPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = Messages_gKt + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return redemptionFlowPresenter_Factory;
    }
}
