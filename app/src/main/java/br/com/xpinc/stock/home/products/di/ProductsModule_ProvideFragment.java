package br.com.xpinc.stock.home.products.di;

import br.com.xpinc.stock.home.products.presentation.view.ProductsFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class ProductsModule_ProvideFragment {

    @Subcomponent
    public interface ProductsFragmentSubcomponent extends AndroidInjector<ProductsFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ProductsFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(ProductsFragmentSubcomponent.Factory factory);

    private ProductsModule_ProvideFragment() {
    }
}
