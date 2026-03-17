package br.com.xpinc.stock.services.feedback.di;

import br.com.xpinc.stock.services.feedback.di.FeedbackModule;
import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class FeedbackModule_Companion_ProvidesAnalyticsServiceNameFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ServicesFeedbackActivity> ColorUtilsCompanion;
    private final FeedbackModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
        return strIsEnabledMessage;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static String IsEnabledMessageCompanion(FeedbackModule.Companion companion, ServicesFeedbackActivity servicesFeedbackActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = companion.IsEnabledMessageCompanion(servicesFeedbackActivity);
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return strIsEnabledMessageCompanion;
    }
}
