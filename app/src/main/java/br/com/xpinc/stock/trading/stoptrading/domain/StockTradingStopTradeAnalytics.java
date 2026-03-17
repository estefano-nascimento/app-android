package br.com.xpinc.stock.trading.stoptrading.domain;

import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000bJ'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u000bJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u000bJ'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0016J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0016J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0006J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalytics;", "", "", "p0", "", "FlutterError", "(Z)V", "", "p1", "p2", "Messages_gKt", "(Ljava/lang/String;ZZ)V", "p3", "ColorUtilsCompanion", "(Ljava/lang/String;ZZLjava/lang/String;)V", "IsEnabledMessage", "ColorUtils", "()V", "IsEnabledMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;", "(Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;ZZ)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingStopTradeAnalytics {
    void ColorUtils();

    void ColorUtils(StockTradingStopTradeAnalyticsModel p0, boolean p1, boolean p2);

    void ColorUtils(String p0, boolean p1, boolean p2);

    void ColorUtils(boolean p0);

    void ColorUtilsCompanion(String p0, boolean p1, boolean p2);

    void ColorUtilsCompanion(String p0, boolean p1, boolean p2, String p3);

    void FlutterError(StockTradingStopTradeAnalyticsModel p0, boolean p1, boolean p2);

    void FlutterError(String p0, boolean p1, boolean p2);

    void FlutterError(boolean p0);

    void IsEnabledMessage(String p0, boolean p1, boolean p2);

    void IsEnabledMessage(boolean p0);

    void IsEnabledMessageCompanion(String p0, boolean p1, boolean p2);

    void IsEnabledMessageCompanion(boolean p0);

    void Messages_gKt(String p0, boolean p1, boolean p2);

    void WakelockPlusApi(String p0, boolean p1, boolean p2);

    void WakelockPlusApiCompanion(String p0, boolean p1, boolean p2);
}
