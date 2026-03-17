package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanHomeMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanHomeRepositoryImpl_Factory implements Factory<RotativeLoanHomeRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<RotativeLoanApi> ColorUtilsCompanion;
    private final Provider<RotativeLoanHomeMapper> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeRepositoryImpl rotativeLoanHomeRepositoryImplFlutterError = FlutterError();
        int i4 = FlutterError + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeRepositoryImplFlutterError;
    }

    private RotativeLoanHomeRepositoryImpl_Factory(Provider<RotativeLoanApi> provider, Provider<RotativeLoanHomeMapper> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private RotativeLoanHomeRepositoryImpl FlutterError() {
        int i = 2 % 2;
        RotativeLoanHomeRepositoryImpl rotativeLoanHomeRepositoryImpl = new RotativeLoanHomeRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanHomeRepositoryImpl;
    }

    public static RotativeLoanHomeRepositoryImpl_Factory ColorUtils(Provider<RotativeLoanApi> provider, Provider<RotativeLoanHomeMapper> provider2) {
        int i = 2 % 2;
        RotativeLoanHomeRepositoryImpl_Factory rotativeLoanHomeRepositoryImpl_Factory = new RotativeLoanHomeRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanHomeRepositoryImpl_Factory;
        }
        throw null;
    }
}
