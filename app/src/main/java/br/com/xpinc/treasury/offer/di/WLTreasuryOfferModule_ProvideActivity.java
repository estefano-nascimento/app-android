package br.com.xpinc.treasury.offer.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes9.dex */
@Module
public abstract class WLTreasuryOfferModule_ProvideActivity {

    @Subcomponent
    @ActivityScope
    public interface TreasuryOfferActivitySubcomponent extends AndroidInjector<TreasuryOfferActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TreasuryOfferActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(TreasuryOfferActivitySubcomponent.Factory factory);

    private WLTreasuryOfferModule_ProvideActivity() {
    }
}
