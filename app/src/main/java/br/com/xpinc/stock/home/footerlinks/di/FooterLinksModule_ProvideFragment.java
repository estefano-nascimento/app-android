package br.com.xpinc.stock.home.footerlinks.di;

import br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FooterLinksModule_ProvideFragment {

    @Subcomponent
    public interface FooterLinksFragmentSubcomponent extends AndroidInjector<FooterLinksFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FooterLinksFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(FooterLinksFragmentSubcomponent.Factory factory);

    private FooterLinksModule_ProvideFragment() {
    }
}
