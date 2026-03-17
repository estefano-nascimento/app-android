package br.com.xpinc.mobile.commons.flutter.host;

import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonsFlutterFragment_MembersInjector implements MembersInjector<CommonsFlutterFragment> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<DispatchingAndroidInjector<Object>> androidInjectorProvider;
    private final Provider<FlutterChannelConfigurationManager> flutterChannelConfigurationManagerProvider;
    private final Provider<IReporter> reporterProvider;

    public final /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        injectMembers((CommonsFlutterFragment) obj);
        int i4 = ColorUtils + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    public CommonsFlutterFragment_MembersInjector(Provider<DispatchingAndroidInjector<Object>> provider, Provider<IReporter> provider2, Provider<FlutterChannelConfigurationManager> provider3) {
        this.androidInjectorProvider = provider;
        this.reporterProvider = provider2;
        this.flutterChannelConfigurationManagerProvider = provider3;
    }

    public static MembersInjector<CommonsFlutterFragment> create(Provider<DispatchingAndroidInjector<Object>> provider, Provider<IReporter> provider2, Provider<FlutterChannelConfigurationManager> provider3) {
        int i = 2 % 2;
        CommonsFlutterFragment_MembersInjector commonsFlutterFragment_MembersInjector = new CommonsFlutterFragment_MembersInjector(provider, provider2, provider3);
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsFlutterFragment_MembersInjector;
        }
        throw null;
    }

    public final void injectMembers(CommonsFlutterFragment commonsFlutterFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        injectAndroidInjector(commonsFlutterFragment, this.androidInjectorProvider.get());
        injectReporter(commonsFlutterFragment, this.reporterProvider.get());
        injectFlutterChannelConfigurationManager(commonsFlutterFragment, this.flutterChannelConfigurationManagerProvider.get());
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void injectAndroidInjector(CommonsFlutterFragment commonsFlutterFragment, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        commonsFlutterFragment.androidInjector = dispatchingAndroidInjector;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static void injectReporter(CommonsFlutterFragment commonsFlutterFragment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterFragment.reporter = iReporter;
        int i4 = FlutterError + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 88 / 0;
        }
    }

    public static void injectFlutterChannelConfigurationManager(CommonsFlutterFragment commonsFlutterFragment, FlutterChannelConfigurationManager flutterChannelConfigurationManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        commonsFlutterFragment.flutterChannelConfigurationManager = flutterChannelConfigurationManager;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
