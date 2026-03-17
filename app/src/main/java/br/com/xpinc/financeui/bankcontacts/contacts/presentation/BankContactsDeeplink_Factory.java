package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactsDeeplink_Factory implements Factory<BankContactsDeeplink> {
    private static final BankContactsDeeplink_Factory ColorUtils = new BankContactsDeeplink_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 115;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 64 / 0;
        }
    }

    private static BankContactsDeeplink IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BankContactsDeeplink bankContactsDeeplink = new BankContactsDeeplink();
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankContactsDeeplink;
    }

    public static BankContactsDeeplink_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        BankContactsDeeplink_Factory bankContactsDeeplink_Factory = ColorUtils;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bankContactsDeeplink_Factory;
    }
}
