package br.com.xpinc.widgets.tabbar.di;

import br.com.xpinc.widgets.tabbar.presentation.TabBarFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class TabBarModule_BindTabBarFragment {

    @Subcomponent
    public interface TabBarFragmentSubcomponent extends AndroidInjector<TabBarFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TabBarFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(TabBarFragmentSubcomponent.Factory factory);

    private TabBarModule_BindTabBarFragment() {
    }
}
