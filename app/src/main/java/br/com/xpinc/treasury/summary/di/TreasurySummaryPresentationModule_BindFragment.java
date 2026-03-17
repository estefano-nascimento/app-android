package br.com.xpinc.treasury.summary.di;

import br.com.xpinc.treasury.summary.presentation.TreasurySummaryFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes9.dex */
@Module
public abstract class TreasurySummaryPresentationModule_BindFragment {

    @Subcomponent
    public interface TreasurySummaryFragmentSubcomponent extends AndroidInjector<TreasurySummaryFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<TreasurySummaryFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(TreasurySummaryFragmentSubcomponent.Factory factory);

    private TreasurySummaryPresentationModule_BindFragment() {
    }
}
