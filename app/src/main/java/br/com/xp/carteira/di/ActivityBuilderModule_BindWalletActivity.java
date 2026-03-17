package br.com.xp.carteira.di;

import br.com.xp.carteira.wallet.WalletActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindWalletActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface WalletActivitySubcomponent extends AndroidInjector<WalletActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<WalletActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(WalletActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindWalletActivity() {
    }
}
