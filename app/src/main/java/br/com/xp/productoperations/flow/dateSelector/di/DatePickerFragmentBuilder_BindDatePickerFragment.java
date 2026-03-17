package br.com.xp.productoperations.flow.dateSelector.di;

import br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class DatePickerFragmentBuilder_BindDatePickerFragment {

    @Subcomponent
    public interface DatePickerFragmentSubcomponent extends AndroidInjector<DatePickerFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DatePickerFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(DatePickerFragmentSubcomponent.Factory factory);

    private DatePickerFragmentBuilder_BindDatePickerFragment() {
    }
}
