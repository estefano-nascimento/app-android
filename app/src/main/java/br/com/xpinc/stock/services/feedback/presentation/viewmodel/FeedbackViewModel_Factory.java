package br.com.xpinc.stock.services.feedback.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.services.feedback.domain.FeedbackAnalytics;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class FeedbackViewModel_Factory implements Factory<FeedbackViewModel> {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private final Provider<String> ColorUtils;
    private final Provider<CrashReporter> ColorUtilsCompanion;
    private final Provider<FeedbackAnalytics> IsEnabledMessage;
    private final Provider<Feedback> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FeedbackViewModel feedbackViewModelFlutterError = FlutterError();
        int i4 = FlutterError + 55;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return feedbackViewModelFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FeedbackViewModel_Factory(Provider<CrashReporter> provider, Provider<Feedback> provider2, Provider<String> provider3, Provider<FeedbackAnalytics> provider4) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessage = provider4;
    }

    private FeedbackViewModel FlutterError() {
        int i = 2 % 2;
        FeedbackViewModel feedbackViewModel = new FeedbackViewModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return feedbackViewModel;
    }

    public static FeedbackViewModel_Factory IsEnabledMessage(Provider<CrashReporter> provider, Provider<Feedback> provider2, Provider<String> provider3, Provider<FeedbackAnalytics> provider4) {
        int i = 2 % 2;
        FeedbackViewModel_Factory feedbackViewModel_Factory = new FeedbackViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = Messages_gKt + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return feedbackViewModel_Factory;
        }
        throw null;
    }
}
