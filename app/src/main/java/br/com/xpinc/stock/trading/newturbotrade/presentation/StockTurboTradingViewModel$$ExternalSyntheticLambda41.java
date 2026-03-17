package br.com.xpinc.stock.trading.newturbotrade.presentation;

import android.os.Process;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class StockTurboTradingViewModel$$ExternalSyntheticLambda41 implements Function1 {
    private static int ColorUtils = 0;
    public static int ColorUtilsCompanion = 0;
    public static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ StockTurboTradingViewModel FlutterError;

    public static int IsEnabledMessageCompanion() {
        int i = IsEnabledMessage;
        int i2 = i % 8200905;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int iMyTid = Process.myTid();
        ColorUtilsCompanion = iMyTid;
        return iMyTid;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = StockTurboTradingViewModel.IsEnabledMessage(this.FlutterError, (StockExchangeConnectionStateResult) obj);
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public /* synthetic */ StockTurboTradingViewModel$$ExternalSyntheticLambda41(StockTurboTradingViewModel stockTurboTradingViewModel) {
        this.FlutterError = stockTurboTradingViewModel;
    }
}
