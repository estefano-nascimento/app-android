package br.com.xp.carteira.di;

import br.com.xp.carteira.messaging.MyFirebaseMessagingService;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class FirebaseServiceModule_ContributeMyFirebaseMessagingService {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface MyFirebaseMessagingServiceSubcomponent extends AndroidInjector<MyFirebaseMessagingService> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<MyFirebaseMessagingService> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(MyFirebaseMessagingServiceSubcomponent.Factory factory);

    private FirebaseServiceModule_ContributeMyFirebaseMessagingService() {
    }
}
