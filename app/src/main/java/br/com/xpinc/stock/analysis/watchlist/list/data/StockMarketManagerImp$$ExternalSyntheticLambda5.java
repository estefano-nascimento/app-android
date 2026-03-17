package br.com.xpinc.stock.analysis.watchlist.list.data;

import android.content.Context;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class StockMarketManagerImp$$ExternalSyntheticLambda5 implements Function1 {
    private static int ColorUtils = 1;
    public static int ColorUtilsCompanion;
    private static int FlutterError;
    public static int IsEnabledMessage;

    public static int IsEnabledMessage() {
        int i = ColorUtilsCompanion;
        int i2 = i % 6725120;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().touchscreen;
        IsEnabledMessage = i3;
        return i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConnectionResult connectionResultColorUtilsCompanion = StockMarketManagerImp.ColorUtilsCompanion((Throwable) obj);
        int i4 = ColorUtils + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return connectionResultColorUtilsCompanion;
    }
}
