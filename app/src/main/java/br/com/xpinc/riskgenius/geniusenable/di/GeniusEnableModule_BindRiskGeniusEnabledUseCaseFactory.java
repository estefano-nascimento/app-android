package br.com.xpinc.riskgenius.geniusenable.di;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepository;
import br.com.xpinc.riskgenius.geniusenable.domain.RiskGeniusEnabledUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GeniusEnableModule_BindRiskGeniusEnabledUseCaseFactory implements Factory<RiskGeniusEnabledUseCase> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final GeniusEnableModule ColorUtils;
    private final Provider<RiskGeniusEnabledRepository> ColorUtilsCompanion;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        RiskGeniusEnabledUseCase riskGeniusEnabledUseCaseColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return riskGeniusEnabledUseCaseColorUtilsCompanion;
        }
        throw null;
    }

    private RiskGeniusEnabledUseCase ColorUtilsCompanion() {
        RiskGeniusEnabledUseCase riskGeniusEnabledUseCaseIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            riskGeniusEnabledUseCaseIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
            int i3 = 14 / 0;
        } else {
            riskGeniusEnabledUseCaseIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        }
        int i4 = FlutterError + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusEnabledUseCaseIsEnabledMessageCompanion;
    }

    private static RiskGeniusEnabledUseCase IsEnabledMessageCompanion(GeniusEnableModule geniusEnableModule, RiskGeniusEnabledRepository riskGeniusEnabledRepository, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusEnabledUseCase riskGeniusEnabledUseCase = (RiskGeniusEnabledUseCase) Preconditions.IsEnabledMessage(geniusEnableModule.ColorUtilsCompanion(riskGeniusEnabledRepository, iReporter), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusEnabledUseCase;
    }
}
