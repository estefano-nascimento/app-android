package br.com.xp.main.v2.main.dashboard.presentation;

import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment_MembersInjector;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class HomeFlutterFragment_MembersInjector implements MembersInjector<HomeFlutterFragment> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<FlutterChannelConfigurationManager> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((HomeFlutterFragment) obj);
        int i4 = ColorUtilsCompanion + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils(HomeFlutterFragment homeFlutterFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CommonsFlutterFragment_MembersInjector.injectAndroidInjector(homeFlutterFragment, this.FlutterError.get());
        CommonsFlutterFragment_MembersInjector.injectReporter(homeFlutterFragment, this.IsEnabledMessage.get());
        CommonsFlutterFragment_MembersInjector.injectFlutterChannelConfigurationManager(homeFlutterFragment, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
