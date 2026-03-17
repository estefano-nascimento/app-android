package br.com.xp.productoperations.success.deflector.domain;

import br.com.xp.productoperations.success.deflector.data.SuccessDeflectorRepository;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SuccessDeflectorInteractorImpl_Factory implements Factory<SuccessDeflectorInteractorImpl> {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<SuccessDeflectorRepository> ColorUtilsCompanion;
    private final Provider<FirebaseRemoteConfig> FlutterError;
    private final Provider<SuccessDeflectorMapper> IsEnabledMessage;
    private final Provider<SuccessViewInfo> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private SuccessDeflectorInteractorImpl_Factory(Provider<FirebaseRemoteConfig> provider, Provider<SuccessDeflectorRepository> provider2, Provider<SuccessDeflectorMapper> provider3, Provider<SuccessViewInfo> provider4) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.IsEnabledMessageCompanion = provider4;
    }

    private SuccessDeflectorInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SuccessDeflectorInteractorImpl successDeflectorInteractorImpl = new SuccessDeflectorInteractorImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return successDeflectorInteractorImpl;
    }

    public static SuccessDeflectorInteractorImpl_Factory FlutterError(Provider<FirebaseRemoteConfig> provider, Provider<SuccessDeflectorRepository> provider2, Provider<SuccessDeflectorMapper> provider3, Provider<SuccessViewInfo> provider4) {
        int i = 2 % 2;
        SuccessDeflectorInteractorImpl_Factory successDeflectorInteractorImpl_Factory = new SuccessDeflectorInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtils + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return successDeflectorInteractorImpl_Factory;
    }
}
