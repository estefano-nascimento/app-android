package br.com.xp.main.v2.main.di;

import br.com.xp.main.v2.main.presentation.ProductsFlutterFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class MainFragmentModule_BuildProductsFlutterFragment {

    @Subcomponent
    public interface ProductsFlutterFragmentSubcomponent extends AndroidInjector<ProductsFlutterFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ProductsFlutterFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(ProductsFlutterFragmentSubcomponent.Factory factory);

    private MainFragmentModule_BuildProductsFlutterFragment() {
    }
}
