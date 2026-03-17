package br.com.xpinc.stock.management.position.positiontab.presentation;

import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionActivity_MembersInjector implements MembersInjector<StockPositionActivity> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static void FlutterError(StockPositionActivity stockPositionActivity, RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        stockPositionActivity.remoteConfig = remoteConfigRepository;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtilsCompanion(StockPositionActivity stockPositionActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        stockPositionActivity.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
    }
}
