package br.com.xpinc.stock.trading.basetrade.domain;

import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JU\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0015\u0010\u0016J_\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u001aJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010\u0015\u001a\u00020\u001fH&¢\u0006\u0004\b\u0015\u0010!J\u000f\u0010\"\u001a\u00020\u001fH&¢\u0006\u0004\b\"\u0010!"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractor;", "", "", "p0", "p1", "", "p2", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "p3", "Ljava/util/Date;", "p4", "p5", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;", "p6", "p7", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;DLbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Ljava/lang/String;Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;Ljava/lang/String;)Ljava/util/List;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;DD)Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/lang/String;Ljava/lang/String;DLbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Ljava/lang/String;Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;Ljava/lang/String;)Ljava/util/ArrayList;", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/util/List;", "", "IsEnabledMessageCompanion", "()Z", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockBaseTradeInteractor {
    List<OverviewItem> ColorUtils(String p0, String p1, double p2, OrderTimeInForce p3, Date p4, String p5, StockBaseTradeTypeEnum p6, String p7);

    boolean ColorUtilsCompanion();

    OverviewInfoView FlutterError(Side p0, double p1, double p2);

    ArrayList<FeedbackInfo> FlutterError(String p0, String p1, double p2, OrderTimeInForce p3, Date p4, String p5, StockBaseTradeTypeEnum p6, String p7);

    boolean FlutterError();

    List<BottomSheetOption> IsEnabledMessage(String p0);

    boolean IsEnabledMessageCompanion();
}
