package br.com.xpinc.stock.management.position.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockPositionModuleBuilder_BindStockPositionOrderTableActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockPositionOrderTableActivitySubcomponent extends AndroidInjector<StockPositionOrderTableActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockPositionOrderTableActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(StockPositionOrderTableActivitySubcomponent.Factory factory);

    private StockPositionModuleBuilder_BindStockPositionOrderTableActivity() {
    }
}
