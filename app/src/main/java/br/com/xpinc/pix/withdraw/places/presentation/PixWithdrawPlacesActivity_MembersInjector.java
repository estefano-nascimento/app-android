package br.com.xpinc.pix.withdraw.places.presentation;

import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlacesActivity_MembersInjector implements MembersInjector<PixWithdrawPlacesActivity> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static void IsEnabledMessage(PixWithdrawPlacesActivity pixWithdrawPlacesActivity, Navigator navigator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        pixWithdrawPlacesActivity.navigator = navigator;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
