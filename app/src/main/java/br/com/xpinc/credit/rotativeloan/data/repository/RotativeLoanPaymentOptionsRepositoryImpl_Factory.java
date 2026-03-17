package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentOptionsMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentOptionsRepositoryImpl_Factory implements Factory<RotativeLoanPaymentOptionsRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RotativeLoanApi> FlutterError;
    private final Provider<RotativeLoanPaymentOptionsMapper> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsRepositoryImpl rotativeLoanPaymentOptionsRepositoryImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanPaymentOptionsRepositoryImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanPaymentOptionsRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanPaymentOptionsMapper> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
    }

    private RotativeLoanPaymentOptionsRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsRepositoryImpl rotativeLoanPaymentOptionsRepositoryImpl = new RotativeLoanPaymentOptionsRepositoryImpl(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentOptionsRepositoryImpl;
    }

    public static RotativeLoanPaymentOptionsRepositoryImpl_Factory ColorUtils(Provider<RotativeLoanApi> provider, Provider<RotativeLoanPaymentOptionsMapper> provider2) {
        int i = 2 % 2;
        RotativeLoanPaymentOptionsRepositoryImpl_Factory rotativeLoanPaymentOptionsRepositoryImpl_Factory = new RotativeLoanPaymentOptionsRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 66 / 0;
        }
        return rotativeLoanPaymentOptionsRepositoryImpl_Factory;
    }
}
