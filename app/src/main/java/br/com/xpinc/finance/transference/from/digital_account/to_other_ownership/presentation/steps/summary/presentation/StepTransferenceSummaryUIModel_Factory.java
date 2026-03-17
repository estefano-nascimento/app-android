package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StepTransferenceSummaryUIModel_Factory implements Factory<StepTransferenceSummaryUIModel> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Resources> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepTransferenceSummaryUIModel stepTransferenceSummaryUIModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
        return stepTransferenceSummaryUIModelColorUtilsCompanion;
    }

    private StepTransferenceSummaryUIModel_Factory(Provider<Resources> provider) {
        this.ColorUtils = provider;
    }

    private StepTransferenceSummaryUIModel ColorUtilsCompanion() {
        int i = 2 % 2;
        StepTransferenceSummaryUIModel stepTransferenceSummaryUIModel = new StepTransferenceSummaryUIModel(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stepTransferenceSummaryUIModel;
        }
        throw null;
    }

    public static StepTransferenceSummaryUIModel_Factory ColorUtils(Provider<Resources> provider) {
        int i = 2 % 2;
        StepTransferenceSummaryUIModel_Factory stepTransferenceSummaryUIModel_Factory = new StepTransferenceSummaryUIModel_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stepTransferenceSummaryUIModel_Factory;
    }
}
