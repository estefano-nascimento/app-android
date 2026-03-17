package br.com.xpinc.finance.financecomponents.allowlist.payment;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class VehicularDebitsFlutterFeatureFlag_Factory implements Factory<VehicularDebitsFlutterFeatureFlag> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<RemoteConfig> FlutterError;
    private final Provider<ICache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        VehicularDebitsFlutterFeatureFlag vehicularDebitsFlutterFeatureFlagColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        return vehicularDebitsFlutterFeatureFlagColorUtils;
    }

    private VehicularDebitsFlutterFeatureFlag ColorUtils() {
        int i = 2 % 2;
        VehicularDebitsFlutterFeatureFlag vehicularDebitsFlutterFeatureFlag = new VehicularDebitsFlutterFeatureFlag(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return vehicularDebitsFlutterFeatureFlag;
    }
}
