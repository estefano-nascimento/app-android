package br.com.xpinc.treasury.checkout.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.treasury.checkout.presentation.TreasuryCheckoutFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes9.dex */
@Module
public abstract class WLTreasuryCheckoutModule_ProvideFragment {

    @FragmentScope
    @Subcomponent
    public interface TreasuryCheckoutFragmentSubcomponent extends AndroidInjector<TreasuryCheckoutFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TreasuryCheckoutFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(TreasuryCheckoutFragmentSubcomponent.Factory factory);

    private WLTreasuryCheckoutModule_ProvideFragment() {
    }
}
