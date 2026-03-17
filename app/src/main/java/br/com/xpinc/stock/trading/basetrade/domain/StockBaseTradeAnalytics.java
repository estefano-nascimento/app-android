package br.com.xpinc.stock.trading.basetrade.domain;

import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeAnalyticsModel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\tJ/\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\rH&¢\u0006\u0004\b\u0007\u0010\u000eJ1\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\rH&¢\u0006\u0004\b\u000b\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0011J'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\bJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalytics;", "", "", "p0", "p1", "p2", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "p3", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeAnalyticsModel;", "(Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeAnalyticsModel;)V", "IsEnabledMessageCompanion", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockBaseTradeAnalytics {
    void ColorUtils(String p0, String p1, String p2);

    void ColorUtilsCompanion(String p0, String p1, String p2);

    void FlutterError(StockBaseTradeAnalyticsModel p0);

    void FlutterError(String p0);

    void FlutterError(String p0, String p1);

    void FlutterError(String p0, String p1, String p2);

    void IsEnabledMessage(StockBaseTradeAnalyticsModel p0);

    void IsEnabledMessage(String p0, String p1);

    void IsEnabledMessage(String p0, String p1, String p2, String p3);

    void IsEnabledMessageCompanion(String p0, String p1);

    void IsEnabledMessageCompanion(String p0, String p1, String p2);

    void IsEnabledMessageCompanion(String p0, String p1, String p2, String p3);
}
