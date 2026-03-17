package br.com.xpinc.stock.services.feedback.di;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class FeedbackModule_ProvidesFeedbackFactory implements Factory<Feedback> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<ServicesFeedbackActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Feedback feedbackFlutterError = FlutterError();
        int i4 = FlutterError + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return feedbackFlutterError;
    }

    private FeedbackModule_ProvidesFeedbackFactory(Provider<ServicesFeedbackActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private Feedback FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.get());
        }
        int i3 = 40 / 0;
        return IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.get());
    }

    public static FeedbackModule_ProvidesFeedbackFactory ColorUtils(Provider<ServicesFeedbackActivity> provider) {
        int i = 2 % 2;
        FeedbackModule_ProvidesFeedbackFactory feedbackModule_ProvidesFeedbackFactory = new FeedbackModule_ProvidesFeedbackFactory(provider);
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
        return feedbackModule_ProvidesFeedbackFactory;
    }

    private static Feedback IsEnabledMessageCompanion(ServicesFeedbackActivity servicesFeedbackActivity) {
        Feedback feedback;
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(FeedbackModule.ColorUtils(servicesFeedbackActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            feedback = (Feedback) objIsEnabledMessage;
            int i4 = 26 / 0;
        } else {
            feedback = (Feedback) objIsEnabledMessage;
        }
        int i5 = FlutterError + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return feedback;
        }
        throw null;
    }
}
