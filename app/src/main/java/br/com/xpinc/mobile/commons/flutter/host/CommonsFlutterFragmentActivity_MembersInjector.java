package br.com.xpinc.mobile.commons.flutter.host;

import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonsFlutterFragmentActivity_MembersInjector implements MembersInjector<CommonsFlutterFragmentActivity> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<FlutterChannelConfigurationManager> channelConfigurationManagerProvider;
    private final Provider<CustomerCache> customerCacheProvider;
    private final Provider<IDeeplinkCache> deeplinkCacheProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;
    private final Provider<SecurityScreenCachingConfig> securityScreenCachingConfigProvider;

    public final /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((CommonsFlutterFragmentActivity) obj);
        int i4 = FlutterError + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public CommonsFlutterFragmentActivity_MembersInjector(Provider<FlutterChannelConfigurationManager> provider, Provider<DispatchingAndroidInjector<Object>> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IDeeplinkCache> provider4, Provider<CustomerCache> provider5, Provider<RemoteConfig> provider6) {
        this.channelConfigurationManagerProvider = provider;
        this.androidInjectorProvider = provider2;
        this.securityScreenCachingConfigProvider = provider3;
        this.deeplinkCacheProvider = provider4;
        this.customerCacheProvider = provider5;
        this.remoteConfigProvider = provider6;
    }

    public static MembersInjector<CommonsFlutterFragmentActivity> create(Provider<FlutterChannelConfigurationManager> provider, Provider<DispatchingAndroidInjector<Object>> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IDeeplinkCache> provider4, Provider<CustomerCache> provider5, Provider<RemoteConfig> provider6) {
        int i = 2 % 2;
        CommonsFlutterFragmentActivity_MembersInjector commonsFlutterFragmentActivity_MembersInjector = new CommonsFlutterFragmentActivity_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
        }
        return commonsFlutterFragmentActivity_MembersInjector;
    }

    public final void injectMembers(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        injectChannelConfigurationManager(commonsFlutterFragmentActivity, this.channelConfigurationManagerProvider.get());
        injectAndroidInjector(commonsFlutterFragmentActivity, this.androidInjectorProvider.get());
        injectSecurityScreenCachingConfig(commonsFlutterFragmentActivity, this.securityScreenCachingConfigProvider.get());
        injectDeeplinkCache(commonsFlutterFragmentActivity, this.deeplinkCacheProvider.get());
        injectCustomerCache(commonsFlutterFragmentActivity, this.customerCacheProvider.get());
        injectRemoteConfig(commonsFlutterFragmentActivity, this.remoteConfigProvider.get());
        int i4 = IsEnabledMessage + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void injectChannelConfigurationManager(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, FlutterChannelConfigurationManager flutterChannelConfigurationManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        commonsFlutterFragmentActivity.channelConfigurationManager = flutterChannelConfigurationManager;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static void injectAndroidInjector(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterFragmentActivity.androidInjector = dispatchingAndroidInjector;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void injectSecurityScreenCachingConfig(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterFragmentActivity.securityScreenCachingConfig = securityScreenCachingConfig;
        int i4 = IsEnabledMessage + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }

    public static void injectDeeplinkCache(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, IDeeplinkCache iDeeplinkCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterFragmentActivity.deeplinkCache = iDeeplinkCache;
        int i4 = IsEnabledMessage + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
    }

    public static void injectCustomerCache(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterFragmentActivity.customerCache = customerCache;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void injectRemoteConfig(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterFragmentActivity.remoteConfig = remoteConfig;
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        int i5 = IsEnabledMessage + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }
}
