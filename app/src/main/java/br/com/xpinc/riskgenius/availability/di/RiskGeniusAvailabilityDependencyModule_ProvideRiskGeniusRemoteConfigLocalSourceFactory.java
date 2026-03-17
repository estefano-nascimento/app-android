package br.com.xpinc.riskgenius.availability.di;

import android.content.Context;
import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RiskGeniusAvailabilityDependencyModule_ProvideRiskGeniusRemoteConfigLocalSourceFactory implements Factory<RiskGeniusRemoteConfigDataSource> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Context> ColorUtilsCompanion;
    private final RiskGeniusAvailabilityDependencyModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private RiskGeniusRemoteConfigDataSource IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSourceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return riskGeniusRemoteConfigDataSourceColorUtilsCompanion;
        }
        throw null;
    }

    private static RiskGeniusRemoteConfigDataSource ColorUtilsCompanion(RiskGeniusAvailabilityDependencyModule riskGeniusAvailabilityDependencyModule, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSource = (RiskGeniusRemoteConfigDataSource) Preconditions.IsEnabledMessage(riskGeniusAvailabilityDependencyModule.ColorUtilsCompanion(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return riskGeniusRemoteConfigDataSource;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
