package br.com.xp.carteira.di;

import br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindRedemptionFlowActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface RedemptionFlowActivitySubcomponent extends AndroidInjector<RedemptionFlowActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RedemptionFlowActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(RedemptionFlowActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindRedemptionFlowActivity() {
    }
}
