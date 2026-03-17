package br.com.xpinc.pix.withdraw.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixWithdrawModuleBuilder_BindSearchActivity$withdraw_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface PixWithdrawSearchActivitySubcomponent extends AndroidInjector<PixWithdrawSearchActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixWithdrawSearchActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(PixWithdrawSearchActivitySubcomponent.Factory factory);

    private PixWithdrawModuleBuilder_BindSearchActivity$withdraw_release() {
    }
}
