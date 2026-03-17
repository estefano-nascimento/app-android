package br.com.xp.productoperations.redemption.presentation;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowModule_ProvideSuitabilityTypeDescriptionFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    private RedemptionFlowModule_ProvideSuitabilityTypeDescriptionFactory(Provider<CustomerCache> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    public static RedemptionFlowModule_ProvideSuitabilityTypeDescriptionFactory IsEnabledMessage(Provider<CustomerCache> provider) {
        int i = 2 % 2;
        RedemptionFlowModule_ProvideSuitabilityTypeDescriptionFactory redemptionFlowModule_ProvideSuitabilityTypeDescriptionFactory = new RedemptionFlowModule_ProvideSuitabilityTypeDescriptionFactory(provider);
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return redemptionFlowModule_ProvideSuitabilityTypeDescriptionFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessage(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(RedemptionFlowModule.IsEnabledMessage(customerCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
