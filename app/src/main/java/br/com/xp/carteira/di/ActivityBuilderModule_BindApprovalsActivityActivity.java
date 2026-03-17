package br.com.xp.carteira.di;

import br.com.xp.push.approvals.presentation.ApprovalsActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindApprovalsActivityActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface ApprovalsActivitySubcomponent extends AndroidInjector<ApprovalsActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ApprovalsActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(ApprovalsActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindApprovalsActivityActivity() {
    }
}
