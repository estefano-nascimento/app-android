package br.com.xpinc.finance.financecomponents.allowlist.payment;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class VehicularDebitsFeatureFlag_Factory implements Factory<VehicularDebitsFeatureFlag> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ICache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        VehicularDebitsFeatureFlag vehicularDebitsFeatureFlagIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return vehicularDebitsFeatureFlagIsEnabledMessageCompanion;
    }

    private VehicularDebitsFeatureFlag_Factory(Provider<ICache> provider) {
        this.IsEnabledMessage = provider;
    }

    private VehicularDebitsFeatureFlag IsEnabledMessageCompanion() {
        int i = 2 % 2;
        VehicularDebitsFeatureFlag vehicularDebitsFeatureFlag = new VehicularDebitsFeatureFlag(this.IsEnabledMessage.get());
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return vehicularDebitsFeatureFlag;
    }

    public static VehicularDebitsFeatureFlag_Factory IsEnabledMessageCompanion(Provider<ICache> provider) {
        int i = 2 % 2;
        VehicularDebitsFeatureFlag_Factory vehicularDebitsFeatureFlag_Factory = new VehicularDebitsFeatureFlag_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 68 / 0;
        }
        return vehicularDebitsFeatureFlag_Factory;
    }
}
