package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentPartialMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentPartialRepositoryImpl_Factory implements Factory<RotativeLoanPaymentPartialRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<RotativeLoanPaymentPartialMapper> ColorUtils;
    private final Provider<RotativeLoanApi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentPartialRepositoryImpl rotativeLoanPaymentPartialRepositoryImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return rotativeLoanPaymentPartialRepositoryImplColorUtils;
    }

    private RotativeLoanPaymentPartialRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanPaymentPartialMapper> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
    }

    private RotativeLoanPaymentPartialRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        RotativeLoanPaymentPartialRepositoryImpl rotativeLoanPaymentPartialRepositoryImpl = new RotativeLoanPaymentPartialRepositoryImpl(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentPartialRepositoryImpl;
    }

    public static RotativeLoanPaymentPartialRepositoryImpl_Factory ColorUtilsCompanion(Provider<RotativeLoanApi> provider, Provider<RotativeLoanPaymentPartialMapper> provider2) {
        int i = 2 % 2;
        RotativeLoanPaymentPartialRepositoryImpl_Factory rotativeLoanPaymentPartialRepositoryImpl_Factory = new RotativeLoanPaymentPartialRepositoryImpl_Factory(provider, provider2);
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentPartialRepositoryImpl_Factory;
    }
}
