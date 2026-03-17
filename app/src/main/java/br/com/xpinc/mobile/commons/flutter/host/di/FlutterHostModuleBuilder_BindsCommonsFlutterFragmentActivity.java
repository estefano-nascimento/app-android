package br.com.xpinc.mobile.commons.flutter.host.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FlutterHostModuleBuilder_BindsCommonsFlutterFragmentActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface CommonsFlutterFragmentActivitySubcomponent extends AndroidInjector<CommonsFlutterFragmentActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<CommonsFlutterFragmentActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> bindAndroidInjectorFactory(CommonsFlutterFragmentActivitySubcomponent.Factory factory);

    private FlutterHostModuleBuilder_BindsCommonsFlutterFragmentActivity() {
    }
}
