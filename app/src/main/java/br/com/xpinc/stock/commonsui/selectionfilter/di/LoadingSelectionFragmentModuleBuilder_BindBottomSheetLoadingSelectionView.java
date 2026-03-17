package br.com.xpinc.stock.commonsui.selectionfilter.di;

import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionView;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class LoadingSelectionFragmentModuleBuilder_BindBottomSheetLoadingSelectionView {

    @Subcomponent
    public interface LoadingSelectionViewSubcomponent extends AndroidInjector<LoadingSelectionView> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<LoadingSelectionView> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(LoadingSelectionViewSubcomponent.Factory factory);

    private LoadingSelectionFragmentModuleBuilder_BindBottomSheetLoadingSelectionView() {
    }
}
