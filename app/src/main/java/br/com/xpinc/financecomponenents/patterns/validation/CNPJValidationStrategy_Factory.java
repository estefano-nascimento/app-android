package br.com.xpinc.financecomponenents.patterns.validation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class CNPJValidationStrategy_Factory implements Factory<CNPJValidationStrategy> {
    private static int ColorUtils = 1;
    private static final CNPJValidationStrategy_Factory ColorUtilsCompanion = new CNPJValidationStrategy_Factory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CNPJValidationStrategy cNPJValidationStrategyIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return cNPJValidationStrategyIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static CNPJValidationStrategy IsEnabledMessage() {
        int i = 2 % 2;
        CNPJValidationStrategy cNPJValidationStrategy = new CNPJValidationStrategy();
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return cNPJValidationStrategy;
    }
}
