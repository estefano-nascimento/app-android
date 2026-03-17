package br.com.xpinc.financeui.bankcontacts.di;

import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class BankContactsContactsModuleBuilder_BindBankContactsActivity$contacts_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface BankContactsActivitySubcomponent extends AndroidInjector<BankContactsActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<BankContactsActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(BankContactsActivitySubcomponent.Factory factory);

    private BankContactsContactsModuleBuilder_BindBankContactsActivity$contacts_release() {
    }
}
