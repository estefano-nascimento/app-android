package br.com.xp.productoperations.acquisition.di;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvideSuitabilityTypeFactory implements Factory<SuitabilityType> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CustomerCache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        SuitabilityType suitabilityTypeColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            suitabilityTypeColorUtils = ColorUtils();
            int i3 = 36 / 0;
        } else {
            suitabilityTypeColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return suitabilityTypeColorUtils;
    }

    private AcquisitionFlowModule_ProvideSuitabilityTypeFactory(Provider<CustomerCache> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private SuitabilityType ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityTypeColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityTypeColorUtilsCompanion;
    }

    public static AcquisitionFlowModule_ProvideSuitabilityTypeFactory IsEnabledMessageCompanion(Provider<CustomerCache> provider) {
        int i = 2 % 2;
        AcquisitionFlowModule_ProvideSuitabilityTypeFactory acquisitionFlowModule_ProvideSuitabilityTypeFactory = new AcquisitionFlowModule_ProvideSuitabilityTypeFactory(provider);
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowModule_ProvideSuitabilityTypeFactory;
    }

    private static SuitabilityType ColorUtilsCompanion(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityType = (SuitabilityType) Preconditions.IsEnabledMessage(AcquisitionFlowModule.IsEnabledMessage(customerCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return suitabilityType;
    }
}
