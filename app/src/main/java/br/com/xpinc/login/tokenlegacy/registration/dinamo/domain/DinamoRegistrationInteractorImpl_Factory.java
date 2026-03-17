package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.core.domain.XpClientAuthorizationCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DinamoRegistrationInteractorImpl_Factory implements Factory<DinamoRegistrationInteractorImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DinamoRegistrationRepository> ColorUtils;
    private final Provider<XpClientAuthorizationCache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImplIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return dinamoRegistrationInteractorImplIsEnabledMessage;
    }

    private DinamoRegistrationInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl = new DinamoRegistrationInteractorImpl(this.ColorUtils.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return dinamoRegistrationInteractorImpl;
    }
}
