package br.com.xp.carteira.di;

import br.com.xp.push.summary.presentation.PushSummaryActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindPushSummaryActivityActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PushSummaryActivitySubcomponent extends AndroidInjector<PushSummaryActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PushSummaryActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(PushSummaryActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindPushSummaryActivityActivity() {
    }
}
