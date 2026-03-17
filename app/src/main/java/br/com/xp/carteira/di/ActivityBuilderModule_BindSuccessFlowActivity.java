package br.com.xp.carteira.di;

import br.com.xp.productoperations.success.presentation.SuccessActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindSuccessFlowActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface SuccessActivitySubcomponent extends AndroidInjector<SuccessActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SuccessActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(SuccessActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindSuccessFlowActivity() {
    }
}
