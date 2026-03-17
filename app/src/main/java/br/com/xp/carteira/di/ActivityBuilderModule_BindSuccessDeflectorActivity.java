package br.com.xp.carteira.di;

import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindSuccessDeflectorActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface SuccessDeflectorActivitySubcomponent extends AndroidInjector<SuccessDeflectorActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SuccessDeflectorActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(SuccessDeflectorActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindSuccessDeflectorActivity() {
    }
}
