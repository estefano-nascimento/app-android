package br.com.xpinc.stock.analysis.watchlist.presentation;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistActivity_MembersInjector implements MembersInjector<StockAnalysisWatchlistActivity> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static void FlutterError(StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity, RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        stockAnalysisWatchlistActivity.remoteConfig = remoteConfigRepository;
        int i4 = FlutterError + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void FlutterError(StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        stockAnalysisWatchlistActivity.flutterCrossingManager = flutterCrossingManager;
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
    }
}
