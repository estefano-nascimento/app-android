package br.com.xpinc.credit.rotativeloan.di;

import br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class RotativeLoanModuleBuilder_BindRotativeLoanHomeActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface RotativeLoanHomeActivitySubcomponent extends AndroidInjector<RotativeLoanHomeActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RotativeLoanHomeActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(RotativeLoanHomeActivitySubcomponent.Factory factory);

    private RotativeLoanModuleBuilder_BindRotativeLoanHomeActivity() {
    }
}
