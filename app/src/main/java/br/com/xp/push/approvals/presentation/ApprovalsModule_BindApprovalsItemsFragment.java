package br.com.xp.push.approvals.presentation;

import br.com.xp.push.approvals.presentation.fragments.ApprovalsItemsFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class ApprovalsModule_BindApprovalsItemsFragment {

    @Subcomponent
    public interface ApprovalsItemsFragmentSubcomponent extends AndroidInjector<ApprovalsItemsFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ApprovalsItemsFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(ApprovalsItemsFragmentSubcomponent.Factory factory);

    private ApprovalsModule_BindApprovalsItemsFragment() {
    }
}
