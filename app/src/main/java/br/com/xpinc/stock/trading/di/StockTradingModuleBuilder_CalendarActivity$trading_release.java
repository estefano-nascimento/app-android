package br.com.xpinc.stock.trading.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class StockTradingModuleBuilder_CalendarActivity$trading_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface CalendarActivitySubcomponent extends AndroidInjector<CalendarActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<CalendarActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(CalendarActivitySubcomponent.Factory factory);

    private StockTradingModuleBuilder_CalendarActivity$trading_release() {
    }
}
