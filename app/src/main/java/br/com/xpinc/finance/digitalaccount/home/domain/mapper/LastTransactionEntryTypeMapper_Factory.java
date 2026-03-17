package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class LastTransactionEntryTypeMapper_Factory implements Factory<LastTransactionEntryTypeMapper> {
    private static int ColorUtils = 1;
    private static final LastTransactionEntryTypeMapper_Factory ColorUtilsCompanion = new LastTransactionEntryTypeMapper_Factory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionEntryTypeMapper lastTransactionEntryTypeMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return lastTransactionEntryTypeMapperIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessage + 105;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static LastTransactionEntryTypeMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        LastTransactionEntryTypeMapper lastTransactionEntryTypeMapper = new LastTransactionEntryTypeMapper();
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return lastTransactionEntryTypeMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static LastTransactionEntryTypeMapper_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        LastTransactionEntryTypeMapper_Factory lastTransactionEntryTypeMapper_Factory = ColorUtilsCompanion;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return lastTransactionEntryTypeMapper_Factory;
        }
        throw null;
    }
}
