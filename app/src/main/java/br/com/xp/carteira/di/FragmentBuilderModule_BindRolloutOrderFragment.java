package br.com.xp.carteira.di;

import br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class FragmentBuilderModule_BindRolloutOrderFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface RolloutOrderViewFragmentSubcomponent extends AndroidInjector<RolloutOrderViewFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RolloutOrderViewFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(RolloutOrderViewFragmentSubcomponent.Factory factory);

    private FragmentBuilderModule_BindRolloutOrderFragment() {
    }
}
