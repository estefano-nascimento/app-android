package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl;
import br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragment;
import br.com.xpinc.trading.orderdetail.presentation.view.StockTradingEditOrderFragment;
import dagger.Binds;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/di/StockTradingOrderDetailModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingDetailFragment;", "FlutterError", "()Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingDetailFragment;", "Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingEditOrderFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/trading/orderdetail/presentation/view/StockTradingEditOrderFragment;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalyticsImpl;", "p0", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;", "ColorUtilsCompanion", "(Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalyticsImpl;)Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingOrderDetailModuleBuilder {
    @Binds
    public abstract StockTradingOrderDetailAnalytics ColorUtilsCompanion(StockTradingOrderDetailAnalyticsImpl p0);

    @ContributesAndroidInjector
    public abstract StockTradingDetailFragment FlutterError();

    @ContributesAndroidInjector
    public abstract StockTradingEditOrderFragment IsEnabledMessage();
}
