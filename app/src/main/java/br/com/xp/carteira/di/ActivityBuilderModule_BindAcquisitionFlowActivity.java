package br.com.xp.carteira.di;

import br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindAcquisitionFlowActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface AcquisitionFlowActivitySubcomponent extends AndroidInjector<AcquisitionFlowActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<AcquisitionFlowActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(AcquisitionFlowActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindAcquisitionFlowActivity() {
    }
}
