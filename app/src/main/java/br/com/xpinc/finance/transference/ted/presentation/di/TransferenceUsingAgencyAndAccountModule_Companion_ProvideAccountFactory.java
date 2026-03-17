package br.com.xpinc.finance.transference.ted.presentation.di;

import android.content.res.Resources;
import br.com.xpinc.finance.transference.ted.presentation.di.TransferenceUsingAgencyAndAccountModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceUsingAgencyAndAccountModule_Companion_ProvideAccountFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final TransferenceUsingAgencyAndAccountModule.Companion FlutterError;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        throw null;
    }

    private static String IsEnabledMessage(TransferenceUsingAgencyAndAccountModule.Companion companion, Resources resources) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(resources), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (String) objIsEnabledMessage;
        }
        throw null;
    }
}
