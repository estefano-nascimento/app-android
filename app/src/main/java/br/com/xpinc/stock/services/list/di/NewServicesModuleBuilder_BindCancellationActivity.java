package br.com.xpinc.stock.services.list.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class NewServicesModuleBuilder_BindCancellationActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface CancellationActivitySubcomponent extends AndroidInjector<CancellationActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<CancellationActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(CancellationActivitySubcomponent.Factory factory);

    private NewServicesModuleBuilder_BindCancellationActivity() {
    }
}
