package br.com.xpinc.finance.transference.ted.deeplink;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class TransferenceUsingAgencyAndAccountDeeplink_Factory implements Factory<TransferenceUsingAgencyAndAccountDeeplink> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IReporter> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private TransferenceUsingAgencyAndAccountDeeplink_Factory(Provider<IReporter> provider) {
        this.FlutterError = provider;
    }

    private TransferenceUsingAgencyAndAccountDeeplink ColorUtilsCompanion() {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountDeeplink transferenceUsingAgencyAndAccountDeeplink = new TransferenceUsingAgencyAndAccountDeeplink(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountDeeplink;
    }

    public static TransferenceUsingAgencyAndAccountDeeplink_Factory IsEnabledMessage(Provider<IReporter> provider) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountDeeplink_Factory transferenceUsingAgencyAndAccountDeeplink_Factory = new TransferenceUsingAgencyAndAccountDeeplink_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceUsingAgencyAndAccountDeeplink_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
