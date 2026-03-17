package br.com.xpinc.credit.rotativeloan.di;

import br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class RotativeLoanModuleBuilder_BindRotativeLoanContractsHomeActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface RotativeLoanContractsHomeActivitySubcomponent extends AndroidInjector<RotativeLoanContractsHomeActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RotativeLoanContractsHomeActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(RotativeLoanContractsHomeActivitySubcomponent.Factory factory);

    private RotativeLoanModuleBuilder_BindRotativeLoanContractsHomeActivity() {
    }
}
