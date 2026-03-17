package br.com.xp.carteira.di;

import br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindPendingItemsViewActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PendingItemsViewActivitySubcomponent extends AndroidInjector<PendingItemsViewActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PendingItemsViewActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(PendingItemsViewActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindPendingItemsViewActivity() {
    }
}
