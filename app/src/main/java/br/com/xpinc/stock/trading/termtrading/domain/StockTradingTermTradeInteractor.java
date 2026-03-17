package br.com.xpinc.stock.trading.termtrading.domain;

import br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTrade;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018JW\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractor;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;", "FlutterError", "(Ljava/lang/String;DD)Lio/reactivex/Single;", "", "ColorUtils", "(JDD)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "p3", "p4", "p5", "p6", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingTermTradeInteractor {
    Single<String> ColorUtils(long p0, double p1, double p2);

    OverviewInfoView ColorUtilsCompanion();

    Single<List<StockTradingTermTrade>> FlutterError(String p0, double p1, double p2);

    List<OverviewItem> IsEnabledMessage(String p0, String p1, String p2, double p3, String p4, String p5, String p6);

    ArrayList<FeedbackInfo> IsEnabledMessageCompanion(String p0, String p1, String p2, double p3, String p4, String p5, String p6);
}
