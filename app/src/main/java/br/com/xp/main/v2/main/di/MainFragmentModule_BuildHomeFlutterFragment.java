package br.com.xp.main.v2.main.di;

import br.com.xp.main.v2.main.dashboard.presentation.HomeFlutterFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class MainFragmentModule_BuildHomeFlutterFragment {

    @Subcomponent
    public interface HomeFlutterFragmentSubcomponent extends AndroidInjector<HomeFlutterFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<HomeFlutterFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(HomeFlutterFragmentSubcomponent.Factory factory);

    private MainFragmentModule_BuildHomeFlutterFragment() {
    }
}
