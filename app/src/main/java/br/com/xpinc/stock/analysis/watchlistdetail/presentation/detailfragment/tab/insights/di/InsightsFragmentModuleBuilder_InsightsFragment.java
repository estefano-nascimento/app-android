package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class InsightsFragmentModuleBuilder_InsightsFragment {

    @FragmentScope
    @Subcomponent
    public interface InsightsFragmentSubcomponent extends AndroidInjector<InsightsFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<InsightsFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(InsightsFragmentSubcomponent.Factory factory);

    private InsightsFragmentModuleBuilder_InsightsFragment() {
    }
}
