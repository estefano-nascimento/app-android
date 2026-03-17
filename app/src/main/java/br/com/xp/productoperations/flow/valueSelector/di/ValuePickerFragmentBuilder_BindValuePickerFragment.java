package br.com.xp.productoperations.flow.valueSelector.di;

import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class ValuePickerFragmentBuilder_BindValuePickerFragment {

    @Subcomponent
    public interface ValuePickerFragmentSubcomponent extends AndroidInjector<ValuePickerFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ValuePickerFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(ValuePickerFragmentSubcomponent.Factory factory);

    private ValuePickerFragmentBuilder_BindValuePickerFragment() {
    }
}
