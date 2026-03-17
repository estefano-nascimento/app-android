package br.com.xp.push.router;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FlutterPushModuleBuilder_ProvideFlutterPushActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface FlutterPushActivitySubcomponent extends AndroidInjector<FlutterPushActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FlutterPushActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(FlutterPushActivitySubcomponent.Factory factory);

    private FlutterPushModuleBuilder_ProvideFlutterPushActivity() {
    }
}
