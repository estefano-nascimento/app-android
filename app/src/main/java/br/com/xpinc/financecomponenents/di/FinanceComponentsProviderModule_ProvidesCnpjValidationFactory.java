package br.com.xpinc.financecomponenents.di;

import br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class FinanceComponentsProviderModule_ProvidesCnpjValidationFactory implements Factory<CNPJValidationStrategy> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final FinanceComponentsProviderModule_ProvidesCnpjValidationFactory IsEnabledMessage = new FinanceComponentsProviderModule_ProvidesCnpjValidationFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 75;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static CNPJValidationStrategy FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CNPJValidationStrategy cNPJValidationStrategyColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return cNPJValidationStrategyColorUtils;
    }

    private static CNPJValidationStrategy ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CNPJValidationStrategy cNPJValidationStrategy = (CNPJValidationStrategy) Preconditions.IsEnabledMessage(FinanceComponentsProviderModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return cNPJValidationStrategy;
    }

    public static FinanceComponentsProviderModule_ProvidesCnpjValidationFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        FinanceComponentsProviderModule_ProvidesCnpjValidationFactory financeComponentsProviderModule_ProvidesCnpjValidationFactory = IsEnabledMessage;
        int i4 = i2 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return financeComponentsProviderModule_ProvidesCnpjValidationFactory;
        }
        obj.hashCode();
        throw null;
    }
}
