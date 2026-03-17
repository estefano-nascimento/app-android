package br.com.xpinc.financecomponenents.di;

import br.com.xpinc.financecomponenents.patterns.validation.CPFValidationStrategy;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class FinanceComponentsProviderModule_ProvidesCpfValidationFactory implements Factory<CPFValidationStrategy> {
    private static final FinanceComponentsProviderModule_ProvidesCpfValidationFactory ColorUtils = new FinanceComponentsProviderModule_ProvidesCpfValidationFactory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 69;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static CPFValidationStrategy IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static CPFValidationStrategy ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CPFValidationStrategy cPFValidationStrategy = (CPFValidationStrategy) Preconditions.IsEnabledMessage(FinanceComponentsProviderModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return cPFValidationStrategy;
        }
        throw null;
    }

    public static FinanceComponentsProviderModule_ProvidesCpfValidationFactory IsEnabledMessageCompanion() {
        FinanceComponentsProviderModule_ProvidesCpfValidationFactory financeComponentsProviderModule_ProvidesCpfValidationFactory;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            financeComponentsProviderModule_ProvidesCpfValidationFactory = ColorUtils;
            int i4 = 81 / 0;
        } else {
            financeComponentsProviderModule_ProvidesCpfValidationFactory = ColorUtils;
        }
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return financeComponentsProviderModule_ProvidesCpfValidationFactory;
    }
}
