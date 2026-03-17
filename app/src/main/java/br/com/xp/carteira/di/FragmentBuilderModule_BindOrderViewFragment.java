package br.com.xp.carteira.di;

import br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class FragmentBuilderModule_BindOrderViewFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface OrderViewFragmentSubcomponent extends AndroidInjector<OrderViewFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<OrderViewFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(OrderViewFragmentSubcomponent.Factory factory);

    private FragmentBuilderModule_BindOrderViewFragment() {
    }
}
