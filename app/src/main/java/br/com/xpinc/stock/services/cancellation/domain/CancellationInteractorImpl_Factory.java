package br.com.xpinc.stock.services.cancellation.domain;

import br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractor;
import br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.cancellation.data.CancellationRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationInteractorImpl_Factory implements Factory<CancellationInteractorImpl> {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    private final Provider<CancellationRepository> ColorUtilsCompanion;
    private final Provider<AntifraudInteractor> FlutterError;
    private final Provider<RemoteConfigRepository> IsEnabledMessage;
    private final Provider<OtpProviderInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CancellationInteractorImpl cancellationInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 21;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return cancellationInteractorImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private CancellationInteractorImpl_Factory(Provider<CancellationRepository> provider, Provider<OtpProviderInteractor> provider2, Provider<AntifraudInteractor> provider3, Provider<RemoteConfigRepository> provider4) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
    }

    private CancellationInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        CancellationInteractorImpl cancellationInteractorImpl = new CancellationInteractorImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = Messages_gKt + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return cancellationInteractorImpl;
    }

    public static CancellationInteractorImpl_Factory ColorUtils(Provider<CancellationRepository> provider, Provider<OtpProviderInteractor> provider2, Provider<AntifraudInteractor> provider3, Provider<RemoteConfigRepository> provider4) {
        int i = 2 % 2;
        CancellationInteractorImpl_Factory cancellationInteractorImpl_Factory = new CancellationInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtils + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return cancellationInteractorImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
