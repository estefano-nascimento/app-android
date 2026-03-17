package br.com.xpinc.finance.appconfig.firebase.transference.portability;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SalaryPortabilityFeatureToggle_Factory implements Factory<SalaryPortabilityFeatureToggle> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<RemoteConfig> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        SalaryPortabilityFeatureToggle salaryPortabilityFeatureToggleColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            salaryPortabilityFeatureToggleColorUtils = ColorUtils();
            int i3 = 64 / 0;
        } else {
            salaryPortabilityFeatureToggleColorUtils = ColorUtils();
        }
        int i4 = ColorUtils + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return salaryPortabilityFeatureToggleColorUtils;
    }

    private SalaryPortabilityFeatureToggle_Factory(Provider<RemoteConfig> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private SalaryPortabilityFeatureToggle ColorUtils() {
        int i = 2 % 2;
        SalaryPortabilityFeatureToggle salaryPortabilityFeatureToggle = new SalaryPortabilityFeatureToggle(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 52 / 0;
        }
        return salaryPortabilityFeatureToggle;
    }

    public static SalaryPortabilityFeatureToggle_Factory ColorUtils(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        SalaryPortabilityFeatureToggle_Factory salaryPortabilityFeatureToggle_Factory = new SalaryPortabilityFeatureToggle_Factory(provider);
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return salaryPortabilityFeatureToggle_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
