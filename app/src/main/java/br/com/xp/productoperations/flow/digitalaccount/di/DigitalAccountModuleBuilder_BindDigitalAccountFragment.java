package br.com.xp.productoperations.flow.digitalaccount.di;

import br.com.xp.productoperations.flow.digitalaccount.presentation.DigitalAccountFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class DigitalAccountModuleBuilder_BindDigitalAccountFragment {

    @Subcomponent
    public interface DigitalAccountFragmentSubcomponent extends AndroidInjector<DigitalAccountFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DigitalAccountFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(DigitalAccountFragmentSubcomponent.Factory factory);

    private DigitalAccountModuleBuilder_BindDigitalAccountFragment() {
    }
}
