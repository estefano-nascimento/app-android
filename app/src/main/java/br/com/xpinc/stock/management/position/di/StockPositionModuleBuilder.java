package br.com.xpinc.stock.management.position.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionActivity;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H!¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/management/position/di/StockPositionModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableActivity;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableActivity;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionActivity;", "FlutterError", "()Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionActivity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockPositionModuleBuilder {
    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockPositionActivity FlutterError();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract StockPositionOrderTableActivity IsEnabledMessage();
}
