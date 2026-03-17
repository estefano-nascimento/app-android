package br.com.xpinc.stock.services.feedback.di;

import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class FeedbackModule_ProvidesAnalyticsServiceNameFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<ServicesFeedbackActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private FeedbackModule_ProvidesAnalyticsServiceNameFactory(Provider<ServicesFeedbackActivity> provider) {
        this.ColorUtils = provider;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    public static FeedbackModule_ProvidesAnalyticsServiceNameFactory IsEnabledMessageCompanion(Provider<ServicesFeedbackActivity> provider) {
        int i = 2 % 2;
        FeedbackModule_ProvidesAnalyticsServiceNameFactory feedbackModule_ProvidesAnalyticsServiceNameFactory = new FeedbackModule_ProvidesAnalyticsServiceNameFactory(provider);
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return feedbackModule_ProvidesAnalyticsServiceNameFactory;
    }

    private static String FlutterError(ServicesFeedbackActivity servicesFeedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = FeedbackModule.IsEnabledMessageCompanion(servicesFeedbackActivity);
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
