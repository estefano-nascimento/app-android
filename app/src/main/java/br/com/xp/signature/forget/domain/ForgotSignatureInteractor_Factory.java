package br.com.xp.signature.forget.domain;

import br.com.xp.signature.forget.domain.ForgotSignatureContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ForgotSignatureInteractor_Factory implements Factory<ForgotSignatureInteractor> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfig> ColorUtils;
    private final Provider<ForgotSignatureContract.IRepository> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ForgotSignatureInteractor forgotSignatureInteractorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return forgotSignatureInteractorColorUtilsCompanion;
    }

    private ForgotSignatureInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        ForgotSignatureInteractor forgotSignatureInteractor = new ForgotSignatureInteractor(this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return forgotSignatureInteractor;
        }
        throw null;
    }
}
