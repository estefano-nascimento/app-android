package br.com.xpinc.financeui.bankcontacts.contacts.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class BankAccountMapper_Factory implements Factory<BankAccountMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final BankAccountMapper_Factory IsEnabledMessageCompanion = new BankAccountMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BankAccountMapper bankAccountMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bankAccountMapperIsEnabledMessage;
    }

    static {
        int i = ColorUtilsCompanion + 21;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static BankAccountMapper IsEnabledMessage() {
        int i = 2 % 2;
        BankAccountMapper bankAccountMapper = new BankAccountMapper();
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankAccountMapper;
    }

    public static BankAccountMapper_Factory FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        BankAccountMapper_Factory bankAccountMapper_Factory = IsEnabledMessageCompanion;
        int i4 = i3 + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bankAccountMapper_Factory;
    }
}
