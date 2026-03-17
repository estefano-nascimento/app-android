package br.com.xp.push.shoppingCart.presentation.fragment.order.di;

import br.com.xp.di.FragmentScope;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PushOrderModuleBuilder_PushorderFragment {

    @FragmentScope
    @Subcomponent
    public interface PushOrderFragmentSubcomponent extends AndroidInjector<PushOrderFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PushOrderFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(PushOrderFragmentSubcomponent.Factory factory);

    private PushOrderModuleBuilder_PushorderFragment() {
    }
}
