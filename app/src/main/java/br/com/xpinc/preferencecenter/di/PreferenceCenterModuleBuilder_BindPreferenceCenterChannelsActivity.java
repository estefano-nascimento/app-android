package br.com.xpinc.preferencecenter.di;

import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PreferenceCenterModuleBuilder_BindPreferenceCenterChannelsActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PreferenceCenterChannelsActivitySubcomponent extends AndroidInjector<PreferenceCenterChannelsActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PreferenceCenterChannelsActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(PreferenceCenterChannelsActivitySubcomponent.Factory factory);

    private PreferenceCenterModuleBuilder_BindPreferenceCenterChannelsActivity() {
    }
}
