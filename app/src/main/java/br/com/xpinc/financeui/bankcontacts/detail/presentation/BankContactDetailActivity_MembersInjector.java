package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactDetailActivity_MembersInjector implements MembersInjector<BankContactDetailActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static void IsEnabledMessageCompanion(BankContactDetailActivity bankContactDetailActivity, Navigator navigator) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        bankContactDetailActivity.navigator = navigator;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static void ColorUtilsCompanion(BankContactDetailActivity bankContactDetailActivity, IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        bankContactDetailActivity.handler = iPixIntentHandler;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
