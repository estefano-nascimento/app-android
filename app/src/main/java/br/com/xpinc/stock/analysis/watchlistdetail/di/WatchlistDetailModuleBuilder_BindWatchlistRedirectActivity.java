package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistRedirectActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class WatchlistDetailModuleBuilder_BindWatchlistRedirectActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface WatchlistRedirectActivitySubcomponent extends AndroidInjector<WatchlistRedirectActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<WatchlistRedirectActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(WatchlistRedirectActivitySubcomponent.Factory factory);

    private WatchlistDetailModuleBuilder_BindWatchlistRedirectActivity() {
    }
}
