package br.com.xpinc.stock.analysis.watchlist.rename.di;

import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class RenameWatchlistModuleBuilder_BindRenameTradeListActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface RenameWatchlistActivitySubcomponent extends AndroidInjector<RenameWatchlistActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RenameWatchlistActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(RenameWatchlistActivitySubcomponent.Factory factory);

    private RenameWatchlistModuleBuilder_BindRenameTradeListActivity() {
    }
}
