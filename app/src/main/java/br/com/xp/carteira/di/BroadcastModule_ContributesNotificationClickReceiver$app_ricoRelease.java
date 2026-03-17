package br.com.xp.carteira.di;

import br.com.xp.carteira.messaging.NotificationClickReceiver;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class BroadcastModule_ContributesNotificationClickReceiver$app_ricoRelease {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface NotificationClickReceiverSubcomponent extends AndroidInjector<NotificationClickReceiver> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<NotificationClickReceiver> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(NotificationClickReceiverSubcomponent.Factory factory);

    private BroadcastModule_ContributesNotificationClickReceiver$app_ricoRelease() {
    }
}
