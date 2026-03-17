package br.com.xpinc.preferencecenter.di;

import br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PreferenceCenterModuleBuilder_BindPreferenceCenterCategoriesActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PreferenceCenterCategoriesActivitySubcomponent extends AndroidInjector<PreferenceCenterCategoriesActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PreferenceCenterCategoriesActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(PreferenceCenterCategoriesActivitySubcomponent.Factory factory);

    private PreferenceCenterModuleBuilder_BindPreferenceCenterCategoriesActivity() {
    }
}
