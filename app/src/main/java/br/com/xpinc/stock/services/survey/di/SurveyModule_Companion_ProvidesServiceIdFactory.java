package br.com.xpinc.stock.services.survey.di;

import br.com.xpinc.stock.services.survey.di.SurveyModule;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class SurveyModule_Companion_ProvidesServiceIdFactory implements Factory<Integer> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<SurveyActivity> FlutterError;
    private final SurveyModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Integer ColorUtilsCompanion() {
        Integer numValueOf;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            numValueOf = Integer.valueOf(IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get()));
            int i3 = 72 / 0;
        } else {
            numValueOf = Integer.valueOf(IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get()));
        }
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return numValueOf;
        }
        throw null;
    }

    private static int IsEnabledMessage(SurveyModule.Companion companion, SurveyActivity surveyActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = companion.ColorUtilsCompanion(surveyActivity);
        int i4 = IsEnabledMessage + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iColorUtilsCompanion;
        }
        throw null;
    }
}
