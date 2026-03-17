package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.deeplink;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeDeeplink_Factory implements Factory<InvestmentAccountHomeDeeplink> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final InvestmentAccountHomeDeeplink_Factory IsEnabledMessageCompanion = new InvestmentAccountHomeDeeplink_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeDeeplink investmentAccountHomeDeeplinkFlutterError = FlutterError();
        int i4 = ColorUtils + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeDeeplinkFlutterError;
    }

    static {
        int i = IsEnabledMessage + 11;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static InvestmentAccountHomeDeeplink FlutterError() {
        int i = 2 % 2;
        InvestmentAccountHomeDeeplink investmentAccountHomeDeeplink = new InvestmentAccountHomeDeeplink();
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
        return investmentAccountHomeDeeplink;
    }

    public static InvestmentAccountHomeDeeplink_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        InvestmentAccountHomeDeeplink_Factory investmentAccountHomeDeeplink_Factory = IsEnabledMessageCompanion;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return investmentAccountHomeDeeplink_Factory;
    }
}
