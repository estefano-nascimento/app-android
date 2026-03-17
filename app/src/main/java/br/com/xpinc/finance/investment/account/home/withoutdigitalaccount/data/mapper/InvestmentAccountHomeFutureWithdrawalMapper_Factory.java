package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeFutureWithdrawalMapper_Factory implements Factory<InvestmentAccountHomeFutureWithdrawalMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final InvestmentAccountHomeFutureWithdrawalMapper_Factory FlutterError = new InvestmentAccountHomeFutureWithdrawalMapper_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeFutureWithdrawalMapper investmentAccountHomeFutureWithdrawalMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountHomeFutureWithdrawalMapperColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static InvestmentAccountHomeFutureWithdrawalMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        InvestmentAccountHomeFutureWithdrawalMapper investmentAccountHomeFutureWithdrawalMapper = new InvestmentAccountHomeFutureWithdrawalMapper();
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountHomeFutureWithdrawalMapper;
        }
        throw null;
    }

    public static InvestmentAccountHomeFutureWithdrawalMapper_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        InvestmentAccountHomeFutureWithdrawalMapper_Factory investmentAccountHomeFutureWithdrawalMapper_Factory = FlutterError;
        int i4 = i3 + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeFutureWithdrawalMapper_Factory;
    }
}
