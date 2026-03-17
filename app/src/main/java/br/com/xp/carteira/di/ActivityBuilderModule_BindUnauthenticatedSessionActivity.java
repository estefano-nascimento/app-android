package br.com.xp.carteira.di;

import br.com.xp.carteira.splash.presentation.unauthenticated.UnauthenticatedSessionActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindUnauthenticatedSessionActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface UnauthenticatedSessionActivitySubcomponent extends AndroidInjector<UnauthenticatedSessionActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<UnauthenticatedSessionActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(UnauthenticatedSessionActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindUnauthenticatedSessionActivity() {
    }
}
