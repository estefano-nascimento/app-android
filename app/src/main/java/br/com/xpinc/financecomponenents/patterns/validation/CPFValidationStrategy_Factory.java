package br.com.xpinc.financecomponenents.patterns.validation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class CPFValidationStrategy_Factory implements Factory<CPFValidationStrategy> {
    private static final CPFValidationStrategy_Factory ColorUtils = new CPFValidationStrategy_Factory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CPFValidationStrategy cPFValidationStrategyFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return cPFValidationStrategyFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 79;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static CPFValidationStrategy FlutterError() {
        int i = 2 % 2;
        CPFValidationStrategy cPFValidationStrategy = new CPFValidationStrategy();
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return cPFValidationStrategy;
        }
        throw null;
    }
}
