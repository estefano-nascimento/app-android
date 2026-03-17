package br.com.xpinc.finance.transference.ted.presentation.di;

import android.content.res.Resources;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountModule_ProvideAccountFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Resources> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private TransferenceUsingAgencyAndAccountModule_ProvideAccountFactory(Provider<Resources> provider) {
        this.IsEnabledMessage = provider;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TransferenceUsingAgencyAndAccountModule_ProvideAccountFactory FlutterError(Provider<Resources> provider) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountModule_ProvideAccountFactory transferenceUsingAgencyAndAccountModule_ProvideAccountFactory = new TransferenceUsingAgencyAndAccountModule_ProvideAccountFactory(provider);
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceUsingAgencyAndAccountModule_ProvideAccountFactory;
        }
        throw null;
    }

    private static String ColorUtilsCompanion(Resources resources) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(TransferenceUsingAgencyAndAccountModule.ColorUtils(resources), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
