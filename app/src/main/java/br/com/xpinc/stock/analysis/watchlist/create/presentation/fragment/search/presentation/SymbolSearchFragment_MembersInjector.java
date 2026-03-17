package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class SymbolSearchFragment_MembersInjector implements MembersInjector<SymbolSearchFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static void ColorUtilsCompanion(SymbolSearchFragment symbolSearchFragment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        symbolSearchFragment.reporter = iReporter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
