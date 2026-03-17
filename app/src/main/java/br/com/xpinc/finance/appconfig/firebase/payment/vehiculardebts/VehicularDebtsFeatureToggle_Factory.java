package br.com.xpinc.finance.appconfig.firebase.payment.vehiculardebts;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class VehicularDebtsFeatureToggle_Factory implements Factory<VehicularDebtsFeatureToggle> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<RemoteConfig> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        VehicularDebtsFeatureToggle vehicularDebtsFeatureToggleColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return vehicularDebtsFeatureToggleColorUtilsCompanion;
    }

    private VehicularDebtsFeatureToggle_Factory(Provider<RemoteConfig> provider) {
        this.IsEnabledMessage = provider;
    }

    private VehicularDebtsFeatureToggle ColorUtilsCompanion() {
        int i = 2 % 2;
        VehicularDebtsFeatureToggle vehicularDebtsFeatureToggle = new VehicularDebtsFeatureToggle(this.IsEnabledMessage.get());
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return vehicularDebtsFeatureToggle;
    }

    public static VehicularDebtsFeatureToggle_Factory IsEnabledMessage(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        VehicularDebtsFeatureToggle_Factory vehicularDebtsFeatureToggle_Factory = new VehicularDebtsFeatureToggle_Factory(provider);
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return vehicularDebtsFeatureToggle_Factory;
        }
        throw null;
    }
}
