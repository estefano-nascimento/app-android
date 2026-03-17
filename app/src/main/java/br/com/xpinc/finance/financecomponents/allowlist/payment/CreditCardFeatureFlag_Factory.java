package br.com.xpinc.finance.financecomponents.allowlist.payment;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CreditCardFeatureFlag_Factory implements Factory<CreditCardFeatureFlag> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<ICache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        CreditCardFeatureFlag creditCardFeatureFlagColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            creditCardFeatureFlagColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 8 / 0;
        } else {
            creditCardFeatureFlagColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtils + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return creditCardFeatureFlagColorUtilsCompanion;
        }
        throw null;
    }

    private CreditCardFeatureFlag_Factory(Provider<ICache> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private CreditCardFeatureFlag ColorUtilsCompanion() {
        int i = 2 % 2;
        CreditCardFeatureFlag creditCardFeatureFlag = new CreditCardFeatureFlag(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return creditCardFeatureFlag;
    }

    public static CreditCardFeatureFlag_Factory FlutterError(Provider<ICache> provider) {
        int i = 2 % 2;
        CreditCardFeatureFlag_Factory creditCardFeatureFlag_Factory = new CreditCardFeatureFlag_Factory(provider);
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return creditCardFeatureFlag_Factory;
    }
}
