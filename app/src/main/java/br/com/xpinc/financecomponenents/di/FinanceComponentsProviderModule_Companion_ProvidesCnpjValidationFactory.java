package br.com.xpinc.financecomponenents.di;

import br.com.xpinc.financecomponenents.di.FinanceComponentsProviderModule;
import br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceComponentsProviderModule_Companion_ProvidesCnpjValidationFactory implements Factory<CNPJValidationStrategy> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FinanceComponentsProviderModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CNPJValidationStrategy cNPJValidationStrategyFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return cNPJValidationStrategyFlutterError;
    }

    private CNPJValidationStrategy FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CNPJValidationStrategy cNPJValidationStrategyFlutterError = FlutterError(this.ColorUtilsCompanion);
        int i4 = ColorUtils + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
        return cNPJValidationStrategyFlutterError;
    }

    private static CNPJValidationStrategy FlutterError(FinanceComponentsProviderModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CNPJValidationStrategy cNPJValidationStrategy = (CNPJValidationStrategy) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return cNPJValidationStrategy;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
