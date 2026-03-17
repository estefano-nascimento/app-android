package br.com.xpinc.riskgenius.availability.di;

import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepository;
import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSource;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RiskGeniusAvailabilityDependencyModule_ProvideRiskGeniusRemoteConfigRepositoryFactory implements Factory<RiskGeniusRemoteConfigRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<RiskGeniusRemoteConfigDataSource> ColorUtils;
    private final Provider<RiskGeniusRemoteConfigDataSource> FlutterError;
    private final RiskGeniusAvailabilityDependencyModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigRepository riskGeniusRemoteConfigRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return riskGeniusRemoteConfigRepositoryColorUtilsCompanion;
        }
        throw null;
    }

    private RiskGeniusRemoteConfigRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RiskGeniusRemoteConfigRepository riskGeniusRemoteConfigRepositoryIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.ColorUtils.get());
        int i3 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 83 / 0;
        }
        return riskGeniusRemoteConfigRepositoryIsEnabledMessage;
    }

    private static RiskGeniusRemoteConfigRepository IsEnabledMessage(RiskGeniusAvailabilityDependencyModule riskGeniusAvailabilityDependencyModule, RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSource, RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSource2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigRepository riskGeniusRemoteConfigRepository = (RiskGeniusRemoteConfigRepository) Preconditions.IsEnabledMessage(riskGeniusAvailabilityDependencyModule.IsEnabledMessageCompanion(riskGeniusRemoteConfigDataSource, riskGeniusRemoteConfigDataSource2), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return riskGeniusRemoteConfigRepository;
    }
}
