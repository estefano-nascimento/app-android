package br.com.xp.productoperations.flow.di;

import br.com.xp.productoperations.flow.bankSelector.BankSelectorFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class BankSelectorBuilderFragmentModule_BankSelectorFragment$productoperations_ricoRelease {

    @Subcomponent
    public interface BankSelectorFragmentSubcomponent extends AndroidInjector<BankSelectorFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<BankSelectorFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(BankSelectorFragmentSubcomponent.Factory factory);

    private BankSelectorBuilderFragmentModule_BankSelectorFragment$productoperations_ricoRelease() {
    }
}
