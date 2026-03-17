package br.com.xpinc.finance.appconfig.firebase.pix.new_experience;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class SummaryScreenInFlutterFeatureToggle_Factory implements Factory<SummaryScreenInFlutterFeatureToggle> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SummaryScreenInFlutterFeatureToggle summaryScreenInFlutterFeatureToggleColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return summaryScreenInFlutterFeatureToggleColorUtilsCompanion;
    }

    private SummaryScreenInFlutterFeatureToggle ColorUtilsCompanion() {
        int i = 2 % 2;
        SummaryScreenInFlutterFeatureToggle summaryScreenInFlutterFeatureToggle = new SummaryScreenInFlutterFeatureToggle(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return summaryScreenInFlutterFeatureToggle;
    }
}
