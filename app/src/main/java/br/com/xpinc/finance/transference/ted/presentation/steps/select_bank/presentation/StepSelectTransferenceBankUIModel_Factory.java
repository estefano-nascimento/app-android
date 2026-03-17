package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class StepSelectTransferenceBankUIModel_Factory implements Factory<StepSelectTransferenceBankUIModel> {
    private static final StepSelectTransferenceBankUIModel_Factory ColorUtils = new StepSelectTransferenceBankUIModel_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepSelectTransferenceBankUIModel stepSelectTransferenceBankUIModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stepSelectTransferenceBankUIModelColorUtilsCompanion;
    }

    static {
        int i = FlutterError + 101;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static StepSelectTransferenceBankUIModel ColorUtilsCompanion() {
        int i = 2 % 2;
        StepSelectTransferenceBankUIModel stepSelectTransferenceBankUIModel = new StepSelectTransferenceBankUIModel();
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stepSelectTransferenceBankUIModel;
    }

    public static StepSelectTransferenceBankUIModel_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StepSelectTransferenceBankUIModel_Factory stepSelectTransferenceBankUIModel_Factory = ColorUtils;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stepSelectTransferenceBankUIModel_Factory;
    }
}
