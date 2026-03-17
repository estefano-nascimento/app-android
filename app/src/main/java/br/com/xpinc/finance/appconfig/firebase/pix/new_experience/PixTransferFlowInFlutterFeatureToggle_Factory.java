package br.com.xpinc.finance.appconfig.firebase.pix.new_experience;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixTransferFlowInFlutterFeatureToggle_Factory implements Factory<PixTransferFlowInFlutterFeatureToggle> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<RemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixTransferFlowInFlutterFeatureToggle pixTransferFlowInFlutterFeatureToggleFlutterError = FlutterError();
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pixTransferFlowInFlutterFeatureToggleFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixTransferFlowInFlutterFeatureToggle FlutterError() {
        int i = 2 % 2;
        PixTransferFlowInFlutterFeatureToggle pixTransferFlowInFlutterFeatureToggle = new PixTransferFlowInFlutterFeatureToggle(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixTransferFlowInFlutterFeatureToggle;
    }
}
