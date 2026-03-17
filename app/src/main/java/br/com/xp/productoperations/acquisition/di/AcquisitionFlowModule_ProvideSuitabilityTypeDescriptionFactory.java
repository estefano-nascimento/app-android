package br.com.xp.productoperations.acquisition.di;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvideSuitabilityTypeDescriptionFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<CustomerCache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        String strFlutterError = FlutterError();
        int i3 = ColorUtils + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return strFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private AcquisitionFlowModule_ProvideSuitabilityTypeDescriptionFactory(Provider<CustomerCache> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtils;
        }
        throw null;
    }

    public static AcquisitionFlowModule_ProvideSuitabilityTypeDescriptionFactory FlutterError(Provider<CustomerCache> provider) {
        int i = 2 % 2;
        AcquisitionFlowModule_ProvideSuitabilityTypeDescriptionFactory acquisitionFlowModule_ProvideSuitabilityTypeDescriptionFactory = new AcquisitionFlowModule_ProvideSuitabilityTypeDescriptionFactory(provider);
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowModule_ProvideSuitabilityTypeDescriptionFactory;
    }

    private static String ColorUtils(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(AcquisitionFlowModule.ColorUtils(customerCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (String) objIsEnabledMessage;
        }
        int i4 = 85 / 0;
        return (String) objIsEnabledMessage;
    }
}
