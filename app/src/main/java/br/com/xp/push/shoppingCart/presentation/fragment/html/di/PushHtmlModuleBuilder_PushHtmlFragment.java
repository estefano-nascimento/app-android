package br.com.xp.push.shoppingCart.presentation.fragment.html.di;

import br.com.xp.di.FragmentScope;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PushHtmlModuleBuilder_PushHtmlFragment {

    @FragmentScope
    @Subcomponent
    public interface PushHtmlFragmentSubcomponent extends AndroidInjector<PushHtmlFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PushHtmlFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(PushHtmlFragmentSubcomponent.Factory factory);

    private PushHtmlModuleBuilder_PushHtmlFragment() {
    }
}
