package br.com.xpinc.stock.home.content.di;

import br.com.xpinc.stock.home.content.presentation.view.ContentFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class ContentModule_ProvideFragment {

    @Subcomponent
    public interface ContentFragmentSubcomponent extends AndroidInjector<ContentFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ContentFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(ContentFragmentSubcomponent.Factory factory);

    private ContentModule_ProvideFragment() {
    }
}
