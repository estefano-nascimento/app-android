package br.com.xp.productoperations.flow.digitalaccount.domain;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountInteractorImpl_Factory implements Factory<DigitalAccountInteractorImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DigitalAccountInteractorImpl_Factory(Provider<RemoteConfig> provider) {
        this.IsEnabledMessage = provider;
    }

    private DigitalAccountInteractorImpl FlutterError() {
        int i = 2 % 2;
        DigitalAccountInteractorImpl digitalAccountInteractorImpl = new DigitalAccountInteractorImpl(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return digitalAccountInteractorImpl;
    }

    public static DigitalAccountInteractorImpl_Factory ColorUtils(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        DigitalAccountInteractorImpl_Factory digitalAccountInteractorImpl_Factory = new DigitalAccountInteractorImpl_Factory(provider);
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountInteractorImpl_Factory;
    }
}
