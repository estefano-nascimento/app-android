package br.com.xpinc.finance.appconfig.firebase.pix.info;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixFlowRestructuringFeatureToggle_Factory implements Factory<PixFlowRestructuringFeatureToggle> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<RemoteConfig> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixFlowRestructuringFeatureToggle pixFlowRestructuringFeatureToggleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pixFlowRestructuringFeatureToggleIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixFlowRestructuringFeatureToggle IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixFlowRestructuringFeatureToggle pixFlowRestructuringFeatureToggle = new PixFlowRestructuringFeatureToggle(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return pixFlowRestructuringFeatureToggle;
    }
}
