package br.com.xpinc.stock.home.investment.presentation.view;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentFragment_MembersInjector implements MembersInjector<InvestmentFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static void FlutterError(InvestmentFragment investmentFragment, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        investmentFragment.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
