package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountHomeFragment_MembersInjector implements MembersInjector<DigitalAccountHomeFragment> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public static void ColorUtils(DigitalAccountHomeFragment digitalAccountHomeFragment, IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.pixHandler = iPixIntentHandler;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtils(DigitalAccountHomeFragment digitalAccountHomeFragment, Navigator navigator) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.navigator = navigator;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
    }

    public static void ColorUtils(DigitalAccountHomeFragment digitalAccountHomeFragment, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountHomeFragment.flutterCrossingManager = flutterCrossingManager;
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
