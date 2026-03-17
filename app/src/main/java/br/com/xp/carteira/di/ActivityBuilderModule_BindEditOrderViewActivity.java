package br.com.xp.carteira.di;

import br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindEditOrderViewActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface EditOrderViewFragmentSubcomponent extends AndroidInjector<EditOrderViewFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<EditOrderViewFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(EditOrderViewFragmentSubcomponent.Factory factory);

    private ActivityBuilderModule_BindEditOrderViewActivity() {
    }
}
