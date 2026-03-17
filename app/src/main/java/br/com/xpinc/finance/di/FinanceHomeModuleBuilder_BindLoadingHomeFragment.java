package br.com.xpinc.finance.di;

import br.com.xpinc.finance.loading.presentation.LoadingHomeFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FinanceHomeModuleBuilder_BindLoadingHomeFragment {

    @Subcomponent
    public interface LoadingHomeFragmentSubcomponent extends AndroidInjector<LoadingHomeFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<LoadingHomeFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(LoadingHomeFragmentSubcomponent.Factory factory);

    private FinanceHomeModuleBuilder_BindLoadingHomeFragment() {
    }
}
