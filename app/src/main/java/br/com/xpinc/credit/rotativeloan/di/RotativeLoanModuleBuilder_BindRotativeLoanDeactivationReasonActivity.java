package br.com.xpinc.credit.rotativeloan.di;

import br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class RotativeLoanModuleBuilder_BindRotativeLoanDeactivationReasonActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface RotativeLoanDeactivationReasonActivitySubcomponent extends AndroidInjector<RotativeLoanDeactivationReasonActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RotativeLoanDeactivationReasonActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(RotativeLoanDeactivationReasonActivitySubcomponent.Factory factory);

    private RotativeLoanModuleBuilder_BindRotativeLoanDeactivationReasonActivity() {
    }
}
