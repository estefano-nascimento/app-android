package br.com.xpinc.stock.services.survey.di;

import br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyModule_ProvidesServiceIdFactory implements Factory<Integer> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<SurveyActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private SurveyModule_ProvidesServiceIdFactory(Provider<SurveyActivity> provider) {
        this.ColorUtils = provider;
    }

    private Integer FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Integer.valueOf(IsEnabledMessageCompanion(this.ColorUtils.get()));
            throw null;
        }
        Integer numValueOf = Integer.valueOf(IsEnabledMessageCompanion(this.ColorUtils.get()));
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 71 / 0;
        }
        return numValueOf;
    }

    public static SurveyModule_ProvidesServiceIdFactory IsEnabledMessage(Provider<SurveyActivity> provider) {
        int i = 2 % 2;
        SurveyModule_ProvidesServiceIdFactory surveyModule_ProvidesServiceIdFactory = new SurveyModule_ProvidesServiceIdFactory(provider);
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return surveyModule_ProvidesServiceIdFactory;
    }

    private static int IsEnabledMessageCompanion(SurveyActivity surveyActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = SurveyModule.IsEnabledMessage(surveyActivity);
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iIsEnabledMessage;
        }
        throw null;
    }
}
