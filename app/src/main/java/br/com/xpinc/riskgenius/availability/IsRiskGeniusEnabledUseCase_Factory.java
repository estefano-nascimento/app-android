package br.com.xpinc.riskgenius.availability;

import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class IsRiskGeniusEnabledUseCase_Factory implements Factory<IsRiskGeniusEnabledUseCase> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<RiskGeniusRemoteConfigRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCaseIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return isRiskGeniusEnabledUseCaseIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IsRiskGeniusEnabledUseCase IsEnabledMessage() {
        int i = 2 % 2;
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCase = new IsRiskGeniusEnabledUseCase(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return isRiskGeniusEnabledUseCase;
    }
}
