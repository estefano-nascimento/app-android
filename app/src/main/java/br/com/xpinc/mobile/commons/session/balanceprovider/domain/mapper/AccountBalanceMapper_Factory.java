package br.com.xpinc.mobile.commons.session.balanceprovider.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class AccountBalanceMapper_Factory implements Factory<AccountBalanceMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final AccountBalanceMapper_Factory FlutterError = new AccountBalanceMapper_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AccountBalanceMapper accountBalanceMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return accountBalanceMapperIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtils + 59;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static AccountBalanceMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AccountBalanceMapper accountBalanceMapper = new AccountBalanceMapper();
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return accountBalanceMapper;
    }

    public static AccountBalanceMapper_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AccountBalanceMapper_Factory accountBalanceMapper_Factory = FlutterError;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return accountBalanceMapper_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
