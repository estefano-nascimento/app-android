package br.com.xpinc.stock.home.myadvisory.di;

import br.com.xpinc.stock.home.myadvisory.presentation.view.MyAdvisoryFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class MyAdvisoryModule_ProvideFragment {

    @Subcomponent
    public interface MyAdvisoryFragmentSubcomponent extends AndroidInjector<MyAdvisoryFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<MyAdvisoryFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(MyAdvisoryFragmentSubcomponent.Factory factory);

    private MyAdvisoryModule_ProvideFragment() {
    }
}
