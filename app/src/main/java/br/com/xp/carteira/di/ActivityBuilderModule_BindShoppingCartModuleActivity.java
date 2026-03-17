package br.com.xp.carteira.di;

import br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindShoppingCartModuleActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface ShoppingCartActivitySubcomponent extends AndroidInjector<ShoppingCartActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ShoppingCartActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(ShoppingCartActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindShoppingCartModuleActivity() {
    }
}
