package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementFragment_MembersInjector implements MembersInjector<DigitalAccountAdvertisementFragment> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public static void IsEnabledMessageCompanion(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, Navigator navigator) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        digitalAccountAdvertisementFragment.navigator = navigator;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void IsEnabledMessageCompanion(DigitalAccountAdvertisementFragment digitalAccountAdvertisementFragment, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        digitalAccountAdvertisementFragment.runningAppStrategy = iRunningAppStrategy;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
