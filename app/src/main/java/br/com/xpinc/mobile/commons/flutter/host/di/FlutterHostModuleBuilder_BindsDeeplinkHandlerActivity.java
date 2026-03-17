package br.com.xpinc.mobile.commons.flutter.host.di;

import br.com.xpinc.mobile.commons.flutter.deeplink.DeeplinkHandlerFlutterActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FlutterHostModuleBuilder_BindsDeeplinkHandlerActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface DeeplinkHandlerFlutterActivitySubcomponent extends AndroidInjector<DeeplinkHandlerFlutterActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DeeplinkHandlerFlutterActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> bindAndroidInjectorFactory(DeeplinkHandlerFlutterActivitySubcomponent.Factory factory);

    private FlutterHostModuleBuilder_BindsDeeplinkHandlerActivity() {
    }
}
