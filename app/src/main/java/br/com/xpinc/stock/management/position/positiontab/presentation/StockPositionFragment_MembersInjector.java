package br.com.xpinc.stock.management.position.positiontab.presentation;

import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionView;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionFragment_MembersInjector implements MembersInjector<StockPositionFragment> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static void ColorUtilsCompanion(StockPositionFragment stockPositionFragment, LoadingSelectionView loadingSelectionView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        stockPositionFragment.loadingSelectionView = loadingSelectionView;
        int i4 = FlutterError + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
