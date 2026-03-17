package br.com.xpinc.finance.financecomponents.allowlist.pix;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PixFeatureFlag_Factory implements Factory<PixFeatureFlag> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<SharedPreferences> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixFeatureFlag pixFeatureFlagFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pixFeatureFlagFlutterError;
    }

    private PixFeatureFlag_Factory(Provider<SharedPreferences> provider) {
        this.ColorUtils = provider;
    }

    private PixFeatureFlag FlutterError() {
        int i = 2 % 2;
        PixFeatureFlag pixFeatureFlag = new PixFeatureFlag(this.ColorUtils.get());
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 77 / 0;
        }
        return pixFeatureFlag;
    }

    public static PixFeatureFlag_Factory FlutterError(Provider<SharedPreferences> provider) {
        int i = 2 % 2;
        PixFeatureFlag_Factory pixFeatureFlag_Factory = new PixFeatureFlag_Factory(provider);
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixFeatureFlag_Factory;
    }
}
