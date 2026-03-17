package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarActivity;
import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity;
import br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity;
import br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderActivity;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H!¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H!¢\u0006\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/trading/di/StockTradingModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/basetrade/presentation/view/StockBaseTradeActivity;", "FlutterError", "()Lbr/com/xpinc/stock/trading/basetrade/presentation/view/StockBaseTradeActivity;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingActivity;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingActivity;", "Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqActivity;", "ColorUtils", "()Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqActivity;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity;", "Messages_gKt", "()Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity;", "Lbr/com/xpinc/stock/trading/externalorder/presentation/view/StockTradingExternalOrderActivity;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/trading/externalorder/presentation/view/StockTradingExternalOrderActivity;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity;", "ToggleMessage", "()Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity;", "Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/CalendarActivity;", "WakelockPlusApi", "()Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/CalendarActivity;", "Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderActivity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingModuleBuilder {
    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockTradingFaqActivity ColorUtils();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockTradingOrderActivity ColorUtilsCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockBaseTradeActivity FlutterError();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockTradingExternalOrderActivity IsEnabledMessage();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockTurboTradingActivity IsEnabledMessageCompanion();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockTurboTradingTermActivity Messages_gKt();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockTradingOrderDetailActivity ToggleMessage();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract CalendarActivity WakelockPlusApi();
}
