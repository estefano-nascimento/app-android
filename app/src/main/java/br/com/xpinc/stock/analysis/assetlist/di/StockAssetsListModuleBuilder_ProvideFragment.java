package br.com.xpinc.stock.analysis.assetlist.di;

import br.com.xpinc.stock.analysis.assetlist.presentation.view.StockAssetsListFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class StockAssetsListModuleBuilder_ProvideFragment {

    @Subcomponent
    public interface StockAssetsListFragmentSubcomponent extends AndroidInjector<StockAssetsListFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<StockAssetsListFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(StockAssetsListFragmentSubcomponent.Factory factory);

    private StockAssetsListModuleBuilder_ProvideFragment() {
    }
}
