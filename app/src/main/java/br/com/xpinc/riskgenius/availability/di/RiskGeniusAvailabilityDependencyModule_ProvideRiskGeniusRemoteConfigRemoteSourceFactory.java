package br.com.xpinc.riskgenius.availability.di;

import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSource;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RiskGeniusAvailabilityDependencyModule_ProvideRiskGeniusRemoteConfigRemoteSourceFactory implements Factory<RiskGeniusRemoteConfigDataSource> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final RiskGeniusAvailabilityDependencyModule ColorUtilsCompanion;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSourceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return riskGeniusRemoteConfigDataSourceColorUtilsCompanion;
    }

    private RiskGeniusRemoteConfigDataSource ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSourceColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusRemoteConfigDataSourceColorUtils;
    }

    private static RiskGeniusRemoteConfigDataSource ColorUtils(RiskGeniusAvailabilityDependencyModule riskGeniusAvailabilityDependencyModule, FirebaseRemoteConfig firebaseRemoteConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSource = (RiskGeniusRemoteConfigDataSource) Preconditions.IsEnabledMessage(riskGeniusAvailabilityDependencyModule.ColorUtils(firebaseRemoteConfig), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusRemoteConfigDataSource;
    }
}
