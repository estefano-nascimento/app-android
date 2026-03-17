package br.com.xp.signature.modal.domain;

import br.com.xp.signature.modal.domain.SignatureContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SignatureInteractor_Factory implements Factory<SignatureInteractor> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<RemoteConfig> IsEnabledMessage;
    private final Provider<SignatureContract.IRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private SignatureInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SignatureInteractor signatureInteractor = new SignatureInteractor(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return signatureInteractor;
    }
}
