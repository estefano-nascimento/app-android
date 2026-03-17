package br.com.xpinc.stock.management.position.ordertable.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics;
import br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalyticsImpl;
import br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractor;
import br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractorImpl;
import br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableUiModel;
import br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableUiModelImpl;
import br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/di/StockPositionOrderTableModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModelImpl;", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModel;", "FlutterError", "(Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModelImpl;)Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModel;", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalyticsImpl;", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalyticsImpl;)Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableAnalytics;", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractorImpl;", "Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractor;", "(Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractorImpl;)Lbr/com/xpinc/stock/management/position/ordertable/domain/StockPositionOrderTableInteractor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockPositionOrderTableModule {
    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtilsCompanion(StockPositionOrderTableViewModel p0);

    @Binds
    public abstract StockPositionOrderTableUiModel FlutterError(StockPositionOrderTableUiModelImpl p0);

    @Binds
    public abstract StockPositionOrderTableAnalytics IsEnabledMessageCompanion(StockPositionOrderTableAnalyticsImpl p0);

    @Binds
    public abstract StockPositionOrderTableInteractor IsEnabledMessageCompanion(StockPositionOrderTableInteractorImpl p0);
}
