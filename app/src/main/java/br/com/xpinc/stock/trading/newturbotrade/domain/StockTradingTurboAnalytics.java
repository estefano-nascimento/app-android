package br.com.xpinc.stock.trading.newturbotrade.domain;

import br.com.xpinc.stock.trading.newturbotrade.domain.model.OrderAnalytics;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\fJ'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000bJ/\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\u000fJ'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalytics;", "", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;", "p0", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;)V", "", "p1", "p2", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "p3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingTurboAnalytics {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void ColorUtils(String p0);

    void ColorUtils(String p0, String p1, String p2);

    void FlutterError(String p0, String p1, String p2);

    void IsEnabledMessage(OrderAnalytics p0);

    void IsEnabledMessage(String p0);

    void IsEnabledMessage(String p0, String p1, String p2);

    void IsEnabledMessage(String p0, String p1, String p2, String p3);

    void IsEnabledMessageCompanion(String p0, String p1, String p2);
}
