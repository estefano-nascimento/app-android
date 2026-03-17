package br.com.xpinc.finance.financecomponents.allowlist.directdebit;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DirectDebitFeatureFlag_Factory implements Factory<DirectDebitFeatureFlag> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DirectDebitFeatureFlag directDebitFeatureFlagIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return directDebitFeatureFlagIsEnabledMessage;
    }

    private DirectDebitFeatureFlag_Factory(Provider<ICache> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private DirectDebitFeatureFlag IsEnabledMessage() {
        int i = 2 % 2;
        DirectDebitFeatureFlag directDebitFeatureFlag = new DirectDebitFeatureFlag(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return directDebitFeatureFlag;
        }
        throw null;
    }

    public static DirectDebitFeatureFlag_Factory IsEnabledMessageCompanion(Provider<ICache> provider) {
        int i = 2 % 2;
        DirectDebitFeatureFlag_Factory directDebitFeatureFlag_Factory = new DirectDebitFeatureFlag_Factory(provider);
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return directDebitFeatureFlag_Factory;
        }
        throw null;
    }
}
