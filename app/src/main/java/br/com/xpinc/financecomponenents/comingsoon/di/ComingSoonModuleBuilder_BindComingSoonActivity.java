package br.com.xpinc.financecomponenents.comingsoon.di;

import br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class ComingSoonModuleBuilder_BindComingSoonActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface ComingSoonActivitySubcomponent extends AndroidInjector<ComingSoonActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ComingSoonActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(ComingSoonActivitySubcomponent.Factory factory);

    private ComingSoonModuleBuilder_BindComingSoonActivity() {
    }
}
