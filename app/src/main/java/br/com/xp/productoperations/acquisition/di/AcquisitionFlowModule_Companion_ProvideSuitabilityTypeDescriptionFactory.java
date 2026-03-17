package br.com.xp.productoperations.acquisition.di;

import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvideSuitabilityTypeDescriptionFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final AcquisitionFlowModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        }
        FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String FlutterError(AcquisitionFlowModule.Companion companion, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtils(customerCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
