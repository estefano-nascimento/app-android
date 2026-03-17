package br.com.xp.push.shoppingCart.presentation.fragment.sign.di;

import br.com.xp.di.FragmentScope;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PushSignModuleBuilder_PushSignFragment {

    @FragmentScope
    @Subcomponent
    public interface PushSignFragmentSubcomponent extends AndroidInjector<PushSignFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PushSignFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(PushSignFragmentSubcomponent.Factory factory);

    private PushSignModuleBuilder_PushSignFragment() {
    }
}
