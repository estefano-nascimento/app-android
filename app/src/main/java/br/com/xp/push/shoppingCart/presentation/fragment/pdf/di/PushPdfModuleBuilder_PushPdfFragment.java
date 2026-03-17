package br.com.xp.push.shoppingCart.presentation.fragment.pdf.di;

import br.com.xp.di.FragmentScope;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PushPdfModuleBuilder_PushPdfFragment {

    @FragmentScope
    @Subcomponent
    public interface PushPdfFragmentSubcomponent extends AndroidInjector<PushPdfFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PushPdfFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(PushPdfFragmentSubcomponent.Factory factory);

    private PushPdfModuleBuilder_PushPdfFragment() {
    }
}
