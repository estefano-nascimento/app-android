package br.com.xp.carteira.di;

import br.com.xp.carteira.splash.presentation.SplashActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindSplash {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface SplashActivitySubcomponent extends AndroidInjector<SplashActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SplashActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(SplashActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindSplash() {
    }
}
