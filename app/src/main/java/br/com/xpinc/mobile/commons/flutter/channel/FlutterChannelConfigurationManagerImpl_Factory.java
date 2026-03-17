package br.com.xpinc.mobile.commons.flutter.channel;

import br.com.xpinc.mobile.facade.BaseChannel;
import br.com.xpinc.mobile.facade.BaseEventChannel;
import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class FlutterChannelConfigurationManagerImpl_Factory implements Factory<FlutterChannelConfigurationManagerImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Map<Class<? extends BaseChannel>, Provider<BaseChannel>>> channelsMapProvider;
    private final Provider<Map<Class<? extends BaseEventChannel>, Provider<BaseEventChannel>>> eventChannelsMapProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return get();
        }
        get();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FlutterChannelConfigurationManagerImpl_Factory(Provider<Map<Class<? extends BaseChannel>, Provider<BaseChannel>>> provider, Provider<Map<Class<? extends BaseEventChannel>, Provider<BaseEventChannel>>> provider2) {
        this.channelsMapProvider = provider;
        this.eventChannelsMapProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final FlutterChannelConfigurationManagerImpl get() {
        int i = 2 % 2;
        FlutterChannelConfigurationManagerImpl flutterChannelConfigurationManagerImpl = new FlutterChannelConfigurationManagerImpl(this.channelsMapProvider.get(), this.eventChannelsMapProvider.get());
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return flutterChannelConfigurationManagerImpl;
    }

    public static FlutterChannelConfigurationManagerImpl_Factory create(Provider<Map<Class<? extends BaseChannel>, Provider<BaseChannel>>> provider, Provider<Map<Class<? extends BaseEventChannel>, Provider<BaseEventChannel>>> provider2) {
        int i = 2 % 2;
        FlutterChannelConfigurationManagerImpl_Factory flutterChannelConfigurationManagerImpl_Factory = new FlutterChannelConfigurationManagerImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return flutterChannelConfigurationManagerImpl_Factory;
    }

    public static FlutterChannelConfigurationManagerImpl newInstance(Map<Class<? extends BaseChannel>, Provider<BaseChannel>> map, Map<Class<? extends BaseEventChannel>, Provider<BaseEventChannel>> map2) {
        int i = 2 % 2;
        FlutterChannelConfigurationManagerImpl flutterChannelConfigurationManagerImpl = new FlutterChannelConfigurationManagerImpl(map, map2);
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return flutterChannelConfigurationManagerImpl;
        }
        throw null;
    }
}
