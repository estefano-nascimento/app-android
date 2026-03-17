package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentEnablementMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanAutomaticPaymentRepositoryImpl_Factory implements Factory<RotativeLoanAutomaticPaymentRepositoryImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RotativeLoanAutomaticPaymentEnablementMapper> ColorUtils;
    private final Provider<RotativeLoanApi> ColorUtilsCompanion;
    private final Provider<RotativeLoanAutomaticPaymentMapper> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanAutomaticPaymentRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanAutomaticPaymentMapper> provider2, Provider<RotativeLoanAutomaticPaymentEnablementMapper> provider3) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
    }

    private RotativeLoanAutomaticPaymentRepositoryImpl FlutterError() {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentRepositoryImpl rotativeLoanAutomaticPaymentRepositoryImpl = new RotativeLoanAutomaticPaymentRepositoryImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanAutomaticPaymentRepositoryImpl;
    }

    public static RotativeLoanAutomaticPaymentRepositoryImpl_Factory ColorUtilsCompanion(Provider<RotativeLoanApi> provider, Provider<RotativeLoanAutomaticPaymentMapper> provider2, Provider<RotativeLoanAutomaticPaymentEnablementMapper> provider3) {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentRepositoryImpl_Factory rotativeLoanAutomaticPaymentRepositoryImpl_Factory = new RotativeLoanAutomaticPaymentRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanAutomaticPaymentRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
