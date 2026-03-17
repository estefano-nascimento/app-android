package br.com.xpinc.financecomponenents.feedback;

import br.com.xpinc.finance.financecomponents.resultlistener.ActivityResultListener;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FeedbackActivityViewModel_Factory implements Factory<FeedbackActivityViewModel> {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<SchedulerFacade> ColorUtils;
    private final Provider<FinanceAntifraudCommand> ColorUtilsCompanion;
    private final Provider<FeedbackUIModel> FlutterError;
    private final Provider<ActivityResultListener> IsEnabledMessage;
    private final Provider<IFeedbackActivityAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        FeedbackActivityViewModel feedbackActivityViewModelColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            feedbackActivityViewModelColorUtils = ColorUtils();
            int i3 = 56 / 0;
        } else {
            feedbackActivityViewModelColorUtils = ColorUtils();
        }
        int i4 = WakelockPlusApiCompanion + 3;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return feedbackActivityViewModelColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FeedbackActivityViewModel_Factory(Provider<IFeedbackActivityAnalytics> provider, Provider<SchedulerFacade> provider2, Provider<FinanceAntifraudCommand> provider3, Provider<FeedbackUIModel> provider4, Provider<ActivityResultListener> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.ColorUtilsCompanion = provider3;
        this.FlutterError = provider4;
        this.IsEnabledMessage = provider5;
    }

    private FeedbackActivityViewModel ColorUtils() {
        int i = 2 % 2;
        FeedbackActivityViewModel feedbackActivityViewModel = new FeedbackActivityViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return feedbackActivityViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FeedbackActivityViewModel_Factory IsEnabledMessage(Provider<IFeedbackActivityAnalytics> provider, Provider<SchedulerFacade> provider2, Provider<FinanceAntifraudCommand> provider3, Provider<FeedbackUIModel> provider4, Provider<ActivityResultListener> provider5) {
        int i = 2 % 2;
        FeedbackActivityViewModel_Factory feedbackActivityViewModel_Factory = new FeedbackActivityViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return feedbackActivityViewModel_Factory;
        }
        throw null;
    }
}
