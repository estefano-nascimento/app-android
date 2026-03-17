package br.com.xpinc.pix.pix_charge.nokeys.presentation;

import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeEmptyKeysErrorActivity_MembersInjector implements MembersInjector<PixChargeEmptyKeysErrorActivity> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static void IsEnabledMessageCompanion(PixChargeEmptyKeysErrorActivity pixChargeEmptyKeysErrorActivity, IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        pixChargeEmptyKeysErrorActivity.handler = iPixIntentHandler;
        if (i3 == 0) {
            throw null;
        }
    }
}
