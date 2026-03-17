package br.com.xpinc.trading.orderdetail.presentation;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class StockTradingOrderDetailActivity$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtils = 1;
    public static int FlutterError;
    public static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ StockTradingOrderDetailActivity ColorUtilsCompanion;

    public static int ColorUtilsCompanion() {
        int i = IsEnabledMessage;
        int i2 = i % 9204896;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().uiMode;
        FlutterError = i3;
        return i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = StockTradingOrderDetailActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, (StockTradingDetailViewModelState) obj);
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public /* synthetic */ StockTradingOrderDetailActivity$$ExternalSyntheticLambda1(StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        this.ColorUtilsCompanion = stockTradingOrderDetailActivity;
    }
}
