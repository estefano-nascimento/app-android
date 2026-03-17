package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationReasonMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanDeactivationReasonRepositoryImpl_Factory implements Factory<RotativeLoanDeactivationReasonRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<RotativeLoanApi> ColorUtilsCompanion;
    private final Provider<RotativeLoanDeactivationFeedbackMapper> FlutterError;
    private final Provider<RotativeLoanDeactivationReasonMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanDeactivationReasonRepositoryImpl rotativeLoanDeactivationReasonRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanDeactivationReasonRepositoryImplIsEnabledMessage;
    }

    private RotativeLoanDeactivationReasonRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanDeactivationReasonMapper> provider2, Provider<RotativeLoanDeactivationFeedbackMapper> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
    }

    private RotativeLoanDeactivationReasonRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonRepositoryImpl rotativeLoanDeactivationReasonRepositoryImpl = new RotativeLoanDeactivationReasonRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanDeactivationReasonRepositoryImpl;
    }

    public static RotativeLoanDeactivationReasonRepositoryImpl_Factory ColorUtils(Provider<RotativeLoanApi> provider, Provider<RotativeLoanDeactivationReasonMapper> provider2, Provider<RotativeLoanDeactivationFeedbackMapper> provider3) {
        int i = 2 % 2;
        RotativeLoanDeactivationReasonRepositoryImpl_Factory rotativeLoanDeactivationReasonRepositoryImpl_Factory = new RotativeLoanDeactivationReasonRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return rotativeLoanDeactivationReasonRepositoryImpl_Factory;
    }
}
