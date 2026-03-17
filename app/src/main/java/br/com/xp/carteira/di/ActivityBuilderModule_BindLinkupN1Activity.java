package br.com.xp.carteira.di;

import br.com.xp.main.v2.main.presentation.LinkupN1Activity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindLinkupN1Activity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface LinkupN1ActivitySubcomponent extends AndroidInjector<LinkupN1Activity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<LinkupN1Activity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(LinkupN1ActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindLinkupN1Activity() {
    }
}
