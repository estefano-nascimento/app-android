package br.com.xp.carteira.di;

import br.com.xp.push.approvals.presentation.NotificationIntentActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindNotificationIntentActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface NotificationIntentActivitySubcomponent extends AndroidInjector<NotificationIntentActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<NotificationIntentActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(NotificationIntentActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindNotificationIntentActivity() {
    }
}
