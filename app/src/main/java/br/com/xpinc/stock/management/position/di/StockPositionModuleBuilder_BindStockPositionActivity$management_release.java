package br.com.xpinc.stock.management.position.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockPositionModuleBuilder_BindStockPositionActivity$management_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface StockPositionActivitySubcomponent extends AndroidInjector<StockPositionActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockPositionActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(StockPositionActivitySubcomponent.Factory factory);

    private StockPositionModuleBuilder_BindStockPositionActivity$management_release() {
    }
}
