package br.com.xpinc.stock.trading.newturbotrade.presentation.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModel;", "", "", "name", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "getDialogReset", "(Ljava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "getDialogReverse", FirebaseAnalytics.Param.QUANTITY, "getDialogBuy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "getDialogSell"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTurboTradeUiModel {
    StockTurboTradeDialogModel getDialogBuy(String quantity, String name);

    StockTurboTradeDialogModel getDialogReset(String name);

    StockTurboTradeDialogModel getDialogReverse(String name);

    StockTurboTradeDialogModel getDialogSell(String quantity, String name);
}
