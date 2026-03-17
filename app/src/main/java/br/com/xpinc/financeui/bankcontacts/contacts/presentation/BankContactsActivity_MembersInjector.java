package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsActivity_MembersInjector implements MembersInjector<BankContactsActivity> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static void FlutterError(BankContactsActivity bankContactsActivity, Navigator navigator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        bankContactsActivity.navigator = navigator;
        int i4 = ColorUtils + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessageCompanion(BankContactsActivity bankContactsActivity, IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        bankContactsActivity.pixIntentHandler = iPixIntentHandler;
        int i4 = ColorUtils + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void ColorUtilsCompanion(BankContactsActivity bankContactsActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        bankContactsActivity.flutterCrossingManager = flutterCrossingManager;
        int i4 = ColorUtils + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
