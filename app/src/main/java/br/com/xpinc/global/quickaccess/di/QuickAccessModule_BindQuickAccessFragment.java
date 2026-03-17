package br.com.xpinc.global.quickaccess.di;

import br.com.xpinc.global.quickaccess.presentation.QuickAccessFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes7.dex */
@Module
public abstract class QuickAccessModule_BindQuickAccessFragment {

    @Subcomponent
    public interface QuickAccessFragmentSubcomponent extends AndroidInjector<QuickAccessFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<QuickAccessFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(QuickAccessFragmentSubcomponent.Factory factory);

    private QuickAccessModule_BindQuickAccessFragment() {
    }
}
