package br.com.xpinc.stock.services.cancellation.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationRepositoryImpl_Factory implements Factory<CancellationRepositoryImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<CancellationService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CancellationRepositoryImpl cancellationRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return cancellationRepositoryImplIsEnabledMessageCompanion;
    }

    private CancellationRepositoryImpl_Factory(Provider<CancellationService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private CancellationRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        CancellationRepositoryImpl cancellationRepositoryImpl = new CancellationRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 10 / 0;
        }
        return cancellationRepositoryImpl;
    }

    public static CancellationRepositoryImpl_Factory ColorUtils(Provider<CancellationService> provider) {
        int i = 2 % 2;
        CancellationRepositoryImpl_Factory cancellationRepositoryImpl_Factory = new CancellationRepositoryImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return cancellationRepositoryImpl_Factory;
    }
}
