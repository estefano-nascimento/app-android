package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.di;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class ToOtherOwnershipTransferenceModuleBuilder_BindThirdPartyTransferenceActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface ToOtherOwnershipTransferenceActivitySubcomponent extends AndroidInjector<ToOtherOwnershipTransferenceActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ToOtherOwnershipTransferenceActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(ToOtherOwnershipTransferenceActivitySubcomponent.Factory factory);

    private ToOtherOwnershipTransferenceModuleBuilder_BindThirdPartyTransferenceActivity() {
    }
}
