package br.com.xpinc.finance.transference.ted.presentation;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountActivity_MembersInjector implements MembersInjector<TransferenceUsingAgencyAndAccountActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static void ColorUtils(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        transferenceUsingAgencyAndAccountActivity.flutterCrossingManager = flutterCrossingManager;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
