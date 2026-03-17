package br.com.xpinc.stock.home.myadvisory.presentation.view;

import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class MyAdvisoryFragment_MembersInjector implements MembersInjector<MyAdvisoryFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static void IsEnabledMessage(MyAdvisoryFragment myAdvisoryFragment, WidgetsCache widgetsCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        myAdvisoryFragment.widgetsCache = widgetsCache;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
