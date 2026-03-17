package br.com.xp.carteira.di;

import br.com.xp.productoperations.terms.presentation.TermsWebViewFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class FragmentBuilderModule_BindTermsWebViewFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface TermsWebViewFragmentSubcomponent extends AndroidInjector<TermsWebViewFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TermsWebViewFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(TermsWebViewFragmentSubcomponent.Factory factory);

    private FragmentBuilderModule_BindTermsWebViewFragment() {
    }
}
