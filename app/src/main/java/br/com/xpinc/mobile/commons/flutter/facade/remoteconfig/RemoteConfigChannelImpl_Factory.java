package br.com.xpinc.mobile.commons.flutter.facade.remoteconfig;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteConfigChannelImpl_Factory implements Factory<RemoteConfigChannelImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> remoteConfigProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            get();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RemoteConfigChannelImpl remoteConfigChannelImpl = get();
        int i3 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 16 / 0;
        }
        return remoteConfigChannelImpl;
    }

    public RemoteConfigChannelImpl_Factory(Provider<RemoteConfig> provider) {
        this.remoteConfigProvider = provider;
    }

    @Override // javax.inject.Provider
    public final RemoteConfigChannelImpl get() {
        int i = 2 % 2;
        RemoteConfigChannelImpl remoteConfigChannelImpl = new RemoteConfigChannelImpl(this.remoteConfigProvider.get());
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return remoteConfigChannelImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static RemoteConfigChannelImpl_Factory create(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        RemoteConfigChannelImpl_Factory remoteConfigChannelImpl_Factory = new RemoteConfigChannelImpl_Factory(provider);
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 88 / 0;
        }
        return remoteConfigChannelImpl_Factory;
    }

    public static RemoteConfigChannelImpl newInstance(RemoteConfig remoteConfig) {
        int i = 2 % 2;
        RemoteConfigChannelImpl remoteConfigChannelImpl = new RemoteConfigChannelImpl(remoteConfig);
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return remoteConfigChannelImpl;
    }
}
