package br.com.xpinc.finance.transference.ted.presentation.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountModule_ProvideUUIDFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final TransferenceUsingAgencyAndAccountModule_ProvideUUIDFactory IsEnabledMessageCompanion = new TransferenceUsingAgencyAndAccountModule_ProvideUUIDFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 85;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(TransferenceUsingAgencyAndAccountModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static TransferenceUsingAgencyAndAccountModule_ProvideUUIDFactory FlutterError() {
        TransferenceUsingAgencyAndAccountModule_ProvideUUIDFactory transferenceUsingAgencyAndAccountModule_ProvideUUIDFactory;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            transferenceUsingAgencyAndAccountModule_ProvideUUIDFactory = IsEnabledMessageCompanion;
            int i4 = 39 / 0;
        } else {
            transferenceUsingAgencyAndAccountModule_ProvideUUIDFactory = IsEnabledMessageCompanion;
        }
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return transferenceUsingAgencyAndAccountModule_ProvideUUIDFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
