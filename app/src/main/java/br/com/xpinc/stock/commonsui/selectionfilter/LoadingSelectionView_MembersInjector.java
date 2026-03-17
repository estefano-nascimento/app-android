package br.com.xpinc.stock.commonsui.selectionfilter;

import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class LoadingSelectionView_MembersInjector implements MembersInjector<LoadingSelectionView> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static void IsEnabledMessageCompanion(LoadingSelectionView loadingSelectionView, DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        loadingSelectionView.factory = daggerViewModelFactory;
        int i4 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
