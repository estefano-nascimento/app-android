package br.com.xpinc.stock.home.quickaccess.di;

import br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class QuickAccessModule_ProvideFragment {

    @Subcomponent
    public interface QuickAccessFragmentSubcomponent extends AndroidInjector<QuickAccessFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<QuickAccessFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(QuickAccessFragmentSubcomponent.Factory factory);

    private QuickAccessModule_ProvideFragment() {
    }
}
