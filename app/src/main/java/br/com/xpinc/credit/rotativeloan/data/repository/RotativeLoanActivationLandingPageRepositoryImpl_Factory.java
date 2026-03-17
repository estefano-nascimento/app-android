package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationLandingPageMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationLandingPageRepositoryImpl_Factory implements Factory<RotativeLoanActivationLandingPageRepositoryImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<RotativeLoanActivationLandingPageMapper> ColorUtilsCompanion;
    private final Provider<RotativeLoanApi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationLandingPageRepositoryImpl rotativeLoanActivationLandingPageRepositoryImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanActivationLandingPageRepositoryImplFlutterError;
    }

    private RotativeLoanActivationLandingPageRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanActivationLandingPageMapper> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private RotativeLoanActivationLandingPageRepositoryImpl FlutterError() {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageRepositoryImpl rotativeLoanActivationLandingPageRepositoryImpl = new RotativeLoanActivationLandingPageRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanActivationLandingPageRepositoryImpl;
        }
        throw null;
    }

    public static RotativeLoanActivationLandingPageRepositoryImpl_Factory IsEnabledMessage(Provider<RotativeLoanApi> provider, Provider<RotativeLoanActivationLandingPageMapper> provider2) {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageRepositoryImpl_Factory rotativeLoanActivationLandingPageRepositoryImpl_Factory = new RotativeLoanActivationLandingPageRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationLandingPageRepositoryImpl_Factory;
    }
}
