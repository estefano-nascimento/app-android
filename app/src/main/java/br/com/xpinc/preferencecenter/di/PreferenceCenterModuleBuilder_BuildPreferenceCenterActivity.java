package br.com.xpinc.preferencecenter.di;

import br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PreferenceCenterModuleBuilder_BuildPreferenceCenterActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PreferenceCenterInformationActivitySubcomponent extends AndroidInjector<PreferenceCenterInformationActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PreferenceCenterInformationActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(PreferenceCenterInformationActivitySubcomponent.Factory factory);

    private PreferenceCenterModuleBuilder_BuildPreferenceCenterActivity() {
    }
}
