package br.com.xpinc.stock.analysis.watchlist.ordination.di;

import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class WatchlistOrdinationModuleBuilder_BindWatchlistOrdinationActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface WatchlistOrdinationActivitySubcomponent extends AndroidInjector<WatchlistOrdinationActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<WatchlistOrdinationActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(WatchlistOrdinationActivitySubcomponent.Factory factory);

    private WatchlistOrdinationModuleBuilder_BindWatchlistOrdinationActivity() {
    }
}
