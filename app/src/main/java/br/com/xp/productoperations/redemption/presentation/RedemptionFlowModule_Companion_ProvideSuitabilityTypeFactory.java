package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.redemption.presentation.RedemptionFlowModule;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowModule_Companion_ProvideSuitabilityTypeFactory implements Factory<SuitabilityType> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RedemptionFlowModule.Companion ColorUtils;
    private final Provider<CustomerCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SuitabilityType ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityTypeIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return suitabilityTypeIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SuitabilityType IsEnabledMessageCompanion(RedemptionFlowModule.Companion companion, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityType = (SuitabilityType) Preconditions.IsEnabledMessage(companion.ColorUtils(customerCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityType;
    }
}
