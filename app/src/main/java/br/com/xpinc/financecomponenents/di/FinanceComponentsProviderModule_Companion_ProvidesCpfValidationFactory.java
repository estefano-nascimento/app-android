package br.com.xpinc.financecomponenents.di;

import br.com.xpinc.financecomponenents.di.FinanceComponentsProviderModule;
import br.com.xpinc.financecomponenents.patterns.validation.CPFValidationStrategy;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceComponentsProviderModule_Companion_ProvidesCpfValidationFactory implements Factory<CPFValidationStrategy> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final FinanceComponentsProviderModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CPFValidationStrategy cPFValidationStrategyColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return cPFValidationStrategyColorUtils;
    }

    private CPFValidationStrategy ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CPFValidationStrategy cPFValidationStrategyIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError);
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return cPFValidationStrategyIsEnabledMessageCompanion;
    }

    private static CPFValidationStrategy IsEnabledMessageCompanion(FinanceComponentsProviderModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CPFValidationStrategy cPFValidationStrategy = (CPFValidationStrategy) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return cPFValidationStrategy;
    }
}
