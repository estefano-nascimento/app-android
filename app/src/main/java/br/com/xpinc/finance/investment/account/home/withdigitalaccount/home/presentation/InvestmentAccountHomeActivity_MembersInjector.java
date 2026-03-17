package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountHomeActivity_MembersInjector implements MembersInjector<InvestmentAccountHomeActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void IsEnabledMessage(InvestmentAccountHomeActivity investmentAccountHomeActivity, Navigator navigator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        investmentAccountHomeActivity.navigator = navigator;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessageCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        investmentAccountHomeActivity.flutterCrossingManager = flutterCrossingManager;
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
