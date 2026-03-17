package br.com.xpinc.finance.appconfig.firebase.pix.info;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixCorporateValidationCancelButtonFeatureToggle_Factory implements Factory<PixCorporateValidationCancelButtonFeatureToggle> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixCorporateValidationCancelButtonFeatureToggle pixCorporateValidationCancelButtonFeatureToggleColorUtils = ColorUtils();
        int i3 = ColorUtils + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pixCorporateValidationCancelButtonFeatureToggleColorUtils;
    }

    private PixCorporateValidationCancelButtonFeatureToggle ColorUtils() {
        int i = 2 % 2;
        PixCorporateValidationCancelButtonFeatureToggle pixCorporateValidationCancelButtonFeatureToggle = new PixCorporateValidationCancelButtonFeatureToggle(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 74 / 0;
        }
        return pixCorporateValidationCancelButtonFeatureToggle;
    }
}
