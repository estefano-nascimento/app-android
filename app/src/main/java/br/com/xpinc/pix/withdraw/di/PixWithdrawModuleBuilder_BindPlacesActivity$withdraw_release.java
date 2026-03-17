package br.com.xpinc.pix.withdraw.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixWithdrawModuleBuilder_BindPlacesActivity$withdraw_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface PixWithdrawPlacesActivitySubcomponent extends AndroidInjector<PixWithdrawPlacesActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixWithdrawPlacesActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(PixWithdrawPlacesActivitySubcomponent.Factory factory);

    private PixWithdrawModuleBuilder_BindPlacesActivity$withdraw_release() {
    }
}
