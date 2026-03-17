package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsDetailsRepositoryImpl_Factory implements Factory<RotativeLoanContractsDetailsRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<RotativeLoanContractsDetailsMapper> IsEnabledMessage;
    private final Provider<RotativeLoanApi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsDetailsRepositoryImpl rotativeLoanContractsDetailsRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanContractsDetailsRepositoryImplIsEnabledMessage;
        }
        throw null;
    }

    private RotativeLoanContractsDetailsRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanContractsDetailsMapper> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private RotativeLoanContractsDetailsRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        RotativeLoanContractsDetailsRepositoryImpl rotativeLoanContractsDetailsRepositoryImpl = new RotativeLoanContractsDetailsRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsRepositoryImpl;
    }

    public static RotativeLoanContractsDetailsRepositoryImpl_Factory ColorUtils(Provider<RotativeLoanApi> provider, Provider<RotativeLoanContractsDetailsMapper> provider2) {
        int i = 2 % 2;
        RotativeLoanContractsDetailsRepositoryImpl_Factory rotativeLoanContractsDetailsRepositoryImpl_Factory = new RotativeLoanContractsDetailsRepositoryImpl_Factory(provider, provider2);
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsRepositoryImpl_Factory;
    }
}
