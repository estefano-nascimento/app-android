package br.com.xp.productoperations.redemption.presentation;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowModule_ProvideSuitabilityTypeFactory implements Factory<SuitabilityType> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<CustomerCache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SuitabilityType suitabilityTypeFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return suitabilityTypeFlutterError;
    }

    private RedemptionFlowModule_ProvideSuitabilityTypeFactory(Provider<CustomerCache> provider) {
        this.FlutterError = provider;
    }

    private SuitabilityType FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityTypeIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return suitabilityTypeIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static RedemptionFlowModule_ProvideSuitabilityTypeFactory FlutterError(Provider<CustomerCache> provider) {
        int i = 2 % 2;
        RedemptionFlowModule_ProvideSuitabilityTypeFactory redemptionFlowModule_ProvideSuitabilityTypeFactory = new RedemptionFlowModule_ProvideSuitabilityTypeFactory(provider);
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return redemptionFlowModule_ProvideSuitabilityTypeFactory;
        }
        throw null;
    }

    private static SuitabilityType IsEnabledMessageCompanion(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityType = (SuitabilityType) Preconditions.IsEnabledMessage(RedemptionFlowModule.IsEnabledMessageCompanion(customerCache), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityType;
    }
}
