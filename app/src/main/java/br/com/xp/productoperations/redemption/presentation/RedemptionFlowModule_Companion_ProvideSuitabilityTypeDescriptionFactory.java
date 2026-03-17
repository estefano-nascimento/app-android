package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.redemption.presentation.RedemptionFlowModule;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowModule_Companion_ProvideSuitabilityTypeDescriptionFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final RedemptionFlowModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private static String ColorUtils(RedemptionFlowModule.Companion companion, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(customerCache), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = (String) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
