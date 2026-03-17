package br.com.xp.main.v2.main.di;

import br.com.xp.main.v2.main.presentation.MainFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class MainFragmentModule_BuildMainFragment {

    @Subcomponent
    public interface MainFragmentSubcomponent extends AndroidInjector<MainFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<MainFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(MainFragmentSubcomponent.Factory factory);

    private MainFragmentModule_BuildMainFragment() {
    }
}
