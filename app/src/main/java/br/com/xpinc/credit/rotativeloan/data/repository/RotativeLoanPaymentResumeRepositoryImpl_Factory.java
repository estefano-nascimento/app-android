package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentResumeMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentResumeRepositoryImpl_Factory implements Factory<RotativeLoanPaymentResumeRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<RotativeLoanPaymentResumeMapper> ColorUtils;
    private final Provider<RotativeLoanApi> FlutterError;
    private final Provider<RotativeLoanPaymentFeedbackMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanPaymentResumeRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanPaymentResumeMapper> provider2, Provider<RotativeLoanPaymentFeedbackMapper> provider3) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private RotativeLoanPaymentResumeRepositoryImpl FlutterError() {
        int i = 2 % 2;
        RotativeLoanPaymentResumeRepositoryImpl rotativeLoanPaymentResumeRepositoryImpl = new RotativeLoanPaymentResumeRepositoryImpl(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentResumeRepositoryImpl;
        }
        throw null;
    }

    public static RotativeLoanPaymentResumeRepositoryImpl_Factory ColorUtils(Provider<RotativeLoanApi> provider, Provider<RotativeLoanPaymentResumeMapper> provider2, Provider<RotativeLoanPaymentFeedbackMapper> provider3) {
        int i = 2 % 2;
        RotativeLoanPaymentResumeRepositoryImpl_Factory rotativeLoanPaymentResumeRepositoryImpl_Factory = new RotativeLoanPaymentResumeRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentResumeRepositoryImpl_Factory;
    }
}
