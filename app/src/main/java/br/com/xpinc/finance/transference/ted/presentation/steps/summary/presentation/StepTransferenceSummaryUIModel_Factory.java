package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import android.content.res.Resources;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepTransferenceSummaryUIModel_Factory implements Factory<StepTransferenceSummaryUIModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Resources> ColorUtilsCompanion;
    private final Provider<IDateHelper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryUIModel stepTransferenceSummaryUIModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stepTransferenceSummaryUIModelColorUtilsCompanion;
    }

    private StepTransferenceSummaryUIModel_Factory(Provider<Resources> provider, Provider<IDateHelper> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private StepTransferenceSummaryUIModel ColorUtilsCompanion() {
        int i = 2 % 2;
        StepTransferenceSummaryUIModel stepTransferenceSummaryUIModel = new StepTransferenceSummaryUIModel(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return stepTransferenceSummaryUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StepTransferenceSummaryUIModel_Factory IsEnabledMessage(Provider<Resources> provider, Provider<IDateHelper> provider2) {
        int i = 2 % 2;
        StepTransferenceSummaryUIModel_Factory stepTransferenceSummaryUIModel_Factory = new StepTransferenceSummaryUIModel_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stepTransferenceSummaryUIModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
