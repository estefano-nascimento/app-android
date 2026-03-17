package br.com.xpinc.finance.appconfig.firebase.transference.new_experience;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SummaryTEDScreenInFlutterFeatureToggle_Factory implements Factory<SummaryTEDScreenInFlutterFeatureToggle> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<RemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SummaryTEDScreenInFlutterFeatureToggle summaryTEDScreenInFlutterFeatureToggleColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        return summaryTEDScreenInFlutterFeatureToggleColorUtils;
    }

    private SummaryTEDScreenInFlutterFeatureToggle_Factory(Provider<RemoteConfig> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private SummaryTEDScreenInFlutterFeatureToggle ColorUtils() {
        int i = 2 % 2;
        SummaryTEDScreenInFlutterFeatureToggle summaryTEDScreenInFlutterFeatureToggle = new SummaryTEDScreenInFlutterFeatureToggle(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return summaryTEDScreenInFlutterFeatureToggle;
    }

    public static SummaryTEDScreenInFlutterFeatureToggle_Factory ColorUtils(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        SummaryTEDScreenInFlutterFeatureToggle_Factory summaryTEDScreenInFlutterFeatureToggle_Factory = new SummaryTEDScreenInFlutterFeatureToggle_Factory(provider);
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 20 / 0;
        }
        return summaryTEDScreenInFlutterFeatureToggle_Factory;
    }
}
