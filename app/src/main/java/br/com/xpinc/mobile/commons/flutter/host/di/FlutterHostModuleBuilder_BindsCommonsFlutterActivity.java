package br.com.xpinc.mobile.commons.flutter.host.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FlutterHostModuleBuilder_BindsCommonsFlutterActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface CommonsFlutterActivitySubcomponent extends AndroidInjector<CommonsFlutterActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<CommonsFlutterActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> bindAndroidInjectorFactory(CommonsFlutterActivitySubcomponent.Factory factory);

    private FlutterHostModuleBuilder_BindsCommonsFlutterActivity() {
    }
}
