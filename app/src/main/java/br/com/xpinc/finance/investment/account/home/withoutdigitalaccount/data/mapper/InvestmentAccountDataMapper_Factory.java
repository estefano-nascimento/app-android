package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountDataMapper_Factory implements Factory<InvestmentAccountDataMapper> {
    private static int ColorUtils = 1;
    private static final InvestmentAccountDataMapper_Factory ColorUtilsCompanion = new InvestmentAccountDataMapper_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 85;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static InvestmentAccountDataMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentAccountDataMapper investmentAccountDataMapper = new InvestmentAccountDataMapper();
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountDataMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountDataMapper_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InvestmentAccountDataMapper_Factory investmentAccountDataMapper_Factory = ColorUtilsCompanion;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return investmentAccountDataMapper_Factory;
        }
        throw null;
    }
}
