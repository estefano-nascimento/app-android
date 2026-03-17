package br.com.xpinc.mobile.commons.deeplink.di;

import br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class CommonsDeeplinkModule_BindBaseDeeplinkActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface BaseDeeplinkActivitySubcomponent extends AndroidInjector<BaseDeeplinkActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<BaseDeeplinkActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(BaseDeeplinkActivitySubcomponent.Factory factory);

    private CommonsDeeplinkModule_BindBaseDeeplinkActivity() {
    }
}
