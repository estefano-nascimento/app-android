package br.com.xpinc.stock.trading.stoptrading.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/di/StockTradingStopTradeFragmentModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/view/StockTradingStopTradeFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/trading/stoptrading/presentation/view/StockTradingStopTradeFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingStopTradeFragmentModuleBuilder {
    @FragmentScope
    @ContributesAndroidInjector
    public abstract StockTradingStopTradeFragment ColorUtilsCompanion();
}
