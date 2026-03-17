package br.com.xpinc.stock.home.automatedwallet.di;

import br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class AutomatedWalletModule_ProvideFragment {

    @Subcomponent
    public interface AutomatedWalletFragmentSubcomponent extends AndroidInjector<AutomatedWalletFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<AutomatedWalletFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(AutomatedWalletFragmentSubcomponent.Factory factory);

    private AutomatedWalletModule_ProvideFragment() {
    }
}
