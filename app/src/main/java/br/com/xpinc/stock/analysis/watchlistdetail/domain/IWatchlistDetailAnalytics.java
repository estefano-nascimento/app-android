package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import br.com.xpinc.stock.trading.newturbotrade.domain.model.OrderAnalytics;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\u0010J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/IWatchlistDetailAnalytics;", "", "", "p0", "p1", "p2", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/AnalyticsGraphType;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/AnalyticsGraphType;)V", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/OrderAnalytics;Ljava/lang/String;)V", "()V", "(Ljava/lang/String;Ljava/lang/String;)V", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IWatchlistDetailAnalytics {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void ColorUtils(AnalyticsGraphType p0);

    void ColorUtilsCompanion(String p0);

    void FlutterError(String p0);

    void IsEnabledMessage(OrderAnalytics p0, String p1);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(String p0);

    void IsEnabledMessageCompanion(String p0, String p1);

    void IsEnabledMessageCompanion(String p0, String p1, String p2);
}
