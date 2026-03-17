package br.com.xpinc.finance.transference.ted.di;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class TransferenceUsingAgencyAndAccountModuleBuilder_BindTransferenceUsingAgencyAndAccountActivity$ted_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface TransferenceUsingAgencyAndAccountActivitySubcomponent extends AndroidInjector<TransferenceUsingAgencyAndAccountActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TransferenceUsingAgencyAndAccountActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(TransferenceUsingAgencyAndAccountActivitySubcomponent.Factory factory);

    private TransferenceUsingAgencyAndAccountModuleBuilder_BindTransferenceUsingAgencyAndAccountActivity$ted_release() {
    }
}
