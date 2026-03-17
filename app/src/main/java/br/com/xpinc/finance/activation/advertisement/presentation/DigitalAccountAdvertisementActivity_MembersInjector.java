package br.com.xpinc.finance.activation.advertisement.presentation;

import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementActivity_MembersInjector implements MembersInjector<DigitalAccountAdvertisementActivity> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static void IsEnabledMessageCompanion(DigitalAccountAdvertisementActivity digitalAccountAdvertisementActivity, Navigator navigator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountAdvertisementActivity.navigator = navigator;
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
