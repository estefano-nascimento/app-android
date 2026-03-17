package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class InputBeneficiaryFormMapper_Factory implements Factory<InputBeneficiaryFormMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final InputBeneficiaryFormMapper_Factory IsEnabledMessageCompanion = new InputBeneficiaryFormMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 55;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static InputBeneficiaryFormMapper FlutterError() {
        int i = 2 % 2;
        InputBeneficiaryFormMapper inputBeneficiaryFormMapper = new InputBeneficiaryFormMapper();
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return inputBeneficiaryFormMapper;
        }
        throw null;
    }

    public static InputBeneficiaryFormMapper_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        InputBeneficiaryFormMapper_Factory inputBeneficiaryFormMapper_Factory = IsEnabledMessageCompanion;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return inputBeneficiaryFormMapper_Factory;
    }
}
