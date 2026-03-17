package br.com.xp.productoperations.acquisition.di;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.google.crypto.tink.jwt.JwtHmacParameters;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_ProvideIsBetaUserFlagFactory implements Factory<Boolean> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CustomerCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return boolFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolValueOf = Boolean.valueOf(FlutterError(this.IsEnabledMessage.get()));
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static boolean FlutterError(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = JwtHmacParameters.Builder.ColorUtils();
        boolean zBooleanValue = ((Boolean) AcquisitionFlowModule.ColorUtilsCompanion(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1429571453, iColorUtils, JwtHmacParameters.Builder.ColorUtils(), new Object[]{customerCache}, -1429571452)).booleanValue();
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }
}
