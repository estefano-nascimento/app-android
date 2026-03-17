package br.com.xpinc.finance.transference.lobby.di;

import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class BankTransferLobbyModuleBuilder_BindBankTransferLobbyActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface BankTransferLobbyActivitySubcomponent extends AndroidInjector<BankTransferLobbyActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<BankTransferLobbyActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(BankTransferLobbyActivitySubcomponent.Factory factory);

    private BankTransferLobbyModuleBuilder_BindBankTransferLobbyActivity() {
    }
}
