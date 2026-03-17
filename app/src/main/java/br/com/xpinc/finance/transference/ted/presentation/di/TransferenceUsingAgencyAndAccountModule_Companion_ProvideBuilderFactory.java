package br.com.xpinc.finance.transference.ted.presentation.di;

import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.di.TransferenceUsingAgencyAndAccountModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceUsingAgencyAndAccountModule_Companion_ProvideBuilderFactory implements Factory<ITransferenceUsingAgencyAndAccountBuilder> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<String> ColorUtilsCompanion;
    private final TransferenceUsingAgencyAndAccountModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderFlutterError = FlutterError();
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return iTransferenceUsingAgencyAndAccountBuilderFlutterError;
    }

    private ITransferenceUsingAgencyAndAccountBuilder FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
            throw null;
        }
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderColorUtils = ColorUtils(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iTransferenceUsingAgencyAndAccountBuilderColorUtils;
    }

    private static ITransferenceUsingAgencyAndAccountBuilder ColorUtils(TransferenceUsingAgencyAndAccountModule.Companion companion, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder = (ITransferenceUsingAgencyAndAccountBuilder) Preconditions.IsEnabledMessage(companion.ColorUtils(str), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iTransferenceUsingAgencyAndAccountBuilder;
        }
        obj.hashCode();
        throw null;
    }
}
