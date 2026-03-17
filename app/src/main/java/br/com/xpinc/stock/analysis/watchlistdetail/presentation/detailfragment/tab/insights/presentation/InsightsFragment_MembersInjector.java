package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class InsightsFragment_MembersInjector implements MembersInjector<InsightsFragment> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static void IsEnabledMessage(InsightsFragment insightsFragment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        insightsFragment.reporter = iReporter;
        int i4 = ColorUtils + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
