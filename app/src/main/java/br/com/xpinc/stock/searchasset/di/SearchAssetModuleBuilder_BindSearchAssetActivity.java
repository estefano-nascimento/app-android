package br.com.xpinc.stock.searchasset.di;

import br.com.xpinc.stock.searchasset.presentation.SearchAssetActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class SearchAssetModuleBuilder_BindSearchAssetActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface SearchAssetActivitySubcomponent extends AndroidInjector<SearchAssetActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SearchAssetActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(SearchAssetActivitySubcomponent.Factory factory);

    private SearchAssetModuleBuilder_BindSearchAssetActivity() {
    }
}
