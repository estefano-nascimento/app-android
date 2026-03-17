package br.com.xpinc.mobile.commons.flutter.facade.bearer;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class BearerTokenChannelImpl_Factory implements Factory<BearerTokenChannelImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<BearerProviderSession> bearerProviderSessionProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            get();
            throw null;
        }
        BearerTokenChannelImpl bearerTokenChannelImpl = get();
        int i3 = FlutterError + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return bearerTokenChannelImpl;
    }

    public BearerTokenChannelImpl_Factory(Provider<BearerProviderSession> provider) {
        this.bearerProviderSessionProvider = provider;
    }

    @Override // javax.inject.Provider
    public final BearerTokenChannelImpl get() {
        int i = 2 % 2;
        BearerTokenChannelImpl bearerTokenChannelImpl = new BearerTokenChannelImpl(this.bearerProviderSessionProvider.get());
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bearerTokenChannelImpl;
    }

    public static BearerTokenChannelImpl_Factory create(Provider<BearerProviderSession> provider) {
        int i = 2 % 2;
        BearerTokenChannelImpl_Factory bearerTokenChannelImpl_Factory = new BearerTokenChannelImpl_Factory(provider);
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
        return bearerTokenChannelImpl_Factory;
    }

    public static BearerTokenChannelImpl newInstance(BearerProviderSession bearerProviderSession) {
        int i = 2 % 2;
        BearerTokenChannelImpl bearerTokenChannelImpl = new BearerTokenChannelImpl(bearerProviderSession);
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return bearerTokenChannelImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
