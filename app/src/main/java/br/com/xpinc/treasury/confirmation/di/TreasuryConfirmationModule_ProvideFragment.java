package br.com.xpinc.treasury.confirmation.di;

import br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes9.dex */
@Module
public abstract class TreasuryConfirmationModule_ProvideFragment {

    @Subcomponent
    public interface TreasuryConfirmationFragmentSubcomponent extends AndroidInjector<TreasuryConfirmationFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TreasuryConfirmationFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(TreasuryConfirmationFragmentSubcomponent.Factory factory);

    private TreasuryConfirmationModule_ProvideFragment() {
    }
}
