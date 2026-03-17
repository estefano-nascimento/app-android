package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationTermsMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationTermsRepositoryImpl_Factory implements Factory<RotativeLoanActivationTermsRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<RotativeLoanApi> ColorUtilsCompanion;
    private final Provider<RotativeLoanActivationTermsMapper> IsEnabledMessage;
    private final Provider<RotativeLoanActivationFeedbackMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationTermsRepositoryImpl rotativeLoanActivationTermsRepositoryImplIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return rotativeLoanActivationTermsRepositoryImplIsEnabledMessage;
    }

    private RotativeLoanActivationTermsRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanActivationTermsMapper> provider2, Provider<RotativeLoanActivationFeedbackMapper> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private RotativeLoanActivationTermsRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        RotativeLoanActivationTermsRepositoryImpl rotativeLoanActivationTermsRepositoryImpl = new RotativeLoanActivationTermsRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationTermsRepositoryImpl;
    }

    public static RotativeLoanActivationTermsRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<RotativeLoanApi> provider, Provider<RotativeLoanActivationTermsMapper> provider2, Provider<RotativeLoanActivationFeedbackMapper> provider3) {
        int i = 2 % 2;
        RotativeLoanActivationTermsRepositoryImpl_Factory rotativeLoanActivationTermsRepositoryImpl_Factory = new RotativeLoanActivationTermsRepositoryImpl_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationTermsRepositoryImpl_Factory;
    }
}
