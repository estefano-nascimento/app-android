package br.com.xpinc.finance.transference.ted.presentation.di;

import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountModule_ProvideBuilderFactory implements Factory<ITransferenceUsingAgencyAndAccountBuilder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<String> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private TransferenceUsingAgencyAndAccountModule_ProvideBuilderFactory(Provider<String> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private ITransferenceUsingAgencyAndAccountBuilder ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(this.ColorUtilsCompanion.get());
            obj.hashCode();
            throw null;
        }
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        int i3 = ColorUtils + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iTransferenceUsingAgencyAndAccountBuilderFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static TransferenceUsingAgencyAndAccountModule_ProvideBuilderFactory IsEnabledMessageCompanion(Provider<String> provider) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountModule_ProvideBuilderFactory transferenceUsingAgencyAndAccountModule_ProvideBuilderFactory = new TransferenceUsingAgencyAndAccountModule_ProvideBuilderFactory(provider);
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 74 / 0;
        }
        return transferenceUsingAgencyAndAccountModule_ProvideBuilderFactory;
    }

    private static ITransferenceUsingAgencyAndAccountBuilder FlutterError(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(TransferenceUsingAgencyAndAccountModule.IsEnabledMessage(str), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (ITransferenceUsingAgencyAndAccountBuilder) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
