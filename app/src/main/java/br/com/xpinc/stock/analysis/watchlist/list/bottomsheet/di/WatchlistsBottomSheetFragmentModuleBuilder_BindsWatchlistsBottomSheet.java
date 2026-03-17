package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.di;

import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class WatchlistsBottomSheetFragmentModuleBuilder_BindsWatchlistsBottomSheet {

    @Subcomponent
    public interface WatchlistsBottomSheetFragmentSubcomponent extends AndroidInjector<WatchlistsBottomSheetFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<WatchlistsBottomSheetFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(WatchlistsBottomSheetFragmentSubcomponent.Factory factory);

    private WatchlistsBottomSheetFragmentModuleBuilder_BindsWatchlistsBottomSheet() {
    }
}
