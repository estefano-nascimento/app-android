package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.list.presentation.view.TermActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class NewServicesModuleBuilder_BindTermActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface TermActivitySubcomponent extends AndroidInjector<TermActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TermActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(TermActivitySubcomponent.Factory factory);

    private NewServicesModuleBuilder_BindTermActivity() {
    }
}
