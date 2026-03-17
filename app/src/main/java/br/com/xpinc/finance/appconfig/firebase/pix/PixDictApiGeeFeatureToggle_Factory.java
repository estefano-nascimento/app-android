package br.com.xpinc.finance.appconfig.firebase.pix;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixDictApiGeeFeatureToggle_Factory implements Factory<PixDictApiGeeFeatureToggle> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<RemoteConfig> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        PixDictApiGeeFeatureToggle pixDictApiGeeFeatureToggleIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return pixDictApiGeeFeatureToggleIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private PixDictApiGeeFeatureToggle IsEnabledMessage() {
        int i = 2 % 2;
        PixDictApiGeeFeatureToggle pixDictApiGeeFeatureToggle = new PixDictApiGeeFeatureToggle(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixDictApiGeeFeatureToggle;
    }
}
