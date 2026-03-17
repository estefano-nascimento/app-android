package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsHomeMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsHomeRepositoryImpl_Factory implements Factory<RotativeLoanContractsHomeRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<RotativeLoanApi> IsEnabledMessage;
    private final Provider<RotativeLoanContractsHomeMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RotativeLoanContractsHomeRepositoryImpl rotativeLoanContractsHomeRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanContractsHomeRepositoryImplIsEnabledMessageCompanion;
    }

    private RotativeLoanContractsHomeRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanContractsHomeMapper> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private RotativeLoanContractsHomeRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RotativeLoanContractsHomeRepositoryImpl rotativeLoanContractsHomeRepositoryImpl = new RotativeLoanContractsHomeRepositoryImpl(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsHomeRepositoryImpl;
    }

    public static RotativeLoanContractsHomeRepositoryImpl_Factory ColorUtils(Provider<RotativeLoanApi> provider, Provider<RotativeLoanContractsHomeMapper> provider2) {
        int i = 2 % 2;
        RotativeLoanContractsHomeRepositoryImpl_Factory rotativeLoanContractsHomeRepositoryImpl_Factory = new RotativeLoanContractsHomeRepositoryImpl_Factory(provider, provider2);
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsHomeRepositoryImpl_Factory;
    }
}
