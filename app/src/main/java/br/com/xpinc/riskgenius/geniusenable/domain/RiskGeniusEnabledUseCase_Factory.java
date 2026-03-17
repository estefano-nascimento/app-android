package br.com.xpinc.riskgenius.geniusenable.domain;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RiskGeniusEnabledUseCase_Factory implements Factory<RiskGeniusEnabledUseCase> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<RiskGeniusEnabledRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RiskGeniusEnabledUseCase IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RiskGeniusEnabledUseCase riskGeniusEnabledUseCase = new RiskGeniusEnabledUseCase(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusEnabledUseCase;
    }
}
