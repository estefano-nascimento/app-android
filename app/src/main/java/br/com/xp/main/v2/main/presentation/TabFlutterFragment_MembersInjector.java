package br.com.xp.main.v2.main.presentation;

import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment_MembersInjector;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TabFlutterFragment_MembersInjector implements MembersInjector<TabFlutterFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<FlutterChannelConfigurationManager> ColorUtils;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage((TabFlutterFragment) obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = FlutterError + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessage(TabFlutterFragment tabFlutterFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CommonsFlutterFragment_MembersInjector.injectAndroidInjector(tabFlutterFragment, this.IsEnabledMessageCompanion.get());
        CommonsFlutterFragment_MembersInjector.injectReporter(tabFlutterFragment, this.IsEnabledMessage.get());
        CommonsFlutterFragment_MembersInjector.injectFlutterChannelConfigurationManager(tabFlutterFragment, this.ColorUtils.get());
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
