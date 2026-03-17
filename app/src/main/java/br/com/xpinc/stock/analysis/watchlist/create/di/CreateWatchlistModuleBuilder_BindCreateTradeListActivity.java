package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class CreateWatchlistModuleBuilder_BindCreateTradeListActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface CreateWatchlistActivitySubcomponent extends AndroidInjector<CreateWatchlistActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<CreateWatchlistActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(CreateWatchlistActivitySubcomponent.Factory factory);

    private CreateWatchlistModuleBuilder_BindCreateTradeListActivity() {
    }
}
