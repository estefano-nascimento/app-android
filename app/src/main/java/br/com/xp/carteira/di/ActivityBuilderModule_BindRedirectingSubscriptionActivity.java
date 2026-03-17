package br.com.xp.carteira.di;

import br.com.xp.push.pendingItem.fragments.html.presentation.RedirectingSubscriptionActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindRedirectingSubscriptionActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface RedirectingSubscriptionActivitySubcomponent extends AndroidInjector<RedirectingSubscriptionActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RedirectingSubscriptionActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(RedirectingSubscriptionActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindRedirectingSubscriptionActivity() {
    }
}
