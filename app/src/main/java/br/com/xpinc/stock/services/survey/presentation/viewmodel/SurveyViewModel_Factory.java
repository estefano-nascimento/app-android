package br.com.xpinc.stock.services.survey.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.survey.domain.SurveyAnalytics;
import br.com.xpinc.stock.services.survey.domain.SurveyInteractor;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyViewModel_Factory implements Factory<SurveyViewModel> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<SurveyAnalytics> ColorUtilsCompanion;
    private final Provider<RemoteConfigRepository> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<SurveyInteractor> IsEnabledMessageCompanion;
    private final Provider<Integer> Messages_gKt;
    private final Provider<CrashReporter> ToggleMessageCompanion;
    private final Provider<Survey> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SurveyViewModel surveyViewModelColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return surveyViewModelColorUtils;
    }

    private SurveyViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<Integer> provider3, Provider<Survey> provider4, Provider<SurveyInteractor> provider5, Provider<CrashReporter> provider6, Provider<RemoteConfigRepository> provider7, Provider<SurveyAnalytics> provider8) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.Messages_gKt = provider3;
        this.WakelockPlusApi = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.ToggleMessageCompanion = provider6;
        this.FlutterError = provider7;
        this.ColorUtilsCompanion = provider8;
    }

    private SurveyViewModel ColorUtils() {
        int i = 2 % 2;
        SurveyViewModel surveyViewModel = new SurveyViewModel(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.Messages_gKt.get().intValue(), this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessageCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessage + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return surveyViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SurveyViewModel_Factory ColorUtilsCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<Integer> provider3, Provider<Survey> provider4, Provider<SurveyInteractor> provider5, Provider<CrashReporter> provider6, Provider<RemoteConfigRepository> provider7, Provider<SurveyAnalytics> provider8) {
        int i = 2 % 2;
        SurveyViewModel_Factory surveyViewModel_Factory = new SurveyViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return surveyViewModel_Factory;
    }
}
