package br.com.xp.main.v2.main.di;

import br.com.xp.main.v2.main.presentation.TabFlutterFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class MainFragmentModule_BuildTabFlutterFragment {

    @Subcomponent
    public interface TabFlutterFragmentSubcomponent extends AndroidInjector<TabFlutterFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TabFlutterFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(TabFlutterFragmentSubcomponent.Factory factory);

    private MainFragmentModule_BuildTabFlutterFragment() {
    }
}
