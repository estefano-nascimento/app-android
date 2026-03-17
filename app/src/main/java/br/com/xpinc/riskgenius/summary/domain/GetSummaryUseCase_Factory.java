package br.com.xpinc.riskgenius.summary.domain;

import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class GetSummaryUseCase_Factory implements Factory<GetSummaryUseCase> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<SimulateRiskCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        GetSummaryUseCase getSummaryUseCaseIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return getSummaryUseCaseIsEnabledMessage;
    }

    private GetSummaryUseCase_Factory(Provider<SimulateRiskCache> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private GetSummaryUseCase IsEnabledMessage() {
        int i = 2 % 2;
        GetSummaryUseCase getSummaryUseCase = new GetSummaryUseCase(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return getSummaryUseCase;
    }

    public static GetSummaryUseCase_Factory IsEnabledMessage(Provider<SimulateRiskCache> provider) {
        int i = 2 % 2;
        GetSummaryUseCase_Factory getSummaryUseCase_Factory = new GetSummaryUseCase_Factory(provider);
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return getSummaryUseCase_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
