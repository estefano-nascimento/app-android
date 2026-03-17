package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class WatchlistDetailModuleBuilder_BindDetailWatchlistActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface WatchlistDetailActivitySubcomponent extends AndroidInjector<WatchlistDetailActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<WatchlistDetailActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(WatchlistDetailActivitySubcomponent.Factory factory);

    private WatchlistDetailModuleBuilder_BindDetailWatchlistActivity() {
    }
}
