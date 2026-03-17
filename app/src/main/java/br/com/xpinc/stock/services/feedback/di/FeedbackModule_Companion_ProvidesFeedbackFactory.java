package br.com.xpinc.stock.services.feedback.di;

import br.com.xpinc.stock.services.feedback.di.FeedbackModule;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class FeedbackModule_Companion_ProvidesFeedbackFactory implements Factory<Feedback> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final FeedbackModule.Companion ColorUtils;
    private final Provider<ServicesFeedbackActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Feedback feedbackFlutterError = FlutterError();
        int i4 = FlutterError + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return feedbackFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Feedback FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtils, this.IsEnabledMessage.get());
            obj.hashCode();
            throw null;
        }
        Feedback feedbackColorUtils = ColorUtils(this.ColorUtils, this.IsEnabledMessage.get());
        int i3 = FlutterError + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return feedbackColorUtils;
        }
        throw null;
    }

    private static Feedback ColorUtils(FeedbackModule.Companion companion, ServicesFeedbackActivity servicesFeedbackActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Feedback feedback = (Feedback) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(servicesFeedbackActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return feedback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
