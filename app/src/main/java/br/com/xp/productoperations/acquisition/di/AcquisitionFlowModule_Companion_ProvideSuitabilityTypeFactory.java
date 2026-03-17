package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvideSuitabilityTypeFactory implements Factory<SuitabilityType> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final AcquisitionFlowModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityTypeFlutterError = FlutterError();
        int i4 = ColorUtils + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return suitabilityTypeFlutterError;
        }
        throw null;
    }

    private SuitabilityType FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SuitabilityType ColorUtilsCompanion(AcquisitionFlowModule.Companion companion, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityType = (SuitabilityType) Preconditions.IsEnabledMessage(companion.FlutterError(customerCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityType;
    }
}
