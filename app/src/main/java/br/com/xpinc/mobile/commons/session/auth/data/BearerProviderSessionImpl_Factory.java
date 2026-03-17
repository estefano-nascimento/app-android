package br.com.xpinc.mobile.commons.session.auth.data;

import br.com.xpinc.mobile.commons.preference.SecureStorage;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class BearerProviderSessionImpl_Factory implements Factory<BearerProviderSessionImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<SecureStorage> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BearerProviderSessionImpl_Factory(Provider<SecureStorage> provider) {
        this.IsEnabledMessage = provider;
    }

    private BearerProviderSessionImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BearerProviderSessionImpl bearerProviderSessionImpl = new BearerProviderSessionImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return bearerProviderSessionImpl;
        }
        throw null;
    }

    public static BearerProviderSessionImpl_Factory ColorUtilsCompanion(Provider<SecureStorage> provider) {
        int i = 2 % 2;
        BearerProviderSessionImpl_Factory bearerProviderSessionImpl_Factory = new BearerProviderSessionImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return bearerProviderSessionImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
