package br.com.xpinc.mobile.commons.rasp.di;

import br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class RaspBlockModule_BindRaspBlockActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface RaspBlockActivitySubcomponent extends AndroidInjector<RaspBlockActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RaspBlockActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(RaspBlockActivitySubcomponent.Factory factory);

    private RaspBlockModule_BindRaspBlockActivity() {
    }
}
