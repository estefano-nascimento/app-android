package br.com.xpinc.finance.activation.termsandcondition.presentation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountTermsAndConditionsUIModel_Factory implements Factory<DigitalAccountTermsAndConditionsUIModel> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final DigitalAccountTermsAndConditionsUIModel_Factory IsEnabledMessage = new DigitalAccountTermsAndConditionsUIModel_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DigitalAccountTermsAndConditionsUIModel digitalAccountTermsAndConditionsUIModelColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            digitalAccountTermsAndConditionsUIModelColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 51 / 0;
        } else {
            digitalAccountTermsAndConditionsUIModelColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = FlutterError + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountTermsAndConditionsUIModelColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 101;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 93 / 0;
        }
    }

    private static DigitalAccountTermsAndConditionsUIModel ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsUIModel digitalAccountTermsAndConditionsUIModel = new DigitalAccountTermsAndConditionsUIModel();
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 38 / 0;
        }
        return digitalAccountTermsAndConditionsUIModel;
    }

    public static DigitalAccountTermsAndConditionsUIModel_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        DigitalAccountTermsAndConditionsUIModel_Factory digitalAccountTermsAndConditionsUIModel_Factory = IsEnabledMessage;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountTermsAndConditionsUIModel_Factory;
    }
}
