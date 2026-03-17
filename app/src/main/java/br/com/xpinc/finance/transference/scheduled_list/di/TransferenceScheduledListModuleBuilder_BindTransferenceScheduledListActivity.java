package br.com.xpinc.finance.transference.scheduled_list.di;

import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class TransferenceScheduledListModuleBuilder_BindTransferenceScheduledListActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface TransferenceScheduledListActivitySubcomponent extends AndroidInjector<TransferenceScheduledListActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TransferenceScheduledListActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(TransferenceScheduledListActivitySubcomponent.Factory factory);

    private TransferenceScheduledListModuleBuilder_BindTransferenceScheduledListActivity() {
    }
}
