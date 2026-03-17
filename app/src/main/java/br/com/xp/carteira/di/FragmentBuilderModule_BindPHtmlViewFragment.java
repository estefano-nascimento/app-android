package br.com.xp.carteira.di;

import br.com.xp.push.pendingItem.fragments.html.presentation.HtmlViewFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class FragmentBuilderModule_BindPHtmlViewFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface HtmlViewFragmentSubcomponent extends AndroidInjector<HtmlViewFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<HtmlViewFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(HtmlViewFragmentSubcomponent.Factory factory);

    private FragmentBuilderModule_BindPHtmlViewFragment() {
    }
}
