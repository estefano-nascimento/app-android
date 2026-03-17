package br.com.xp.productoperations.suitability.data;

import br.com.xp.productoperations.suitability.data.service.SuitabilityService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuitabilityChangeRepository_Factory implements Factory<SuitabilityChangeRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SuitabilityService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityChangeRepository suitabilityChangeRepositoryIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return suitabilityChangeRepositoryIsEnabledMessage;
    }

    private SuitabilityChangeRepository IsEnabledMessage() {
        int i = 2 % 2;
        SuitabilityChangeRepository suitabilityChangeRepository = new SuitabilityChangeRepository(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return suitabilityChangeRepository;
    }
}
