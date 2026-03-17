package br.com.xp.productoperations.suitability.presentation;

import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class SuitabilityChangeFragmentBuilder_BindSuitabilityChangeFragment {

    @Subcomponent
    public interface SuitabilityFragmentSubcomponent extends AndroidInjector<SuitabilityFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SuitabilityFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(SuitabilityFragmentSubcomponent.Factory factory);

    private SuitabilityChangeFragmentBuilder_BindSuitabilityChangeFragment() {
    }
}
