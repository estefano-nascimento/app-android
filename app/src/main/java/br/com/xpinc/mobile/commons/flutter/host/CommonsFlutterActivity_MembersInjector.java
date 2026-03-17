package br.com.xpinc.mobile.commons.flutter.host;

import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonsFlutterActivity_MembersInjector implements MembersInjector<CommonsFlutterActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<FlutterChannelConfigurationManager> channelConfigurationManagerProvider;
    private final Provider<IReporter> reporterProvider;
    private final Provider<SecurityScreenCachingConfig> securityScreenCachingConfigProvider;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((CommonsFlutterActivity) obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public CommonsFlutterActivity_MembersInjector(Provider<FlutterChannelConfigurationManager> provider, Provider<DispatchingAndroidInjector<Object>> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IReporter> provider4) {
        this.channelConfigurationManagerProvider = provider;
        this.androidInjectorProvider = provider2;
        this.securityScreenCachingConfigProvider = provider3;
        this.reporterProvider = provider4;
    }

    public static MembersInjector<CommonsFlutterActivity> create(Provider<FlutterChannelConfigurationManager> provider, Provider<DispatchingAndroidInjector<Object>> provider2, Provider<SecurityScreenCachingConfig> provider3, Provider<IReporter> provider4) {
        int i = 2 % 2;
        CommonsFlutterActivity_MembersInjector commonsFlutterActivity_MembersInjector = new CommonsFlutterActivity_MembersInjector(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return commonsFlutterActivity_MembersInjector;
    }

    public final void injectMembers(CommonsFlutterActivity commonsFlutterActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        injectChannelConfigurationManager(commonsFlutterActivity, this.channelConfigurationManagerProvider.get());
        injectAndroidInjector(commonsFlutterActivity, this.androidInjectorProvider.get());
        injectSecurityScreenCachingConfig(commonsFlutterActivity, this.securityScreenCachingConfigProvider.get());
        injectReporter(commonsFlutterActivity, this.reporterProvider.get());
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void injectChannelConfigurationManager(CommonsFlutterActivity commonsFlutterActivity, FlutterChannelConfigurationManager flutterChannelConfigurationManager) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterActivity.channelConfigurationManager = flutterChannelConfigurationManager;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void injectAndroidInjector(CommonsFlutterActivity commonsFlutterActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterActivity.androidInjector = dispatchingAndroidInjector;
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void injectSecurityScreenCachingConfig(CommonsFlutterActivity commonsFlutterActivity, SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterActivity.securityScreenCachingConfig = securityScreenCachingConfig;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void injectReporter(CommonsFlutterActivity commonsFlutterActivity, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterActivity.reporter = iReporter;
        int i4 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
