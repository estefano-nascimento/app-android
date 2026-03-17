package br.com.xpinc.credit.rotativeloan.di;

import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class RotativeLoanModuleBuilder_BindRotativeLoanAutomaticPaymentActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface RotativeLoanAutomaticPaymentActivitySubcomponent extends AndroidInjector<RotativeLoanAutomaticPaymentActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RotativeLoanAutomaticPaymentActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(RotativeLoanAutomaticPaymentActivitySubcomponent.Factory factory);

    private RotativeLoanModuleBuilder_BindRotativeLoanAutomaticPaymentActivity() {
    }
}
