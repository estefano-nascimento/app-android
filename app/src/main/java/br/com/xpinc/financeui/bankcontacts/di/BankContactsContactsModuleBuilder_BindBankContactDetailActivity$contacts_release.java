package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class BankContactsContactsModuleBuilder_BindBankContactDetailActivity$contacts_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface BankContactDetailActivitySubcomponent extends AndroidInjector<BankContactDetailActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<BankContactDetailActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(BankContactDetailActivitySubcomponent.Factory factory);

    private BankContactsContactsModuleBuilder_BindBankContactDetailActivity$contacts_release() {
    }
}
